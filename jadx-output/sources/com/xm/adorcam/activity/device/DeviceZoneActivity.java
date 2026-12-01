package com.xm.adorcam.activity.device;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.SearchView;
import com.blankj.utilcode.constant.TimeConstants;
import com.flod.loadingbutton.LoadingButton;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.adapter.TimeZoneAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.TimeZoneInfo;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.CmdList;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.views.LoadingDialog;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceZoneActivity extends BaseActivity {
    private TimeZoneAdapter adapter;
    private String countries;
    private int formatTime;
    private ListView listView;
    private DeviceInfo mDeviceInfo;
    private LoadingButton saveButton;
    private SearchView searchET;
    private TimeZoneInfo timeZoneInfo;
    private CommonTitleBar titleBar;
    private int zone;
    private List<TimeZoneInfo> list = new ArrayList();
    private List<TimeZoneInfo> searchList = new ArrayList();
    private CmdList<Integer> cmdList = new CmdList<>();

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_device_zone;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_sn");
        this.formatTime = getIntent().getIntExtra(Constants.Intent.INTENT_FORMAT_TIME_KEY, 0);
        this.mDeviceInfo = DBUtils.getInstance().getDeviceInfo(stringExtra);
        this.list.clear();
        initView();
        initData();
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
                case 50581:
                    if (!type.equals("313")) {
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
                syncTime(aBusBase.getTag().toString());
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
            if (this.cmdList.get(0).intValue() == 313) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                this.zone = this.timeZoneInfo.getZone();
                this.countries = this.timeZoneInfo.getRegion();
                AppLog.log("zone--->" + this.zone);
                AppLog.log("getRegion--->" + this.timeZoneInfo.getRegion());
                P2PStreamCall.getInstanceP2P().syncDeviceTime(jCurrentTimeMillis, this.zone, this.countries, this.formatTime);
            }
            this.cmdList.remove(0);
        }
    }

    public void syncTime(String str) {
        closeP2P();
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.mDeviceInfo.setZone(this.zone);
                this.mDeviceInfo.setCountries(this.countries);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
                finish();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void initView() {
        this.titleBar = (CommonTitleBar) findViewById(R.id.gateway_time_zone_title_bar);
        this.listView = (ListView) findViewById(R.id.gateway_time_zone_list_view);
        this.searchET = (SearchView) findViewById(R.id.gateway_time_zone_search);
        LoadingButton loadingButton = (LoadingButton) findViewById(R.id.gateway_time_zone_save);
        this.saveButton = loadingButton;
        loadingButton.setEnabled(false);
        this.saveButton.setBackgroundResource(R.drawable.shape_corner_duf_item);
        this.saveButton.setEnableShrink(false).setLoadingEndDrawableSize(60).setLoadingStrokeWidth((int) (this.saveButton.getTextSize() * 0.14f));
        this.titleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.DeviceZoneActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    DeviceZoneActivity.this.finish();
                }
            }
        });
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xm.adorcam.activity.device.DeviceZoneActivity.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                DeviceZoneActivity.this.adapter.setSelectedPosition(i);
                DeviceZoneActivity deviceZoneActivity = DeviceZoneActivity.this;
                deviceZoneActivity.timeZoneInfo = (TimeZoneInfo) deviceZoneActivity.searchList.get(i);
                DeviceZoneActivity.this.adapter.notifyDataSetChanged();
                AppLog.log(((TimeZoneInfo) DeviceZoneActivity.this.searchList.get(i)).getZone() + "----->zone");
                DeviceZoneActivity.this.saveButton.setEnabled(true);
                DeviceZoneActivity.this.saveButton.setBackgroundResource(R.drawable.shape_corner_green_item);
            }
        });
        this.searchET.setIconifiedByDefault(false);
        this.searchET.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.xm.adorcam.activity.device.DeviceZoneActivity.3
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                AppLog.log("onQueryTextSubmit--->" + str);
                return false;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                AppLog.log("onQueryTextChange--->" + str);
                DeviceZoneActivity deviceZoneActivity = DeviceZoneActivity.this;
                deviceZoneActivity.setListViewData(deviceZoneActivity.searchData(str));
                return false;
            }
        });
    }

    private void initData() {
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceZoneActivity.4
            @Override // java.lang.Runnable
            public void run() {
                DeviceZoneActivity.this.list.clear();
                String[] availableIDs = TimeZone.getAvailableIDs();
                for (int i = 0; i < availableIDs.length; i++) {
                    TimeZone timeZone = TimeZone.getTimeZone(availableIDs[i]);
                    if (availableIDs[i].matches(".*/.*")) {
                        TimeZoneInfo timeZoneInfo = new TimeZoneInfo();
                        int rawOffset = timeZone.getRawOffset();
                        if (timeZone.useDaylightTime()) {
                            rawOffset += timeZone.getDSTSavings();
                        }
                        timeZoneInfo.setZone(rawOffset / 1000);
                        String strTrim = availableIDs[i].replaceAll(".*/", "/").replaceAll("_", "").trim();
                        String str = availableIDs[i].split("/")[0];
                        if (strTrim.equals("/Shanghai")) {
                            AppLog.log("---->" + strTrim);
                            strTrim = "/Beijing";
                        }
                        timeZoneInfo.setZoneName(String.format("GMT%s%02d:%02d", rawOffset >= 0 ? MqttTopic.SINGLE_LEVEL_WILDCARD : com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER, Integer.valueOf(Math.abs(rawOffset) / TimeConstants.HOUR), Integer.valueOf(Math.abs(rawOffset / TimeConstants.MIN) % 60)));
                        timeZoneInfo.setRegion(str + strTrim);
                        DeviceZoneActivity.this.list.add(timeZoneInfo);
                        DeviceZoneActivity.this.searchList.add(timeZoneInfo);
                    }
                }
                DeviceZoneActivity deviceZoneActivity = DeviceZoneActivity.this;
                deviceZoneActivity.setListViewData(deviceZoneActivity.list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListViewData(List<TimeZoneInfo> list) {
        this.adapter = new TimeZoneAdapter(list, this);
        runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceZoneActivity.5
            @Override // java.lang.Runnable
            public void run() {
                DeviceZoneActivity.this.listView.setAdapter((ListAdapter) DeviceZoneActivity.this.adapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<TimeZoneInfo> searchData(String str) {
        this.searchList.clear();
        for (TimeZoneInfo timeZoneInfo : this.list) {
            if (timeZoneInfo.getRegion().toLowerCase().contains(str.toLowerCase())) {
                this.searchList.add(timeZoneInfo);
            }
        }
        this.saveButton.setEnabled(false);
        this.saveButton.setBackgroundResource(R.drawable.shape_corner_duf_item);
        return this.searchList;
    }

    public void onSaveTimeZone(View view) {
        this.saveButton.setEnabled(false);
        this.searchET.setEnabled(false);
        this.saveButton.setBackgroundResource(R.drawable.shape_corner_duf_item);
        this.cmdList.add(313);
        connectDevice();
    }

    private synchronized void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
        this.cmdList.clear();
    }

    private synchronized void connectDevice() {
        LoadingDialog.showDialog((Context) this, false);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.DeviceZoneActivity.6
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(DeviceZoneActivity.this.mDeviceInfo);
            }
        });
    }
}
