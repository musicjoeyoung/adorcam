package com.xm.adorcam.activity.camera;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import com.kyleduo.switchbutton.SwitchButton;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.CmdList;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.LoadingDialog;
import com.xm.sdk.struct.APPToDevS;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DebugDeviceActivity extends BaseActivity {
    private CmdList<Integer> cmdList = new CmdList<>();
    private DeviceInfo mDeviceInfo;
    private boolean motionOn;
    private SwitchButton motionSB;
    private SwitchButton p2pSB;
    private CommonTitleBar titleBar;
    private SwitchButton wakeSB;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_camera_debug;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDeviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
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

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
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
                case 1537214:
                    if (!type.equals("2000")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 1537216:
                    if (!type.equals("2002")) {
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
                return;
            }
            if (b == 2) {
                sendCmd();
            } else if (b == 3) {
                debugMode(aBusBase.getTag().toString());
            } else {
                if (b != 4) {
                    return;
                }
                uploadDeviceLog(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect--->" + str);
        SnackBarUtils.topWarnMessage(this.titleBar, ResultCode.getP2PCodeMessage(Integer.valueOf(str).intValue()));
        closeP2P();
        if (this.motionOn != this.motionSB.isChecked()) {
            this.motionSB.setChecked(this.motionOn);
        }
        this.motionSB.setEnabled(true);
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage ------> " + str);
        try {
            SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
        this.motionSB.setEnabled(true);
    }

    public void debugMode(String str) {
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                Toast.makeText(this, "操作成功", 0).show();
                MMKVUtils.getDebugValue().encode(this.mDeviceInfo.getDeviceSn(), this.motionSB.isChecked());
                SwitchButton switchButton = this.motionSB;
                switchButton.setChecked(switchButton.isChecked());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.motionSB.setEnabled(true);
        closeP2P();
    }

    public void uploadDeviceLog(String str) {
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                Toast.makeText(this, "操作成功", 0).show();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        while (this.cmdList.size() > 0) {
            int iIntValue = this.cmdList.get(0).intValue();
            if (iIntValue == 2000) {
                P2PStreamCall.getInstanceP2P().uploadDeviceLog(0);
            } else if (iIntValue == 2002) {
                try {
                    Thread.sleep(2000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                P2PStreamCall.getInstanceP2P().debugMode(0, this.motionSB.isChecked() ? 1 : 0);
            }
            this.cmdList.remove(0);
        }
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.camera_motion_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.camera.DebugDeviceActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    DebugDeviceActivity.this.finish();
                }
            }
        });
        this.motionSB = (SwitchButton) findViewById(R.id.camera_motion_detection_on_sb);
        this.p2pSB = (SwitchButton) findViewById(R.id.camera_connect_info_on_sb);
        this.wakeSB = (SwitchButton) findViewById(R.id.camera_connect_wake_on_sb);
        boolean z = MMKVUtils.getDebugValue().getBoolean(this.mDeviceInfo.getDeviceSn(), false);
        boolean z2 = MMKVUtils.getDebugValue().getBoolean(Constants.DEBUG_KEY_P2P_CONNECT, false);
        String string = MMKVUtils.getDebugValue().getString(Constants.DEBUG_KEY_WAKE_CONNECT, null);
        if (string == null) {
            this.wakeSB.setChecked(false);
        } else {
            Constants.TEST_camera_sn = this.mDeviceInfo.getDeviceSn();
            this.wakeSB.setChecked(string.equals(this.mDeviceInfo.getDeviceSn()));
        }
        this.wakeSB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xm.adorcam.activity.camera.DebugDeviceActivity.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                if (!z3) {
                    MMKVUtils.getDebugValue().remove(Constants.DEBUG_KEY_WAKE_CONNECT);
                    Constants.TEST_camera_sn = null;
                } else {
                    Constants.TEST_camera_sn = DebugDeviceActivity.this.mDeviceInfo.getDeviceSn();
                    MMKVUtils.getDebugValue().encode(Constants.DEBUG_KEY_WAKE_CONNECT, DebugDeviceActivity.this.mDeviceInfo.getDeviceSn());
                }
            }
        });
        this.p2pSB.setChecked(z2);
        this.motionOn = z;
        this.motionSB.setChecked(z);
        this.p2pSB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xm.adorcam.activity.camera.DebugDeviceActivity.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                MMKVUtils.getDebugValue().encode(Constants.DEBUG_KEY_P2P_CONNECT, z3);
            }
        });
        this.motionSB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xm.adorcam.activity.camera.DebugDeviceActivity.4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                AppLog.log("isChecked---->" + z3);
                if (DebugDeviceActivity.this.motionOn == z3) {
                    AppLog.log("相同操作, 不处理");
                    return;
                }
                if (!z3) {
                    DebugDeviceActivity.this.motionSB.setEnabled(false);
                    AppLog.log("发送 关闭 ");
                    DebugDeviceActivity.this.cmdList.add(Integer.valueOf(APPToDevS.xMP2P_CMD_DEVICE_DEBUG));
                    DebugDeviceActivity.this.connectDevice();
                    return;
                }
                AppLog.log("发送 打开");
                DebugDeviceActivity.this.motionSB.setEnabled(false);
                DebugDeviceActivity.this.cmdList.add(Integer.valueOf(APPToDevS.xMP2P_CMD_DEVICE_DEBUG));
                DebugDeviceActivity.this.connectDevice();
            }
        });
    }

    public void onLoadLog(View view) {
        this.cmdList.add(2000);
        connectDevice();
    }

    private synchronized void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void connectDevice() {
        LoadingDialog.showDialog((Context) this, false);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.DebugDeviceActivity.5
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(DebugDeviceActivity.this.mDeviceInfo);
            }
        });
    }
}
