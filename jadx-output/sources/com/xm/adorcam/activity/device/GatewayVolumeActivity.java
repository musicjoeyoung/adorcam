package com.xm.adorcam.activity.device;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.views.LoadingDialog;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class GatewayVolumeActivity extends BaseActivity {
    private DeviceInfo mDeviceInfo;
    private int progress = 50;
    private SeekBar seekBar;
    private CommonTitleBar titleBar;
    private TextView volumeTV;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_gateway_volume;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDeviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
        initView();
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
                    if (iHashCode != 1599) {
                        if (iHashCode == 189365986 && type.equals(Constants.BUS_SEND_CMD_LIST)) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (type.equals("21")) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                } else if (type.equals(Constants.BUS_ERROR_MESSAGE)) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (type.equals(Constants.BUS_ERROR_CONNECT)) {
                b = 1;
            } else {
                b = -1;
            }
            if (b == 0) {
                sendCmd();
                return;
            }
            if (b == 1) {
                p2pErrorConnect(aBusBase.getTag().toString());
            } else if (b == 2) {
                p2pErrorMessage(aBusBase.getTag().toString());
            } else {
                if (b != 3) {
                    return;
                }
                setCameraAlarmVolume(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect--->" + str);
        SnackBarUtils.topWarnMessage(this.titleBar, ResultCode.getP2PCodeMessage(Integer.valueOf(str).intValue()));
        closeP2P();
        this.seekBar.setProgress(this.progress);
        this.cmdMap.clear();
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage ------> " + str);
        try {
            SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
        this.seekBar.setProgress(this.progress);
        this.cmdMap.clear();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        Iterator<Integer> it = this.cmdMap.keySet().iterator();
        while (it.hasNext()) {
            if (((Integer) this.cmdMap.get(it.next())).intValue() == 21) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                P2PStreamCall.getInstanceP2P().setCameraAlarmVolume(0, this.seekBar.getProgress());
            }
        }
    }

    public void setCameraAlarmVolume(String str) {
        this.cmdMap.remove(21);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                int progress = this.seekBar.getProgress();
                this.progress = progress;
                this.mDeviceInfo.setSpeakerAlarmVol(progress);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.gateway_volume_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.GatewayVolumeActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    GatewayVolumeActivity.this.finish();
                }
            }
        });
        this.seekBar = (SeekBar) findViewById(R.id.gateway_volume_alarm_seek);
        this.volumeTV = (TextView) findViewById(R.id.gateway_volume_alarm_value);
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null) {
            int speakerAlarmVol = deviceInfo.getSpeakerAlarmVol();
            this.progress = speakerAlarmVol;
            if (speakerAlarmVol <= 0) {
                this.progress = 20;
            }
        }
        this.seekBar.setProgress(this.progress);
        this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.device.GatewayVolumeActivity.2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                GatewayVolumeActivity.this.setTextX(seekBar, i);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                GatewayVolumeActivity.this.cmdMap.put(21, 21);
                GatewayVolumeActivity.this.connectDevice();
            }
        });
        this.seekBar.post(new Runnable() { // from class: com.xm.adorcam.activity.device.GatewayVolumeActivity.3
            @Override // java.lang.Runnable
            public void run() {
                GatewayVolumeActivity gatewayVolumeActivity = GatewayVolumeActivity.this;
                gatewayVolumeActivity.setTextX(gatewayVolumeActivity.seekBar, GatewayVolumeActivity.this.progress);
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
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.device.GatewayVolumeActivity.4
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(GatewayVolumeActivity.this.mDeviceInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextX(SeekBar seekBar, int i) {
        this.volumeTV.setText(String.valueOf(i));
        float width = this.volumeTV.getWidth();
        float left = seekBar.getLeft();
        float fAbs = Math.abs(seekBar.getMax());
        float fDip2px = dip2px(this, 15.0f);
        this.volumeTV.setX((left - (width / 2.0f)) + fDip2px + (((seekBar.getWidth() - (fDip2px * 2.0f)) / fAbs) * i));
    }

    public int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
