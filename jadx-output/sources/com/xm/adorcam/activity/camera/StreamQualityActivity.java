package com.xm.adorcam.activity.camera;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.mylhyl.circledialog.CircleDialog;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.activity.device.DeviceInfoActivity;
import com.xm.adorcam.adapter.CameraWorkModeAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.views.LoadingDialog;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class StreamQualityActivity extends BaseActivity {
    CameraWorkModeAdapter adapter;
    private ListView listView;
    private DeviceInfo mDeviceInfo;
    private int position;
    private CommonTitleBar titleBar;
    private int videoLevel;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_camera_stream_quality;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
        this.mDeviceInfo = deviceInfo;
        if (deviceInfo != null) {
            int videoQuality = deviceInfo.getVideoQuality();
            this.videoLevel = videoQuality;
            setPosition(videoQuality);
        }
        initView();
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        closeP2P();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusMsg(ABusBase aBusBase) {
        byte b;
        try {
            String type = aBusBase.getType();
            switch (type.hashCode()) {
                case -1278584268:
                    if (!type.equals(Constants.BUS_ERROR_CONNECT)) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                case -1275010735:
                    if (!type.equals(Constants.BUS_ERROR_MESSAGE)) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 50610:
                    if (!type.equals("321")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 189365986:
                    if (!type.equals(Constants.BUS_SEND_CMD_LIST)) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                default:
                    b = -1;
                    break;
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
                setVideoQualityResult(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect--->" + str);
        SnackBarUtils.topWarnMessage(this.titleBar, ResultCode.getP2PCodeMessage(Integer.valueOf(str).intValue()));
        closeP2P();
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage ------> " + str);
        try {
            int i = new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY);
            if (i == 9999) {
                CircleDialog.Builder builderShowTitleAndMessage = IosDialog.showTitleAndMessage(getString(R.string.dialog_hint), getString(R.string.xmp2p_errtype_nosupport));
                builderShowTitleAndMessage.setPositive(getString(R.string.gateway_version_check_firmware), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.StreamQualityActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Intent intent = new Intent(StreamQualityActivity.this, (Class<?>) DeviceInfoActivity.class);
                        intent.putExtra("device_sn", StreamQualityActivity.this.mDeviceInfo.getDeviceSn());
                        StreamQualityActivity.this.startActivity(intent);
                        StreamQualityActivity.this.finish();
                    }
                }).setNegative(getString(R.string.dialog_exit), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.StreamQualityActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        StreamQualityActivity.this.finish();
                    }
                });
                builderShowTitleAndMessage.show(getSupportFragmentManager());
            }
            SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(i));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void setVideoQualityResult(String str) {
        AppLog.log(str);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.mDeviceInfo.setVideoQuality(this.videoLevel);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
                setPosition(this.videoLevel);
                this.adapter.setSelectedPosition(this.position);
                this.adapter.notifyDataSetChanged();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        setVideoQuality(this.videoLevel);
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.camera_work_mode_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.camera.StreamQualityActivity.3
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    StreamQualityActivity.this.finish();
                }
            }
        });
        this.listView = (ListView) findViewById(R.id.camera_work_mode_list_view);
        CameraWorkModeAdapter cameraWorkModeAdapter = new CameraWorkModeAdapter(this, 2);
        this.adapter = cameraWorkModeAdapter;
        cameraWorkModeAdapter.setSelectedPosition(this.position);
        this.listView.setAdapter((ListAdapter) this.adapter);
        this.adapter.setCameraSn(this.mDeviceInfo.getDeviceSn());
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xm.adorcam.activity.camera.StreamQualityActivity.4
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (StreamQualityActivity.this.position != i) {
                    StreamQualityActivity.this.initParm(i);
                    StreamQualityActivity.this.connectDevice();
                } else {
                    AppLog.log("已经是当前模式-->" + StreamQualityActivity.this.position);
                }
            }
        });
    }

    private void setVideoQuality(int i) {
        P2PStreamCall.getInstanceP2P().setVideoQuality(0, i);
    }

    private synchronized void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void connectDevice() {
        LoadingDialog.showDialog((Context) this, false);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.StreamQualityActivity.5
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(StreamQualityActivity.this.mDeviceInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initParm(int i) {
        if (i == 0) {
            this.videoLevel = 0;
            return;
        }
        if (i == 1) {
            this.videoLevel = 3;
        } else if (i == 2) {
            this.videoLevel = 2;
        } else {
            if (i != 3) {
                return;
            }
            this.videoLevel = 1;
        }
    }

    private void setPosition(int i) {
        if (i == 0) {
            this.position = 2;
            return;
        }
        if (i == 1) {
            this.position = 3;
            return;
        }
        if (i == 2) {
            this.position = 2;
        } else if (i == 3) {
            this.position = 1;
        } else {
            this.position = 0;
        }
    }
}
