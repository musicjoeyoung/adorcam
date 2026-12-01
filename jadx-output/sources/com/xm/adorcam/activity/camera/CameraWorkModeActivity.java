package com.xm.adorcam.activity.camera;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.adapter.CameraWorkModeAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.entity.resp.CameraCustomWork;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.views.LoadingDialog;
import java.io.IOException;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CameraWorkModeActivity extends BaseActivity {
    CameraWorkModeAdapter adapter;
    private CameraCustomWork cameraCustomWork;
    private int clip;
    private ListView listView;
    private DeviceInfo mDeviceInfo;
    private int mode;
    private int position;
    private CommonTitleBar titleBar;
    private int trigger;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_camera_work_mode;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
        this.mDeviceInfo = deviceInfo;
        int workMode = deviceInfo.getWorkMode();
        this.mode = workMode;
        if (workMode < 0) {
            this.position = 0;
        } else {
            initPosition();
        }
        initView();
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.cameraCustomWork = DBUtils.getInstance().getCameraCustomWork(this.mDeviceInfo.getDeviceSn());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        closeP2P();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusMsg(ABusBase aBusBase) {
        byte b;
        try {
            String type = aBusBase.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -1278584268) {
                if (iHashCode != -1275010735) {
                    if (iHashCode != 1603) {
                        if (iHashCode == 189365986 && type.equals(Constants.BUS_SEND_CMD_LIST)) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (type.equals("25")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                } else if (type.equals(Constants.BUS_ERROR_MESSAGE)) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (type.equals(Constants.BUS_ERROR_CONNECT)) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0) {
                p2pErrorConnect(aBusBase.getTag().toString());
                return;
            }
            if (b == 1) {
                p2pErrorMessage(aBusBase.getTag().toString());
            } else if (b == 2) {
                sendCmd();
            } else {
                if (b != 3) {
                    return;
                }
                setCameraWorkMode(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect code =" + str);
        SnackBarUtils.topWarnMessage(this.titleBar, ResultCode.getP2PCodeMessage(Integer.valueOf(str).intValue()));
        resetPosition(this.mDeviceInfo.getWorkMode());
        closeP2P();
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage jsonString = " + str);
        try {
            SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        resetPosition(this.mDeviceInfo.getWorkMode());
        closeP2P();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        P2PStreamCall.getInstanceP2P().setCameraWorkMode(this.mode, this.clip, this.trigger);
    }

    public void setCameraWorkMode(String str) {
        AppLog.log("jsonString = " + str);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.adapter.setSelectedPosition(this.position);
                this.adapter.notifyDataSetChanged();
                this.mDeviceInfo.setWorkMode(this.mode);
                this.mDeviceInfo.setClipLength(this.clip);
                this.mDeviceInfo.setReTrigger(this.trigger);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.camera_work_mode_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.camera.CameraWorkModeActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    CameraWorkModeActivity.this.finish();
                }
            }
        });
        this.listView = (ListView) findViewById(R.id.camera_work_mode_list_view);
        CameraWorkModeAdapter cameraWorkModeAdapter = new CameraWorkModeAdapter(this);
        this.adapter = cameraWorkModeAdapter;
        cameraWorkModeAdapter.setSelectedPosition(this.position);
        this.listView.setAdapter((ListAdapter) this.adapter);
        this.adapter.setCameraSn(this.mDeviceInfo.getDeviceSn());
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xm.adorcam.activity.camera.CameraWorkModeActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (CameraWorkModeActivity.this.position != i) {
                    CameraWorkModeActivity.this.position = i;
                    CameraWorkModeActivity cameraWorkModeActivity = CameraWorkModeActivity.this;
                    cameraWorkModeActivity.initParm(cameraWorkModeActivity.position);
                    AppLog.log("电源管理选择模式 position = " + CameraWorkModeActivity.this.position);
                    CameraWorkModeActivity.this.connectDevice();
                    return;
                }
                AppLog.log("已经是当前模式-->" + CameraWorkModeActivity.this.position);
            }
        });
    }

    private synchronized void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void connectDevice() {
        LoadingDialog.showDialog((Context) this, false);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraWorkModeActivity.3
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(CameraWorkModeActivity.this.mDeviceInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initParm(int i) {
        if (i == 0) {
            this.mode = 1;
            this.clip = 10;
            this.trigger = 0;
            return;
        }
        if (i == 1) {
            this.mode = 2;
            this.clip = 30;
            this.trigger = 0;
        } else {
            if (i != 2) {
                return;
            }
            this.mode = 3;
            CameraCustomWork cameraCustomWork = this.cameraCustomWork;
            if (cameraCustomWork == null) {
                this.clip = 30;
                this.trigger = 5;
            } else {
                this.clip = cameraCustomWork.getClip();
                this.trigger = this.cameraCustomWork.getTrigger();
            }
        }
    }

    private void initPosition() {
        int i = this.mode;
        if (i == 1) {
            this.position = 0;
        } else if (i == 2) {
            this.position = 1;
        } else {
            this.position = 2;
        }
        if (this.position != 2) {
            getCameraWorkMode();
        }
    }

    private void resetPosition(int i) {
        if (i == 1) {
            this.position = 0;
        } else if (i == 2) {
            this.position = 1;
        } else {
            this.position = 2;
        }
    }

    public void getCameraWorkMode() {
        XMAccountController.getCameraWorkMode(this.mDeviceInfo.getDeviceSn(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.camera.CameraWorkModeActivity.4
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                AppLog.log(str);
                if (result.isResult()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject(Constants.JsonKey.JSON_PAYLOAD_KEY);
                        int i = jSONObject.getInt(Constants.JsonKey.JSON_CLIP_LENGTH_KEY);
                        int i2 = jSONObject.getInt(Constants.JsonKey.JSON_RE_TRIGGER_KEY);
                        CameraCustomWork cameraCustomWork = new CameraCustomWork();
                        cameraCustomWork.setClip(i);
                        cameraCustomWork.setTrigger(i2);
                        DBUtils.getInstance().saveCameraCustomWork(CameraWorkModeActivity.this.mDeviceInfo.getDeviceSn(), cameraCustomWork);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                AppLog.log(iOException.getMessage());
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                    return;
                }
                CameraWorkModeActivity cameraWorkModeActivity = CameraWorkModeActivity.this;
                SnackBarUtils.topErrorMessage(cameraWorkModeActivity, cameraWorkModeActivity.titleBar, CameraWorkModeActivity.this.getString(R.string.network_loading_error_string));
            }
        });
    }
}
