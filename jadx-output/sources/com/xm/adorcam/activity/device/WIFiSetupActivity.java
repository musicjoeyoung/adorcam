package com.xm.adorcam.activity.device;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.NetworkUtils;
import com.mylhyl.circledialog.BaseCircleDialog;
import com.mylhyl.circledialog.CircleDialog;
import com.mylhyl.circledialog.callback.ConfigButton;
import com.mylhyl.circledialog.callback.ConfigText;
import com.mylhyl.circledialog.callback.ConfigTitle;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.views.LoadingDialog;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WIFiSetupActivity extends BaseActivity {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    BaseCircleDialog baseCircleDialog;
    private TextView changeNetwork;
    private ImageView cleranIV;
    private String deviceSn;
    private ImageView eyeIV;
    Animation mAnimation;
    private Button nextBT;
    private String password;
    private EditText passwordET;
    private ImageView refresh;
    private RelativeLayout relativeLayout;
    private String ssid;
    private EditText ssidET;
    private CommonTitleBar titleBar;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_wifi_setup_connect;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.deviceSn = getIntent().getStringExtra("device_sn");
        initView();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.wifi_setup_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    WIFiSetupActivity.this.finish();
                }
            }
        });
        ImageView imageView = (ImageView) findViewById(R.id.wifi_setup_refresh);
        this.refresh = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WIFiSetupActivity.this.refresh.startAnimation(WIFiSetupActivity.this.mAnimation);
            }
        });
        this.mAnimation = AnimationUtils.loadAnimation(this, R.anim.anim_rotate_repeat);
        this.relativeLayout = (RelativeLayout) findViewById(R.id.wifi_setup_rl);
        this.passwordET = (EditText) findViewById(R.id.guide_wifi_password_et);
        this.changeNetwork = (TextView) findViewById(R.id.guide_wifi_config_change);
        this.ssidET = (EditText) findViewById(R.id.guide_wifi_ssid_et);
        this.changeNetwork.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent();
                intent.setAction("android.net.wifi.PICK_WIFI_NETWORK");
                WIFiSetupActivity.this.startActivity(intent);
            }
        });
        this.eyeIV = (ImageView) findViewById(R.id.guide_wifi_password_eye);
        this.passwordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        ImageView imageView2 = (ImageView) findViewById(R.id.guide_wifi_password_vis);
        this.cleranIV = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WIFiSetupActivity.this.passwordET.setText("");
            }
        });
        this.eyeIV.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WIFiSetupActivity.this.passwordET.getTransformationMethod() == HideReturnsTransformationMethod.getInstance()) {
                    WIFiSetupActivity.this.eyeIV.setImageResource(R.drawable.edit_not_display);
                    WIFiSetupActivity.this.passwordET.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    WIFiSetupActivity.this.eyeIV.setImageResource(R.drawable.edit_display);
                    WIFiSetupActivity.this.passwordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
            }
        });
        Button button = (Button) findViewById(R.id.guide_wifi_config_next);
        this.nextBT = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String string = WIFiSetupActivity.this.ssidET.getText().toString();
                String string2 = WIFiSetupActivity.this.passwordET.getText().toString();
                AppLog.log("ssid-->" + string);
                AppLog.log("password-->" + string2);
                if (string.isEmpty() || string2.isEmpty()) {
                    AppLog.log("密码或wifi不能为空");
                } else {
                    WIFiSetupActivity.this.show(string, string2);
                }
            }
        });
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (!NetworkUtils.getWifiEnabled()) {
            AppLog.log("open wifi");
            NetworkUtils.setWifiEnabled(true);
        }
        initData();
        NetworkUtils.registerNetworkStatusChangedListener(new NetworkUtils.OnNetworkStatusChangedListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.7
            @Override // com.blankj.utilcode.util.NetworkUtils.OnNetworkStatusChangedListener
            public void onDisconnected() {
            }

            @Override // com.blankj.utilcode.util.NetworkUtils.OnNetworkStatusChangedListener
            public void onConnected(NetworkUtils.NetworkType networkType) {
                AppLog.log(networkType.name());
                WIFiSetupActivity.this.runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WIFiSetupActivity.this.initData();
                    }
                });
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        closeP2P();
        NetworkUtils.unregisterNetworkStatusChangedListener(new NetworkUtils.OnNetworkStatusChangedListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.8
            @Override // com.blankj.utilcode.util.NetworkUtils.OnNetworkStatusChangedListener
            public void onConnected(NetworkUtils.NetworkType networkType) {
            }

            @Override // com.blankj.utilcode.util.NetworkUtils.OnNetworkStatusChangedListener
            public void onDisconnected() {
            }
        });
    }

    private void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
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
                case 50580:
                    if (!type.equals("312")) {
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
                configWIFI(aBusBase.getTag().toString());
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
        String str = this.password;
        if (str != null || str.length() > 7) {
            P2PStreamCall.getInstanceP2P().configWIFI(this.ssid, this.password, 3);
        } else {
            P2PStreamCall.getInstanceP2P().configWIFI(this.ssid, this.password, 1);
        }
    }

    public void configWIFI(String str) {
        AppLog.log(str);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                IosDialog.getDefaultDialog().setTitle(getString(R.string.dialog_reminder)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.11
                    @Override // com.mylhyl.circledialog.callback.ConfigTitle
                    public void onConfig(TitleParams titleParams) {
                        titleParams.textSize = 17;
                    }
                }).setText(getString(R.string.reset_wifi_message)).configText(new ConfigText() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.10
                    @Override // com.mylhyl.circledialog.callback.ConfigText
                    public void onConfig(TextParams textParams) {
                        textParams.padding = new int[]{20, 20, 20, 20};
                        textParams.textSize = 14;
                        textParams.textColor = WIFiSetupActivity.this.getResources().getColor(R.color.color_title_text_black);
                    }
                }).setPositive(getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.9
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        WIFiSetupActivity.this.setResult(200);
                        WIFiSetupActivity.this.finish();
                    }
                }).show(getSupportFragmentManager());
                closeP2P();
            } else {
                closeP2P();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        String ssid = getSSID();
        this.ssidET.setText(ssid);
        String value = DBUtils.getInstance().getValue("ssid_" + ssid);
        if (value != null) {
            this.passwordET.setText(value);
        } else {
            this.passwordET.setText("");
        }
    }

    public String getSSID() {
        String strTwo = two(this);
        if (strTwo == null || !strTwo.equals("<unknown ssid>")) {
            return strTwo;
        }
        AppLog.log("获取不到 ssid");
        return "";
    }

    public String two(Activity activity) {
        WifiManager wifiManager = (WifiManager) activity.getApplicationContext().getSystemService("wifi");
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        String ssid = connectionInfo.getSSID();
        int networkId = connectionInfo.getNetworkId();
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks != null) {
            for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                if (wifiConfiguration.networkId == networkId) {
                    ssid = wifiConfiguration.SSID;
                }
            }
        }
        return ssid.replace("\"", "");
    }

    public void show(String str, String str2) {
        BaseCircleDialog baseCircleDialog = this.baseCircleDialog;
        if (baseCircleDialog != null) {
            baseCircleDialog.dialogDismiss();
        }
        this.ssid = str;
        this.password = str2;
        this.baseCircleDialog = new CircleDialog.Builder().setTitle(getString(R.string.dialog_hint)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.17
            @Override // com.mylhyl.circledialog.callback.ConfigTitle
            public void onConfig(TitleParams titleParams) {
                titleParams.styleText = 1;
                titleParams.textSize = 18;
            }
        }).setWidth(0.8f).setTitleColor(getResources().getColor(R.color.color_title_text_black)).setText(getString(R.string.dialog_guide_wifi_config_reboot)).configText(new ConfigText() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.16
            @Override // com.mylhyl.circledialog.callback.ConfigText
            public void onConfig(TextParams textParams) {
                textParams.textColor = WIFiSetupActivity.this.getResources().getColor(R.color.color_title_text_black);
            }
        }).setPositive(getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppLog.log("config wifi");
                WIFiSetupActivity.this.connectDevice();
            }
        }).configPositive(new ConfigButton() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.14
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
            }
        }).setNegative(getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }).configNegative(new ConfigButton() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.12
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
            }
        }).show(getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice() {
        LoadingDialog.showDialog((Context) this, false);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.WIFiSetupActivity.18
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(DBUtils.getInstance().getDeviceInfo(WIFiSetupActivity.this.deviceSn));
            }
        });
    }
}
