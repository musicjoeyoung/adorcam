package com.xm.adorcam.activity.camera;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.kyleduo.switchbutton.SwitchButton;
import com.mylhyl.circledialog.CircleDialog;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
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
import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.APPToDevS;
import java.util.HashMap;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CameraAudioSettingActivity extends BaseActivity {
    private LinearLayout linearLayout;
    private DeviceInfo mDeviceInfo;
    private boolean micOn;
    private int micProgress;
    private SwitchButton micSB;
    private SeekBar micSeekBar;
    private TextView micVolumeTV;
    private SeekBar seekBar;
    private SeekBar seekBarSpeaker;
    private boolean speakerOn;
    private SwitchButton speakerSB;
    private CommonTitleBar titleBar;
    private TextView volume;
    private TextView volumeTV;
    private int progressSpeaker = 0;
    private int progress = 50;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_camera_audio;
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

    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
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
                case "21":
                    setCameraAlarmVolume(aBusBase.getTag().toString());
                    break;
                case "367":
                    setCameraVolume(aBusBase.getTag().toString());
                    break;
                case "377":
                    setDeviceMicVolume(aBusBase.getTag().toString());
                    break;
                case "4":
                    openMic(aBusBase.getTag().toString());
                    break;
                case "5":
                    closeCameraMic(aBusBase.getTag().toString());
                    break;
                case "6":
                    openCameraSpeaker(aBusBase.getTag().toString());
                    break;
                case "7":
                    closeCameraSpeaker(aBusBase.getTag().toString());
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
        this.seekBarSpeaker.setProgress(this.progressSpeaker);
        this.seekBarSpeaker.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.1
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.volume, CameraAudioSettingActivity.this.seekBarSpeaker, CameraAudioSettingActivity.this.progressSpeaker);
            }
        });
        this.micSeekBar.setProgress(this.micProgress);
        this.micSeekBar.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.2
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.micVolumeTV, CameraAudioSettingActivity.this.micSeekBar, CameraAudioSettingActivity.this.micProgress);
            }
        });
        this.cmdMap.clear();
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage ------> " + str);
        try {
            SnackBarUtils.topErrorMessage(this, this.titleBar, ResultCode.getP2PCodeMessage(new JSONObject(str).getInt(Constants.JsonKey.JSON_ERRNO_KEY)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.seekBarSpeaker.setProgress(this.progressSpeaker);
        this.seekBarSpeaker.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.3
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.volume, CameraAudioSettingActivity.this.seekBarSpeaker, CameraAudioSettingActivity.this.progressSpeaker);
            }
        });
        this.micSeekBar.setProgress(this.micProgress);
        this.micSeekBar.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.4
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.micVolumeTV, CameraAudioSettingActivity.this.micSeekBar, CameraAudioSettingActivity.this.micProgress);
            }
        });
        closeP2P();
        this.cmdMap.clear();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        try {
            Thread.sleep(500L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Iterator<Integer> it = this.cmdMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) this.cmdMap.get(it.next())).intValue();
            if (iIntValue == 4) {
                P2PStreamCall.getInstanceP2P().openCameraMic();
            } else if (iIntValue == 5) {
                P2PStreamCall.getInstanceP2P().closeCameraMic();
            } else if (iIntValue == 6) {
                P2PStreamCall.getInstanceP2P().openCameraSpeaker();
            } else if (iIntValue == 7) {
                P2PStreamCall.getInstanceP2P().closeCameraSpeaker();
            } else if (iIntValue == 21) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                P2PStreamCall.getInstanceP2P().setCameraAlarmVolume(0, this.seekBar.getProgress());
            } else if (iIntValue == 367) {
                P2PStreamCall.getInstanceP2P().setCameraVolume(0, this.seekBarSpeaker.getProgress());
            } else if (iIntValue == 377) {
                XMLog.log("mic -->");
                P2PStreamCall.getInstanceP2P().setDeviceMicVol(this.micSeekBar.getProgress());
            }
        }
    }

    public void setCameraAlarmVolume(String str) {
        AppLog.log(str);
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

    public void setCameraVolume(String str) {
        AppLog.log(str);
        this.cmdMap.remove(21);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                int progress = this.seekBarSpeaker.getProgress();
                this.progressSpeaker = progress;
                this.mDeviceInfo.setSpeakerVol(progress);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void setDeviceMicVolume(String str) {
        AppLog.log(str);
        this.cmdMap.remove(Integer.valueOf(APPToDevS.xMP2P_CMD_SET_DEVICE_MIC_VOL));
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                int progress = this.micSeekBar.getProgress();
                this.micProgress = progress;
                this.mDeviceInfo.setMicVol(progress);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void openMic(String str) {
        AppLog.log(str);
        this.cmdMap.remove(4);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.micOn = true;
                this.mDeviceInfo.setMicState(1);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void closeCameraMic(String str) {
        AppLog.log(str);
        this.cmdMap.remove(5);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.micOn = false;
                this.mDeviceInfo.setMicState(0);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void openCameraSpeaker(String str) {
        AppLog.log(str);
        this.cmdMap.remove(6);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.speakerOn = true;
                this.mDeviceInfo.setSpeakerState(1);
                this.linearLayout.setVisibility(0);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void closeCameraSpeaker(String str) {
        AppLog.log(str);
        this.cmdMap.remove(7);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.speakerOn = false;
                this.mDeviceInfo.setSpeakerState(0);
                this.linearLayout.setVisibility(8);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.camera_audio_setting_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.5
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    CameraAudioSettingActivity.this.finish();
                }
            }
        });
        this.micSB = (SwitchButton) findViewById(R.id.camera_audio_setting_mic_sb);
        this.speakerSB = (SwitchButton) findViewById(R.id.camera_audio_setting_speaker_sb);
        this.seekBarSpeaker = (SeekBar) findViewById(R.id.camera_audio_setting_speaker_seek);
        this.micSeekBar = (SeekBar) findViewById(R.id.gateway_volume_mic_seek);
        this.linearLayout = (LinearLayout) findViewById(R.id.camera_audio_setting_speaker_volume_ll);
        this.volume = (TextView) findViewById(R.id.camera_audio_setting_speaker_value);
        this.micVolumeTV = (TextView) findViewById(R.id.gateway_volume_mic_value);
        this.progressSpeaker = this.mDeviceInfo.getSpeakerVol();
        this.micProgress = this.mDeviceInfo.getMicVol();
        int i = this.progressSpeaker;
        if (i <= 0) {
            this.seekBarSpeaker.setProgress(1);
        } else {
            this.seekBarSpeaker.setProgress(i);
        }
        int i2 = this.micProgress;
        if (i2 < 50) {
            this.micSeekBar.setProgress(90);
        } else {
            this.micSeekBar.setProgress(i2);
        }
        this.seekBarSpeaker.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.6
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.volume, CameraAudioSettingActivity.this.seekBarSpeaker, CameraAudioSettingActivity.this.seekBarSpeaker.getProgress());
            }
        });
        this.micSeekBar.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.7
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.micVolumeTV, CameraAudioSettingActivity.this.micSeekBar, CameraAudioSettingActivity.this.micSeekBar.getProgress());
            }
        });
        this.micSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.8
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.micVolumeTV, seekBar, i3);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                HashMap<Integer, Object> map = CameraAudioSettingActivity.this.cmdMap;
                Integer numValueOf = Integer.valueOf(APPToDevS.xMP2P_CMD_SET_DEVICE_MIC_VOL);
                map.put(numValueOf, numValueOf);
                CameraAudioSettingActivity.this.connectDevice();
            }
        });
        this.seekBarSpeaker.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.9
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.volume, seekBar, i3);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                HashMap<Integer, Object> map = CameraAudioSettingActivity.this.cmdMap;
                Integer numValueOf = Integer.valueOf(APPToDevS.xMP2P_CMD_SET_DSP_VOL);
                map.put(numValueOf, numValueOf);
                CameraAudioSettingActivity.this.connectDevice();
            }
        });
        this.micSB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.10
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AppLog.log("isChecked---->" + z);
                if (CameraAudioSettingActivity.this.micOn == z) {
                    AppLog.log("相同操作, 不处理");
                    return;
                }
                if (!z) {
                    CircleDialog.Builder builderShowTitleAndMessage = IosDialog.showTitleAndMessage(CameraAudioSettingActivity.this.getString(R.string.camera_audio_turn_off_title), CameraAudioSettingActivity.this.getString(R.string.camera_audio_turn_off_mic_message));
                    builderShowTitleAndMessage.setPositive(CameraAudioSettingActivity.this.getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.10.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            CameraAudioSettingActivity.this.micSB.setEnabled(false);
                            CameraAudioSettingActivity.this.cmdMap.put(5, 5);
                            CameraAudioSettingActivity.this.connectDevice();
                        }
                    }).setNegative(CameraAudioSettingActivity.this.getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.10.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            CameraAudioSettingActivity.this.micSB.setChecked(true);
                        }
                    });
                    builderShowTitleAndMessage.show(CameraAudioSettingActivity.this.getSupportFragmentManager());
                } else {
                    AppLog.log("发送 打开camera on");
                    CameraAudioSettingActivity.this.micSB.setEnabled(false);
                    CameraAudioSettingActivity.this.cmdMap.put(4, 4);
                    CameraAudioSettingActivity.this.connectDevice();
                }
            }
        });
        this.speakerSB.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AppLog.log("isChecked---->" + z);
                if (CameraAudioSettingActivity.this.speakerOn == z) {
                    AppLog.log("相同操作, 不处理");
                    return;
                }
                if (!z) {
                    CircleDialog.Builder builderShowTitleAndMessage = IosDialog.showTitleAndMessage(CameraAudioSettingActivity.this.getString(R.string.camera_audio_turn_off_title), CameraAudioSettingActivity.this.getString(R.string.camera_audio_turn_off_mic_message));
                    builderShowTitleAndMessage.setPositive(CameraAudioSettingActivity.this.getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.11.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            CameraAudioSettingActivity.this.speakerSB.setEnabled(false);
                            CameraAudioSettingActivity.this.cmdMap.put(7, 7);
                            CameraAudioSettingActivity.this.connectDevice();
                        }
                    }).setNegative(CameraAudioSettingActivity.this.getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.11.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            CameraAudioSettingActivity.this.speakerSB.setChecked(true);
                        }
                    });
                    builderShowTitleAndMessage.show(CameraAudioSettingActivity.this.getSupportFragmentManager());
                } else {
                    CameraAudioSettingActivity.this.speakerSB.setEnabled(false);
                    CameraAudioSettingActivity.this.cmdMap.put(6, 6);
                    CameraAudioSettingActivity.this.connectDevice();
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
                this.progress = 1;
            }
        }
        this.seekBar.setProgress(this.progress);
        this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.12
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.volumeTV, seekBar, i3);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                CameraAudioSettingActivity.this.cmdMap.put(21, 21);
                CameraAudioSettingActivity.this.connectDevice();
            }
        });
        this.seekBar.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.13
            @Override // java.lang.Runnable
            public void run() {
                CameraAudioSettingActivity cameraAudioSettingActivity = CameraAudioSettingActivity.this;
                cameraAudioSettingActivity.setVolumeTextX(cameraAudioSettingActivity.volumeTV, CameraAudioSettingActivity.this.seekBar, CameraAudioSettingActivity.this.progress);
            }
        });
        DeviceInfo deviceInfo2 = this.mDeviceInfo;
        if (deviceInfo2 != null) {
            this.micOn = deviceInfo2.getMicState() != 0;
            this.speakerOn = this.mDeviceInfo.getSpeakerState() != 0;
            this.micSB.setChecked(this.micOn);
            this.speakerSB.setChecked(this.speakerOn);
            if (this.speakerOn) {
                this.linearLayout.setVisibility(0);
            } else {
                this.linearLayout.setVisibility(8);
            }
        }
    }

    private void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
        this.micSB.setEnabled(true);
        this.speakerSB.setEnabled(true);
        if (this.micOn != this.micSB.isChecked()) {
            this.micSB.setChecked(this.micOn);
        }
        if (this.speakerOn != this.speakerSB.isChecked()) {
            this.speakerSB.setChecked(this.speakerOn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice() {
        LoadingDialog.showDialog((Context) this, true);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraAudioSettingActivity.14
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(CameraAudioSettingActivity.this.mDeviceInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVolumeTextX(TextView textView, SeekBar seekBar, int i) {
        textView.setText(String.valueOf(i));
        float width = textView.getWidth();
        float left = seekBar.getLeft();
        float fAbs = Math.abs(seekBar.getMax());
        if (seekBar == this.micSeekBar) {
            fAbs = Math.abs(seekBar.getMax() - 50);
        }
        float fDip2px = dip2px(this, 15.0f);
        float width2 = (seekBar.getWidth() - (fDip2px * 2.0f)) / fAbs;
        float f = i;
        if (seekBar == this.micSeekBar) {
            f = i - 50;
        }
        textView.setX((left - (width / 2.0f)) + fDip2px + (width2 * f));
    }

    public int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
