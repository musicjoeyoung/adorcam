package com.xm.adorcam.activity.device;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lzy.okgo.OkGo;
import com.mylhyl.circledialog.BaseCircleDialog;
import com.mylhyl.circledialog.CircleDialog;
import com.mylhyl.circledialog.callback.ConfigButton;
import com.mylhyl.circledialog.callback.ConfigText;
import com.mylhyl.circledialog.callback.ConfigTitle;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.mylhyl.circledialog.view.listener.OnCreateBodyViewListener;
import com.ns.yc.ycprogresslib.ProgressBarUtils;
import com.ns.yc.ycprogresslib.RingProgressBar;
import com.wang.avi.AVLoadingIndicatorView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.TinkleBean;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.entity.resp.RespDevVerInfo;
import com.xm.adorcam.entity.resp.RespOTAInfo;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.DateUtlis;
import com.xm.adorcam.utils.FileUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.ToastUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.LoadingDialog;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.ParseException;
import java.util.List;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceInfoActivity extends BaseActivity {
    private TextView IPTV;
    private TextView MacTV;
    BaseCircleDialog baseCircleDialog;
    CircleDialog.Builder builder;
    Call call;
    private DevInfoHandler devInfoHandler;
    BaseCircleDialog dialog;
    AVLoadingIndicatorView indicatorView;
    private DeviceInfo mDeviceInfo;
    private TinkleBean mTinkleBean;
    private TextView modelTV;
    RingProgressBar ringProgressBar;
    private TextView serialTV;
    private CommonTitleBar titleBar;
    TextView updateResult;
    ImageView updateResultIV;
    private LinearLayout versionLL;
    private long loadTime = 0;
    private long endUpdate = OkGo.DEFAULT_MILLISECONDS;
    private boolean resultUpdate = false;
    boolean latest = true;
    int progress = 0;
    long progressTime = 2500;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_device_info;
    }

    public void mqttUpdateMessage(String str) {
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(128, 128);
        this.devInfoHandler = new DevInfoHandler(this);
        initView();
        String stringExtra = getIntent().getStringExtra("device_sn");
        this.serialTV.setText(stringExtra);
        this.mDeviceInfo = DBUtils.getInstance().getDeviceInfo(stringExtra);
        AppLog.log("mDeviceInfo = " + this.mDeviceInfo);
        TinkleBean tinkleBean = (TinkleBean) getIntent().getSerializableExtra(Constants.Intent.INTENT_KEY);
        this.mTinkleBean = tinkleBean;
        if (tinkleBean != null) {
            findViewById(R.id.layout_ip).setVisibility(8);
            getDeviceVersion(this.mTinkleBean.getTinkle_sn(), true);
            this.MacTV.setText(this.mTinkleBean.getTinkle_mac());
            this.serialTV.setText(this.mTinkleBean.getTinkle_sn());
            return;
        }
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null) {
            if (deviceInfo.getIpAddr() == null) {
                this.IPTV.setText("0.0.0.0");
            } else {
                this.IPTV.setText(this.mDeviceInfo.getIpAddr());
            }
            if (this.mDeviceInfo.getMacAddr() == null) {
                this.MacTV.setText("00:00:00:00:00:00");
            } else {
                this.MacTV.setText(this.mDeviceInfo.getMacAddr().toUpperCase());
            }
            getDeviceVersion(this.mDeviceInfo.getDeviceSn(), true);
        }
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
    protected void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeActivity() {
        this.devInfoHandler.removeMessages(1);
        this.devInfoHandler.removeMessages(2);
        this.devInfoHandler.removeMessages(3);
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            closeActivity();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void checkUpdate(final RespOTAInfo respOTAInfo) {
        this.versionLL.removeAllViews();
        if (respOTAInfo == null || respOTAInfo.getOta_list() == null) {
            return;
        }
        List<RespDevVerInfo> ota_list = respOTAInfo.getOta_list();
        this.latest = true;
        for (int i = 0; i < ota_list.size(); i++) {
            RespDevVerInfo respDevVerInfo = ota_list.get(i);
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.item_version_layout, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.item_version_name);
            if (respDevVerInfo.getOta_type().equals("WIFI")) {
                textView.setText("WiFi");
            } else {
                textView.setText(respDevVerInfo.getOta_type());
            }
            ((TextView) viewInflate.findViewById(R.id.item_version_num)).setText(respDevVerInfo.getVersion());
            try {
                ((TextView) viewInflate.findViewById(R.id.item_version_date)).setText(DateUtlis.longToString(respDevVerInfo.getBuild_date(), "yy-MM-dd HH:mm:ss"));
            } catch (ParseException e) {
                e.printStackTrace();
            }
            if (!respDevVerInfo.isLatest()) {
                this.latest = false;
            }
            if (i == ota_list.size() - 1) {
                viewInflate.findViewById(R.id.item_version_line).setVisibility(8);
            }
            this.versionLL.addView(viewInflate);
            AppLog.log(respDevVerInfo.getVersion());
        }
        this.versionLL.setVisibility(0);
        this.versionLL.post(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.1
            @Override // java.lang.Runnable
            public void run() {
                AppLog.log("----->关闭dialog");
                LoadingDialog.dismissDialog();
                if (respOTAInfo.getCamera_status() == 0) {
                    DeviceInfoActivity deviceInfoActivity = DeviceInfoActivity.this;
                    deviceInfoActivity.showUpdate(deviceInfoActivity.latest);
                    return;
                }
                AppLog.log("已经在升级了--->");
                DeviceInfoActivity.this.resultUpdate = true;
                DeviceInfoActivity.this.devInfoHandler.removeMessages(2);
                DeviceInfoActivity.this.devInfoHandler.sendEmptyMessageDelayed(2, DeviceInfoActivity.this.endUpdate);
                DeviceInfoActivity.this.loadTime = 10000L;
                DeviceInfoActivity.this.devInfoHandler.removeMessages(1);
                DeviceInfoActivity.this.devInfoHandler.sendEmptyMessageDelayed(1, DeviceInfoActivity.this.loadTime);
                DeviceInfoActivity.this.showUpdateStatus();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpdate(boolean z) {
        if (!z) {
            BaseCircleDialog baseCircleDialog = this.dialog;
            if (baseCircleDialog != null) {
                baseCircleDialog.dialogDismiss();
            }
            if (this.mTinkleBean == null && this.mDeviceInfo.getDeviceType() != 1 && this.mDeviceInfo.getBattery() < 20 && this.mDeviceInfo.getBattery() != -1) {
                BaseCircleDialog baseCircleDialog2 = this.dialog;
                if (baseCircleDialog2 != null) {
                    baseCircleDialog2.dialogDismiss();
                }
                this.dialog = new CircleDialog.Builder().setWidth(0.75f).setText(getString(R.string.update_message_battery_low)).setTextColor(Color.parseColor("#000000")).setCancelable(false).setCanceledOnTouchOutside(false).setTitle(getString(R.string.update_message_battery_low_title)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.3
                    @Override // com.mylhyl.circledialog.callback.ConfigTitle
                    public void onConfig(TitleParams titleParams) {
                        titleParams.textSize = 17;
                    }
                }).configText(new ConfigText() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.2
                    @Override // com.mylhyl.circledialog.callback.ConfigText
                    public void onConfig(TextParams textParams) {
                        textParams.textSize = 14;
                    }
                }).setPositive(getString(R.string.dialog_ok), null).show(getSupportFragmentManager());
                return;
            }
            CircleDialog.Builder builderShowNegativeAndPositive = IosDialog.showNegativeAndPositive(getString(R.string.dialog_new_version), getString(R.string.dialog_upgrade_now), getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (DeviceInfoActivity.this.mTinkleBean == null) {
                        MMKVUtils.getCardInstant().encode(DeviceInfoActivity.this.mDeviceInfo.getDeviceSn(), System.currentTimeMillis());
                    }
                    DeviceInfoActivity.this.connectDevice();
                }
            }, new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            });
            builderShowNegativeAndPositive.setTitle(getString(R.string.new_version_title)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.7
                @Override // com.mylhyl.circledialog.callback.ConfigTitle
                public void onConfig(TitleParams titleParams) {
                    titleParams.textSize = 17;
                }
            }).configText(new ConfigText() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.6
                @Override // com.mylhyl.circledialog.callback.ConfigText
                public void onConfig(TextParams textParams) {
                    textParams.textSize = 14;
                }
            });
            this.dialog = builderShowNegativeAndPositive.show(getSupportFragmentManager());
            return;
        }
        SnackBarUtils.bottomSuccessMessage(this.titleBar, getString(R.string.gateway_setting_latest_version));
    }

    private void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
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
                case 50800:
                    if (!type.equals("385")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 1507427:
                    if (!type.equals("1004")) {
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
                case 1820495207:
                    if (!type.equals(Constants.BUS_MQTT_CAMERA_UPDATE)) {
                        b = -1;
                    } else {
                        b = 5;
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
                return;
            }
            if (b == 3) {
                notifyGateWayNewVersion(aBusBase.getTag().toString());
            } else if (b == 4) {
                notifyTinkleCheckVersion(aBusBase.getTag().toString());
            } else {
                if (b != 5) {
                    return;
                }
                mqttUpdateMessage(aBusBase.getTag().toString());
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
        this.resultUpdate = false;
        if (this.mTinkleBean == null) {
            P2PStreamCall.getInstanceP2P().notifyGateWayNewVersion(0);
        } else {
            P2PStreamCall.getInstanceP2P().notifyTinkleCheckVersion();
        }
    }

    public void notifyGateWayNewVersion(String str) {
        closeP2P();
        this.resultUpdate = true;
        this.devInfoHandler.removeMessages(2);
        this.devInfoHandler.sendEmptyMessageDelayed(2, this.endUpdate);
        this.loadTime = 10000L;
        this.devInfoHandler.removeMessages(1);
        this.devInfoHandler.sendEmptyMessageDelayed(1, this.loadTime);
        showUpdateStatus();
    }

    public void notifyTinkleCheckVersion(String str) {
        notifyGateWayNewVersion(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStatus(final int i) {
        runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.8
            @Override // java.lang.Runnable
            public void run() {
                if (i == 1) {
                    if (DeviceInfoActivity.this.baseCircleDialog == null || !DeviceInfoActivity.this.baseCircleDialog.isVisible()) {
                        DeviceInfoActivity.this.showUpdateStatus();
                    }
                    DeviceInfoActivity.this.ringProgressBar.setVisibility(0);
                    DeviceInfoActivity.this.indicatorView.setVisibility(8);
                    DeviceInfoActivity.this.devInfoHandler.removeMessages(3);
                    DeviceInfoActivity.this.devInfoHandler.sendEmptyMessage(3);
                    return;
                }
                if (DeviceInfoActivity.this.resultUpdate) {
                    DeviceInfoActivity.this.progress = 0;
                    DeviceInfoActivity.this.resultUpdate = false;
                    DeviceInfoActivity.this.devInfoHandler.removeMessages(1);
                    if (DeviceInfoActivity.this.call != null) {
                        AppLog.log("是否在执行-->" + DeviceInfoActivity.this.call.isExecuted());
                        DeviceInfoActivity.this.call.cancel();
                    }
                    DeviceInfoActivity.this.updateResult.setText(DeviceInfoActivity.this.getString(R.string.gateway_setting_device_info_update_completed));
                    DeviceInfoActivity.this.updateResultIV.setVisibility(0);
                    DeviceInfoActivity.this.indicatorView.setVisibility(8);
                    DeviceInfoActivity.this.ringProgressBar.setVisibility(8);
                    DeviceInfoActivity.this.builder.setNegative(DeviceInfoActivity.this.getString(R.string.dialog_ok), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.8.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (DeviceInfoActivity.this.mTinkleBean == null) {
                                DeviceInfoActivity.this.mDeviceInfo.setUpdateStatus(0);
                                DBUtils.getInstance().saveDeviceInfo(DeviceInfoActivity.this.mDeviceInfo.getDeviceSn(), DeviceInfoActivity.this.mDeviceInfo);
                                DeviceInfoActivity.this.setResult(201);
                            }
                            DeviceInfoActivity.this.finish();
                        }
                    }).refresh();
                    return;
                }
                DeviceInfoActivity.this.progress = 0;
                DeviceInfoActivity.this.resultUpdate = false;
                DeviceInfoActivity.this.devInfoHandler.removeMessages(1);
                DeviceInfoActivity.this.devInfoHandler.removeMessages(3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpdateStatus() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_update_status, (ViewGroup) null);
        RingProgressBar ringProgressBar = (RingProgressBar) viewInflate.findViewById(R.id.bar_percent);
        this.ringProgressBar = ringProgressBar;
        ringProgressBar.setProgress(this.progress);
        this.ringProgressBar.setProgressMax(100);
        this.ringProgressBar.setDotColor(getResources().getColor(R.color.colorAccent));
        this.ringProgressBar.setDotBgColor(getResources().getColor(R.color.color_user_menu_email));
        this.ringProgressBar.setPercentTextColor(getResources().getColor(R.color.color_activity_black));
        this.ringProgressBar.setPercentTextSize(ProgressBarUtils.dp2px(this, 16.0f));
        this.ringProgressBar.setShowMode(1);
        this.ringProgressBar.setUnitText("%");
        this.ringProgressBar.setUnitTextSize(ProgressBarUtils.dp2px(this, 16.0f));
        this.ringProgressBar.setUnitTextColor(getResources().getColor(R.color.color_activity_black));
        this.updateResult = (TextView) viewInflate.findViewById(R.id.dialog_camera_update_result);
        StringBuilder sb = new StringBuilder();
        String string = getResources().getString(R.string.dialog_camera_is_updating2);
        sb.append(getResources().getString(R.string.dialog_camera_is_updating));
        sb.append(string);
        String string2 = sb.toString();
        int iIndexOf = string2.indexOf(getResources().getString(R.string.dialog_camera_is_updating2));
        AppLog.log(string2.length() + " | " + iIndexOf + " | " + string.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.9
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(DeviceInfoActivity.this.getResources().getColor(R.color.color_text_error_red));
            }
        }, iIndexOf, string.length() + iIndexOf, 33);
        this.updateResult.setText(spannableStringBuilder);
        this.updateResultIV = (ImageView) viewInflate.findViewById(R.id.dialog_camera_update_result_iv);
        this.indicatorView = (AVLoadingIndicatorView) viewInflate.findViewById(R.id.dialog_camera_update_result_av);
        this.builder = new CircleDialog.Builder().configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.10
            @Override // com.mylhyl.circledialog.callback.ConfigTitle
            public void onConfig(TitleParams titleParams) {
                titleParams.styleText = 1;
                titleParams.backgroundColor = DeviceInfoActivity.this.getResources().getColor(R.color.color_title_text_white);
                titleParams.padding = new int[]{15, 15, 15, 15};
            }
        }).setWidth(0.75f).setCancelable(false).setCanceledOnTouchOutside(false);
        BaseCircleDialog baseCircleDialog = this.baseCircleDialog;
        if (baseCircleDialog != null && baseCircleDialog.isVisible()) {
            this.baseCircleDialog.dialogDismiss();
        }
        this.baseCircleDialog = this.builder.setTitle(getString(R.string.dialog_hint)).setBodyView(viewInflate, (OnCreateBodyViewListener) null).setCancelable(false).setCanceledOnTouchOutside(false).configNegative(new ConfigButton() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.11
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
                buttonParams.backgroundColor = DeviceInfoActivity.this.getResources().getColor(R.color.color_title_text_white);
                buttonParams.textColor = DeviceInfoActivity.this.getResources().getColor(R.color.color_title_devices);
            }
        }).setNegative(getString(R.string.dialog_background_update), null).show(getSupportFragmentManager());
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.device_version_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.12
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    DeviceInfoActivity.this.closeActivity();
                }
            }
        });
        this.versionLL = (LinearLayout) findViewById(R.id.a_device_version_ll);
        this.serialTV = (TextView) findViewById(R.id.a_device_info_sn);
        this.IPTV = (TextView) findViewById(R.id.a_device_info_ip);
        this.MacTV = (TextView) findViewById(R.id.a_device_info_mac);
        findViewById(R.id.iv_copy).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m1424x466fc216(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-xm-adorcam-activity-device-DeviceInfoActivity, reason: not valid java name */
    /* synthetic */ void m1424x466fc216(View view) {
        FileUtils.copyStringClipboard(this, Constants.JsonKey.JSON_SN_KEY, this.serialTV.getText().toString());
        ToastUtils.showToast(getString(R.string.text_copied));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDeviceVersion(final String str, boolean z) {
        if (z) {
            LoadingDialog.showDialog(this);
        }
        this.call = XMAccountController.getCameraSnVersionInfo(str, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.13
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str2) {
                AppLog.log(str2);
                if (!result.isResult()) {
                    DeviceInfoActivity deviceInfoActivity = DeviceInfoActivity.this;
                    SnackBarUtils.topErrorMessage(deviceInfoActivity, deviceInfoActivity.titleBar, result.getMsg());
                    LoadingDialog.dismissDialog();
                    return;
                }
                final RespOTAInfo respOTAInfoSaveDeviceVersion = DBUtils.saveDeviceVersion(str, str2);
                if (!DeviceInfoActivity.this.resultUpdate) {
                    DeviceInfoActivity.this.runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.13.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DeviceInfoActivity.this.checkUpdate(respOTAInfoSaveDeviceVersion);
                        }
                    });
                } else {
                    LoadingDialog.dismissDialog();
                    DeviceInfoActivity.this.devInfoHandler.removeMessages(2);
                    DeviceInfoActivity.this.updateStatus(respOTAInfoSaveDeviceVersion.getCamera_status());
                }
                AppLog.log("升级状态--->" + respOTAInfoSaveDeviceVersion.getCamera_status());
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
                DeviceInfoActivity deviceInfoActivity = DeviceInfoActivity.this;
                SnackBarUtils.topErrorMessage(deviceInfoActivity, deviceInfoActivity.titleBar, DeviceInfoActivity.this.getString(R.string.network_loading_error_string));
            }
        });
    }

    public void onCheckUpdate(View view) {
        if (this.mTinkleBean == null && this.mDeviceInfo.getDeviceType() != 1 && this.mDeviceInfo.getBattery() < 20 && this.mDeviceInfo.getBattery() != -1) {
            BaseCircleDialog baseCircleDialog = this.dialog;
            if (baseCircleDialog != null) {
                baseCircleDialog.dialogDismiss();
            }
            this.dialog = new CircleDialog.Builder().setWidth(0.75f).setText(getString(R.string.update_message_battery_low)).setTextColor(Color.parseColor("#000000")).setCancelable(false).setCanceledOnTouchOutside(false).setTitle(getString(R.string.update_message_battery_low_title)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.15
                @Override // com.mylhyl.circledialog.callback.ConfigTitle
                public void onConfig(TitleParams titleParams) {
                    titleParams.textSize = 17;
                }
            }).configText(new ConfigText() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.14
                @Override // com.mylhyl.circledialog.callback.ConfigText
                public void onConfig(TextParams textParams) {
                    textParams.textSize = 14;
                }
            }).setPositive(getString(R.string.dialog_ok), null).show(getSupportFragmentManager());
            return;
        }
        TinkleBean tinkleBean = this.mTinkleBean;
        if (tinkleBean == null) {
            getDeviceVersion(this.mDeviceInfo.getDeviceSn(), true);
        } else {
            getDeviceVersion(tinkleBean.getTinkle_sn(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice() {
        LoadingDialog.showDialog(this);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceInfoActivity.16
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(DeviceInfoActivity.this.mDeviceInfo);
            }
        });
    }

    class DevInfoHandler extends Handler {
        WeakReference<Activity> mActivityReference;

        DevInfoHandler(Activity activity) {
            this.mActivityReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.mActivityReference.get() != null) {
                int i = message.what;
                if (i == 1) {
                    if (DeviceInfoActivity.this.mTinkleBean == null) {
                        DeviceInfoActivity deviceInfoActivity = DeviceInfoActivity.this;
                        deviceInfoActivity.getDeviceVersion(deviceInfoActivity.mDeviceInfo.getDeviceSn(), false);
                    } else {
                        DeviceInfoActivity deviceInfoActivity2 = DeviceInfoActivity.this;
                        deviceInfoActivity2.getDeviceVersion(deviceInfoActivity2.mTinkleBean.getTinkle_sn(), false);
                    }
                    DeviceInfoActivity.this.loadTime = 30000L;
                    if (DeviceInfoActivity.this.resultUpdate) {
                        sendEmptyMessageDelayed(1, DeviceInfoActivity.this.loadTime);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    removeMessages(1);
                    return;
                }
                if (i != 3) {
                    return;
                }
                DeviceInfoActivity.this.progress++;
                if (DeviceInfoActivity.this.resultUpdate) {
                    if (DeviceInfoActivity.this.progress >= 97) {
                        DeviceInfoActivity.this.progress = 97;
                    }
                    sendEmptyMessageDelayed(3, DeviceInfoActivity.this.progressTime);
                    DeviceInfoActivity.this.ringProgressBar.setProgress(DeviceInfoActivity.this.progress);
                }
            }
        }
    }
}
