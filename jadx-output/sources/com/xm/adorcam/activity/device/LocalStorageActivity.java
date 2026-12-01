package com.xm.adorcam.activity.device;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.mylhyl.circledialog.BaseCircleDialog;
import com.mylhyl.circledialog.CircleDialog;
import com.mylhyl.circledialog.callback.ConfigButton;
import com.mylhyl.circledialog.callback.ConfigText;
import com.mylhyl.circledialog.callback.ConfigTitle;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.mylhyl.circledialog.view.listener.OnCreateBodyViewListener;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.views.LoadingDialog;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Iterator;
import okhttp3.Call;
import okhttp3.HttpUrl;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class LocalStorageActivity extends BaseActivity {
    private TextView daysTV;
    private TextView freeTV;
    private DeviceInfo mDeviceInfo;
    private BaseCircleDialog mDialog;
    private TextView motionsTV;
    private int option;
    private CommonTitleBar titleBar;
    private TextView totalTV;
    private TextView usedTV;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_local_storage;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        showCardFormatDialog(getIntent().getIntExtra("card_state", 0));
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
        this.mDeviceInfo = deviceInfo;
        showCardFormatDialog(deviceInfo.getCardState());
        initView();
        refreshSDCard();
        long protectedTime = this.mDeviceInfo.getProtectedTime();
        if (protectedTime < 0) {
            protectedTime = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - protectedTime) / 86400000);
        this.daysTV.setText(getString(R.string.local_storage_protected).replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, iCurrentTimeMillis + ""));
        int motionsNum = this.mDeviceInfo.getMotionsNum();
        int i = motionsNum >= 0 ? motionsNum : 0;
        this.motionsTV.setText(getString(R.string.local_storage_motions).replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, i + ""));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        XMAccountController.getSDCardInfo(this.mDeviceInfo.getDeviceSn(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.1
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                AppLog.log(str + "------->");
                try {
                    JSONObject jSONObject = new JSONObject(str).getJSONObject(Constants.JsonKey.JSON_PAYLOAD_KEY);
                    if (jSONObject == null) {
                        return;
                    }
                    int i = jSONObject.getInt("card_state");
                    int i2 = jSONObject.getInt(Constants.JsonKey.JSON_FREE_KEY);
                    int i3 = jSONObject.getInt(Constants.JsonKey.JSON_USED_KEY);
                    int i4 = jSONObject.getInt(Constants.JsonKey.JSON_TOTAL_KEY);
                    LocalStorageActivity.this.mDeviceInfo.setCardState(i);
                    LocalStorageActivity.this.mDeviceInfo.setCardFree(i2);
                    LocalStorageActivity.this.mDeviceInfo.setCardTotal(i4);
                    LocalStorageActivity.this.mDeviceInfo.setCardUsed(i3);
                    DBUtils.getInstance().saveDeviceInfo(LocalStorageActivity.this.mDeviceInfo.getDeviceSn(), LocalStorageActivity.this.mDeviceInfo);
                    LocalStorageActivity.this.refreshSDCard();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                    return;
                }
                LocalStorageActivity localStorageActivity = LocalStorageActivity.this;
                SnackBarUtils.topErrorMessage(localStorageActivity, localStorageActivity.titleBar, LocalStorageActivity.this.getString(R.string.network_loading_error_string));
            }
        });
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.2
            @Override // java.lang.Runnable
            public void run() {
                LocalStorageActivity.this.cmdMap.put(102, 102);
                LocalStorageActivity.this.connectDevice(false);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        closeP2P();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusMsg(ABusBase aBusBase) {
        try {
            switch (aBusBase.getType()) {
                case "bus_error_connect":
                    p2pErrorConnect(aBusBase.getTag().toString());
                    break;
                case "bus_error_message":
                    p2pErrorMessage(aBusBase.getTag().toString());
                    break;
                case "bus_send_cmd":
                    sendCmd();
                    break;
                case "bus_error_event_116_connect":
                    p2pError116Connect(((Integer) aBusBase.getTag()).intValue());
                    break;
                case "102":
                    getSDCardInformation(aBusBase.getTag().toString());
                    break;
                case "23":
                    optionSDCard(aBusBase.getTag().toString());
                    break;
                case "302":
                    formatSDCard(aBusBase.getTag().toString());
                    break;
                case "sd_card_info":
                    getSDCardInfo(aBusBase.getTag().toString());
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect--->" + str);
        SnackBarUtils.topWarnMessage(this.titleBar, ResultCode.getP2PCodeMessage(Integer.valueOf(str).intValue()));
        closeP2P();
        this.cmdMap.clear();
    }

    public void p2pError116Connect(int i) {
        AppLog.log("p2pError116Connect cmdid = " + i);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        sendCmd();
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage ------> " + str);
        try {
            int i = new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY);
            if (i != 9999) {
                SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
        this.cmdMap.clear();
    }

    public void sendCmd() {
        try {
            Thread.sleep(500L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        AppLog.log("发送命令");
        sendDate();
    }

    private void sendDate() {
        if (this.cmdMap != null) {
            Iterator<Integer> it = this.cmdMap.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) this.cmdMap.get(it.next())).intValue();
                if (iIntValue == 23) {
                    P2PStreamCall.getInstanceP2P().optionSDCard(this.option);
                } else if (iIntValue == 102) {
                    AppLog.log("------>xMP2P_CMD_SDINFO");
                    P2PStreamCall.getInstanceP2P().getSDCardInformation();
                } else if (iIntValue == 302) {
                    P2PStreamCall.getInstanceP2P().formatSDCard();
                }
            }
        }
    }

    public void getSDCardInformation(String str) {
        try {
            AppLog.log("getSDCardInformation -->" + str);
            this.cmdMap.remove(102);
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                try {
                    int i = jSONObject.getInt("card_state");
                    int i2 = jSONObject.getInt(Constants.JsonKey.JSON_FREE_KEY);
                    int i3 = jSONObject.getInt(Constants.JsonKey.JSON_USED_KEY);
                    int i4 = jSONObject.getInt(Constants.JsonKey.JSON_TOTAL_KEY);
                    this.mDeviceInfo.setCardState(i);
                    this.mDeviceInfo.setCardFree(i2);
                    this.mDeviceInfo.setCardTotal(i4);
                    this.mDeviceInfo.setCardUsed(i3);
                    DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
                } catch (Exception e) {
                    AppLog.log(e.toString());
                }
            }
            refreshSDCard();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        closeP2P();
    }

    public void optionSDCard(String str) {
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.cmdMap.remove(23);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void formatSDCard(String str) {
        AppLog.log("formatSDCard sn = " + this.mDeviceInfo.getDeviceSn() + ", name = " + this.mDeviceInfo.getName() + ", jsonString = " + str);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.cmdMap.remove(302);
                refreshSDCard();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
        Toast.makeText(this, getString(R.string.format_success_string), 0).show();
    }

    public void getSDCardInfo(String str) {
        AppLog.log("getSDCardInfo sn = " + this.mDeviceInfo.getDeviceSn() + ", name = " + this.mDeviceInfo.getName() + ", jsonString = " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("device_sn");
            if (string != null && string.equals(this.mDeviceInfo.getDeviceSn())) {
                AppLog.log("相同SN--> 刷新存储信息");
                try {
                    int i = jSONObject.getInt("card_state");
                    int i2 = jSONObject.getInt(Constants.JsonKey.JSON_FREE_KEY);
                    int i3 = jSONObject.getInt(Constants.JsonKey.JSON_USED_KEY);
                    int i4 = jSONObject.getInt(Constants.JsonKey.JSON_TOTAL_KEY);
                    this.mDeviceInfo.setCardState(i);
                    this.mDeviceInfo.setCardFree(i2);
                    this.mDeviceInfo.setCardTotal(i4);
                    this.mDeviceInfo.setCardUsed(i3);
                    DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
                } catch (Exception e) {
                    AppLog.log(e.toString());
                }
                refreshSDCard();
                return;
            }
            AppLog.log("不是相同SN-->");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void onLocalStorageRepair(View view) {
        this.option = 2;
        this.cmdMap.put(23, 23);
        connectDevice(true);
    }

    public void onLocalStorageClear(View view) {
        this.option = 1;
        this.cmdMap.put(23, 23);
        connectDevice(true);
    }

    public void onLocalStorageFormat(View view) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_delete_warning, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.dialog_warning_message)).setText(getString(R.string.local_storage_format_message));
        new CircleDialog.Builder().setWidth(0.8f).setBodyView(viewInflate, (OnCreateBodyViewListener) null).setCancelable(false).setCanceledOnTouchOutside(false).setPositive(getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                LoadingDialog.showDialog(LocalStorageActivity.this);
                LocalStorageActivity.this.cmdMap.put(302, 302);
                LocalStorageActivity.this.connectDevice(true);
            }
        }).configPositive(new ConfigButton() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.4
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
                buttonParams.textColor = LocalStorageActivity.this.getResources().getColor(R.color.color_text_error_red);
            }
        }).setNegative(getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        }).show(getSupportFragmentManager());
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.local_storage_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.6
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    LocalStorageActivity.this.finish();
                }
            }
        });
        this.freeTV = (TextView) findViewById(R.id.local_storage_available);
        this.totalTV = (TextView) findViewById(R.id.local_storage_total);
        this.usedTV = (TextView) findViewById(R.id.local_storage_clips);
        this.daysTV = (TextView) findViewById(R.id.local_storage_day);
        this.motionsTV = (TextView) findViewById(R.id.local_storage_motions);
    }

    private void showCardFormatDialog(int i) {
        if (i == 2 && this.mDialog == null) {
            this.mDialog = new CircleDialog.Builder().setTitle(getString(R.string.tf_card_need_format)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.11
                @Override // com.mylhyl.circledialog.callback.ConfigTitle
                public void onConfig(TitleParams titleParams) {
                    titleParams.styleText = 0;
                    titleParams.textSize = 16;
                }
            }).setWidth(0.8f).setTitleColor(getResources().getColor(R.color.color_title_text_black)).setText(getString(R.string.tf_card_format_hint_info_string)).configText(new ConfigText() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.10
                @Override // com.mylhyl.circledialog.callback.ConfigText
                public void onConfig(TextParams textParams) {
                    textParams.textSize = 14;
                    textParams.textColor = LocalStorageActivity.this.getResources().getColor(R.color.color_title_text_black);
                }
            }).setPositive(getString(R.string.dialog_ok), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LocalStorageActivity.this.cmdMap.put(302, 302);
                    LocalStorageActivity.this.connectDevice(true);
                    LocalStorageActivity.this.mDialog.dialogDismiss();
                    LocalStorageActivity.this.mDialog = null;
                }
            }).configPositive(new ConfigButton() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.8
                @Override // com.mylhyl.circledialog.callback.ConfigButton
                public void onConfig(ButtonParams buttonParams) {
                }
            }).setNegative(getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (LocalStorageActivity.this.mDialog != null) {
                        LocalStorageActivity.this.mDialog.dialogDismiss();
                    }
                    LocalStorageActivity.this.mDialog = null;
                }
            }).show(getSupportFragmentManager());
        }
    }

    private void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice(boolean z) {
        if (z) {
            LoadingDialog.showDialog((Context) this, false);
        }
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.12
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(LocalStorageActivity.this.mDeviceInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshSDCard() {
        runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.device.LocalStorageActivity.13
            @Override // java.lang.Runnable
            public void run() {
                if (LocalStorageActivity.this.mDeviceInfo != null) {
                    if (LocalStorageActivity.this.mDeviceInfo.getCardState() == 1) {
                        DecimalFormat decimalFormat = new DecimalFormat("#0.00");
                        LocalStorageActivity.this.usedTV.setText(decimalFormat.format(LocalStorageActivity.this.mDeviceInfo.getCardUsed() / 1024.0d) + "GB");
                        LocalStorageActivity.this.freeTV.setText(decimalFormat.format(((double) LocalStorageActivity.this.mDeviceInfo.getCardFree()) / 1024.0d) + "GB");
                        LocalStorageActivity.this.totalTV.setText(decimalFormat.format(((double) LocalStorageActivity.this.mDeviceInfo.getCardTotal()) / 1024.0d) + "GB");
                        return;
                    }
                    if (LocalStorageActivity.this.mDeviceInfo.getCardState() == 0) {
                        LocalStorageActivity.this.usedTV.setText("0.00GB");
                        LocalStorageActivity.this.freeTV.setText("0.00GB");
                        LocalStorageActivity.this.totalTV.setText("0.00GB");
                        return;
                    }
                    LocalStorageActivity.this.mDeviceInfo.getCardState();
                }
            }
        });
    }
}
