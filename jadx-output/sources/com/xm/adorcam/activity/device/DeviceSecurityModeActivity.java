package com.xm.adorcam.activity.device;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.adapter.SecurityModeSettingAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.entity.resp.scene.RespScene;
import com.xm.adorcam.entity.resp.scene.RespSceneMode;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.CmdList;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.NetWorkUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.LoadingDialog;
import com.xm.sdk.bean.CameraSceneInfo;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceSecurityModeActivity extends BaseActivity {
    SecurityModeSettingAdapter adapter;
    private int currentMode;
    int index;
    private DeviceInfo mDeviceInfo;
    private int mode;
    private SwipeRecyclerView recyclerView;
    private CommonTitleBar titleBar;
    private CmdList<Integer> cmdList = new CmdList<>();
    List<CameraSceneInfo> sceneInfos = new ArrayList();

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_security_mode;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_sn");
        this.mode = getIntent().getIntExtra("mode", 0);
        this.currentMode = getIntent().getIntExtra(Constants.Intent.INTENT_CURRENT_MODE_KEY, 0);
        this.mDeviceInfo = DBUtils.getInstance().getDeviceInfo(stringExtra);
        initView();
        SecurityModeSettingAdapter securityModeSettingAdapter = this.adapter;
        if (securityModeSettingAdapter == null || securityModeSettingAdapter.getCurrentModeValue() == this.currentMode) {
            return;
        }
        AppLog.log("刷新了当前模式为：" + this.currentMode);
        this.adapter.setCurrentMode(this.currentMode);
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.security_mode_setting_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.DeviceSecurityModeActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    DeviceSecurityModeActivity.this.finish();
                } else if (i == 3) {
                    DeviceSecurityModeActivity.this.saveMode();
                }
            }
        });
        this.recyclerView = (SwipeRecyclerView) findViewById(R.id.security_mode_recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.setHasFixedSize(true);
        View viewInflate = getLayoutInflater().inflate(R.layout.adapter_security_mode_header, (ViewGroup) this.recyclerView, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.security_mode_icon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.a_security_mode_name);
        int i = this.mode;
        if (i == 1) {
            textView.setText(getString(R.string.tab_security_home));
            this.titleBar.getCenterTextView().setText(getString(R.string.tab_security_home_setting));
            imageView.setImageResource(R.drawable.adapter_security_item_home_up);
        } else if (i == 2) {
            textView.setText(getString(R.string.tab_security_away));
            this.titleBar.getCenterTextView().setText(getString(R.string.tab_security_away_setting));
            imageView.setImageResource(R.drawable.adapter_security_item_away_up);
        }
        this.recyclerView.addHeaderView(viewInflate);
        SecurityModeSettingAdapter securityModeSettingAdapter = new SecurityModeSettingAdapter(this, this.mDeviceInfo, this.mode);
        this.adapter = securityModeSettingAdapter;
        this.recyclerView.setAdapter(securityModeSettingAdapter);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        closeP2P();
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    private synchronized void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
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
                    if (iHashCode != 1573) {
                        if (iHashCode == 189365986 && type.equals(Constants.BUS_SEND_CMD_LIST)) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (type.equals("16")) {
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
                sceneMode(aBusBase.getTag().toString());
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
            SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        while (this.cmdList.size() > 0) {
            if (this.cmdList.get(0).intValue() == 16) {
                setSceneMode();
            }
            this.cmdList.remove(0);
        }
    }

    public void sceneMode(String str) {
        RespSceneMode sceneMode;
        try {
            String string = new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY);
            if (string != null && string.equals(Constants.JsonKey.JSON_OK_KEY)) {
                for (CameraSceneInfo cameraSceneInfo : this.sceneInfos) {
                    DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(cameraSceneInfo.getCameraSn());
                    deviceInfo.setSceneMode(this.adapter.getSceneMode().getScene_mode());
                    deviceInfo.setPushState(cameraSceneInfo.isPushState() ? 1 : 0);
                    deviceInfo.setRecordState(cameraSceneInfo.isRecordState() ? 1 : 0);
                    String str2 = "scene_mode" + cameraSceneInfo.getCameraSn();
                    AppLog.log("sceneModeKey = " + str2 + " | mode = " + this.adapter.getSceneMode().getScene_mode());
                    MMKVUtils.getSceneMode().encode(str2, this.adapter.getSceneMode().getScene_mode());
                    StringBuilder sb = new StringBuilder();
                    sb.append("保存 --->");
                    sb.append(cameraSceneInfo.getCameraSn());
                    AppLog.log(sb.toString());
                    AppLog.log("保存 --->sceneMode " + this.adapter.getSceneMode().getScene_mode());
                    DBUtils.getInstance().saveDeviceInfo(deviceInfo.getDeviceSn(), deviceInfo);
                }
                ArrayList arrayList = new ArrayList();
                if (this.mDeviceInfo.getDeviceType() == 1) {
                    List<DeviceInfo> deviceItems = this.mDeviceInfo.getDeviceItems();
                    if (deviceItems != null && deviceItems.size() > 0) {
                        Iterator<DeviceInfo> it = deviceItems.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().getDeviceSn());
                        }
                    }
                } else {
                    arrayList.add(this.mDeviceInfo.getDeviceSn());
                }
                if (this.adapter.getSceneMode() == null) {
                    sceneMode = new RespSceneMode();
                    sceneMode.setScene_mode(this.currentMode);
                    sceneMode.setPush_state(1);
                    sceneMode.setRecord_state(1);
                    sceneMode.setCamera_alarm_state(1);
                    sceneMode.setBase_alarm_state(1);
                } else {
                    sceneMode = this.adapter.getSceneMode();
                }
                XMAccountController.saveCameraScenMode(arrayList, sceneMode, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.device.DeviceSecurityModeActivity.2
                    @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                    public void success(Result result, Call call, String str3) {
                        LoadingDialog.dismissDialog();
                        AppLog.log(str3);
                        DeviceSecurityModeActivity.this.getSceneMode();
                    }

                    @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                    public void failed(Call call, IOException iOException) {
                        if (!NetWorkUtils.getInstance().isNetworkAvailable()) {
                            DeviceSecurityModeActivity deviceSecurityModeActivity = DeviceSecurityModeActivity.this;
                            SnackBarUtils.topErrorMessage(deviceSecurityModeActivity, deviceSecurityModeActivity.titleBar, DeviceSecurityModeActivity.this.getString(R.string.network_loading_error_string));
                        }
                        LoadingDialog.dismissDialog();
                    }

                    @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                    public void error(HttpErrorInfo httpErrorInfo) {
                        if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                            return;
                        }
                        DeviceSecurityModeActivity deviceSecurityModeActivity = DeviceSecurityModeActivity.this;
                        SnackBarUtils.topErrorMessage(deviceSecurityModeActivity, deviceSecurityModeActivity.titleBar, DeviceSecurityModeActivity.this.getString(R.string.network_loading_error_string));
                    }
                });
                return;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        AppLog.log(str);
        closeP2P();
    }

    private void setSceneMode() {
        List<RespScene> scene_list = DBUtils.getInstance().getScenMode().getScene_list();
        this.sceneInfos.clear();
        if (scene_list != null) {
            for (DeviceInfo deviceInfo : this.mDeviceInfo.getDeviceItems()) {
                for (RespScene respScene : scene_list) {
                    if (respScene.getCamera_sn().equals(deviceInfo.getDeviceSn())) {
                        CameraSceneInfo cameraSceneInfo = new CameraSceneInfo();
                        cameraSceneInfo.setCameraSn(respScene.getCamera_sn());
                        cameraSceneInfo.setRecordState(this.adapter.getSceneMode().getRecord_state() == 1);
                        cameraSceneInfo.setPushState(this.adapter.getSceneMode().getPush_state() == 1);
                        cameraSceneInfo.setCameraAlarmState(this.adapter.getSceneMode().getCamera_alarm_state() == 1);
                        cameraSceneInfo.setBaseAlarmState(this.adapter.getSceneMode().getBase_alarm_state() == 1);
                        this.sceneInfos.add(cameraSceneInfo);
                    }
                }
            }
        }
        P2PStreamCall.getInstanceP2P().setDeviceSceneMode(this.adapter.getSceneMode().getScene_mode(), this.sceneInfos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveMode() {
        RespSceneMode sceneMode;
        AppLog.log("当前模式类型---》" + this.adapter.getCurrentMode());
        if (!this.adapter.getCurrentMode()) {
            AppLog.log("只保存服务器参数---》");
            LoadingDialog.showDialog(this);
            ArrayList arrayList = new ArrayList();
            if (this.mDeviceInfo.getDeviceType() == 1) {
                List<DeviceInfo> deviceItems = this.mDeviceInfo.getDeviceItems();
                if (deviceItems != null && deviceItems.size() > 0) {
                    Iterator<DeviceInfo> it = deviceItems.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getDeviceSn());
                    }
                }
            } else {
                arrayList.add(this.mDeviceInfo.getDeviceSn());
            }
            if (this.adapter.getSceneMode() == null) {
                sceneMode = new RespSceneMode();
                sceneMode.setScene_mode(this.currentMode);
                sceneMode.setPush_state(1);
                sceneMode.setRecord_state(1);
                sceneMode.setCamera_alarm_state(1);
                sceneMode.setBase_alarm_state(1);
            } else {
                sceneMode = this.adapter.getSceneMode();
            }
            XMAccountController.saveCameraScenMode(arrayList, sceneMode, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.device.DeviceSecurityModeActivity.3
                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str) {
                    AppLog.log(str);
                    DeviceSecurityModeActivity.this.getSceneMode();
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                    LoadingDialog.dismissDialog();
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                    if (httpErrorInfo.isNetworkAvailable()) {
                        return;
                    }
                    DeviceSecurityModeActivity deviceSecurityModeActivity = DeviceSecurityModeActivity.this;
                    SnackBarUtils.topErrorMessage(deviceSecurityModeActivity, deviceSecurityModeActivity.titleBar, DeviceSecurityModeActivity.this.getString(R.string.network_loading_error_string));
                }
            });
            return;
        }
        this.cmdList.add(16);
        LoadingDialog.showDialog(this);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceSecurityModeActivity.4
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(DeviceSecurityModeActivity.this.mDeviceInfo);
            }
        });
        AppLog.log(this.mDeviceInfo.getDeviceDid());
    }

    public void getSceneMode() {
        List<DeviceInfo> cameraList = DBUtils.getInstance().getCameraList();
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceInfo> it = cameraList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDeviceSn());
        }
        XMAccountController.getCameraSceneMode(arrayList, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.device.DeviceSecurityModeActivity.5
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                AppLog.log(str);
                LoadingDialog.dismissDialog();
                if (result.isResult()) {
                    DBUtils.getInstance().saveScenMode(str);
                    DeviceSecurityModeActivity.this.finish();
                }
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                LoadingDialog.dismissDialog();
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                    return;
                }
                DeviceSecurityModeActivity deviceSecurityModeActivity = DeviceSecurityModeActivity.this;
                SnackBarUtils.topErrorMessage(deviceSecurityModeActivity, deviceSecurityModeActivity.titleBar, DeviceSecurityModeActivity.this.getString(R.string.network_loading_error_string));
            }
        });
    }
}
