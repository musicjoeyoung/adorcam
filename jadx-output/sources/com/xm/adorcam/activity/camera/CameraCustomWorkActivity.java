package com.xm.adorcam.activity.camera;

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
public class CameraCustomWorkActivity extends BaseActivity {
    private int clip;
    private TextView clipText;
    private DeviceInfo mDeviceInfo;
    private int mode;
    private SeekBar seekBarClip;
    private SeekBar seekBarTrigger;
    private CommonTitleBar titleBar;
    private int trigger;
    private TextView triggerText;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_camera_custom_work;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_sn");
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(stringExtra);
        this.mDeviceInfo = deviceInfo;
        this.mode = deviceInfo.getWorkMode();
        CameraCustomWork cameraCustomWork = DBUtils.getInstance().getCameraCustomWork(stringExtra);
        if (cameraCustomWork == null) {
            this.clip = 30;
            this.trigger = 3;
        } else {
            this.clip = cameraCustomWork.getClip();
            this.trigger = cameraCustomWork.getTrigger();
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

    public void setCameraWorkMode(String str) {
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.mDeviceInfo.setWorkMode(this.mode);
                this.mDeviceInfo.setClipLength(this.clip);
                this.mDeviceInfo.setReTrigger(this.trigger);
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
                if (this.mode == 3) {
                    CameraCustomWork cameraCustomWork = new CameraCustomWork();
                    cameraCustomWork.setClip(this.clip);
                    cameraCustomWork.setTrigger(this.trigger);
                    DBUtils.getInstance().saveCameraCustomWork(this.mDeviceInfo.getDeviceSn(), cameraCustomWork);
                }
            } else {
                this.seekBarTrigger.setProgress(this.trigger);
                this.seekBarClip.setProgress(this.clip);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void sendCmd() {
        this.clip = this.seekBarClip.getProgress() + 8;
        this.trigger = this.seekBarTrigger.getProgress() + 3;
        AppLog.log("发送命令");
        P2PStreamCall.getInstanceP2P().setCameraWorkMode(this.mode, this.clip, this.trigger);
    }

    private synchronized void connectDevice() {
        LoadingDialog.showDialog((Context) this, false);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.1
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(CameraCustomWorkActivity.this.mDeviceInfo);
            }
        });
    }

    private synchronized void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    private void initView() {
        this.titleBar = (CommonTitleBar) findViewById(R.id.camera_custom_work_title_bar);
        this.seekBarClip = (SeekBar) findViewById(R.id.camera_custom_work_seek_clip);
        this.seekBarTrigger = (SeekBar) findViewById(R.id.camera_custom_work_seek_trigger);
        this.seekBarClip.setProgress(this.clip - 8);
        this.seekBarTrigger.setProgress(this.trigger - 3);
        this.clipText = (TextView) findViewById(R.id.camera_custom_work_seek_text);
        this.triggerText = (TextView) findViewById(R.id.camera_custom_work_seek_rigger_text);
        this.titleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.2
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    CameraCustomWorkActivity.this.finish();
                }
            }
        });
        init();
        this.seekBarClip.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.3
            @Override // java.lang.Runnable
            public void run() {
                CameraCustomWorkActivity cameraCustomWorkActivity = CameraCustomWorkActivity.this;
                cameraCustomWorkActivity.setClipTextX(cameraCustomWorkActivity.seekBarClip, CameraCustomWorkActivity.this.seekBarClip.getProgress());
            }
        });
        this.seekBarTrigger.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.4
            @Override // java.lang.Runnable
            public void run() {
                CameraCustomWorkActivity cameraCustomWorkActivity = CameraCustomWorkActivity.this;
                cameraCustomWorkActivity.setTriggerTextX(cameraCustomWorkActivity.seekBarTrigger, CameraCustomWorkActivity.this.seekBarTrigger.getProgress());
            }
        });
    }

    private void init() {
        this.seekBarClip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                CameraCustomWorkActivity.this.setClipTextX(seekBar, i);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                AppLog.log("seekBar.getProgress()-->" + seekBar.getProgress());
                AppLog.log("seekBarTrigger.getProgress()-->" + CameraCustomWorkActivity.this.seekBarTrigger.getProgress());
                CameraCustomWorkActivity.this.postCustomWork(seekBar.getProgress(), CameraCustomWorkActivity.this.seekBarTrigger.getProgress());
            }
        });
        this.seekBarTrigger.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                CameraCustomWorkActivity.this.setTriggerTextX(seekBar, i);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                AppLog.log("seekBar.getProgress()-->" + CameraCustomWorkActivity.this.seekBarClip.getProgress());
                AppLog.log("seekBarTrigger.getProgress()-->" + seekBar.getProgress());
                CameraCustomWorkActivity cameraCustomWorkActivity = CameraCustomWorkActivity.this;
                cameraCustomWorkActivity.postCustomWork(cameraCustomWorkActivity.seekBarClip.getProgress(), seekBar.getProgress());
            }
        });
    }

    public int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClipTextX(SeekBar seekBar, int i) {
        this.clipText.setText((i + 8) + "s");
        float width = (float) this.clipText.getWidth();
        float left = (float) seekBar.getLeft();
        float fAbs = (float) Math.abs(seekBar.getMax());
        float fDip2px = dip2px(this, 15.0f);
        this.clipText.setX((left - (width / 2.0f)) + fDip2px + (((seekBar.getWidth() - (fDip2px * 2.0f)) / fAbs) * i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTriggerTextX(SeekBar seekBar, int i) {
        this.triggerText.setText((i + 3) + "s");
        float width = (float) this.triggerText.getWidth();
        float left = (float) seekBar.getLeft();
        float fAbs = (float) Math.abs(seekBar.getMax());
        float fDip2px = dip2px(this, 15.0f);
        this.triggerText.setX((left - (width / 2.0f)) + fDip2px + (((seekBar.getWidth() - (fDip2px * 2.0f)) / fAbs) * i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postCustomWork(int i, int i2) {
        if (this.mode == 3) {
            connectDevice();
            return;
        }
        LoadingDialog.showDialog((Context) this, false);
        this.clip = i + 8;
        this.trigger = i2 + 3;
        XMAccountController.postCameraWorkMode(this.mDeviceInfo.getDeviceSn(), this.clip, this.trigger, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.7
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                AppLog.log(str);
                LoadingDialog.dismissDialog();
                if (result.isResult()) {
                    CameraCustomWork cameraCustomWork = new CameraCustomWork();
                    cameraCustomWork.setTrigger(CameraCustomWorkActivity.this.trigger);
                    cameraCustomWork.setClip(CameraCustomWorkActivity.this.clip);
                    DBUtils.getInstance().saveCameraCustomWork(CameraCustomWorkActivity.this.mDeviceInfo.getDeviceSn(), cameraCustomWork);
                    return;
                }
                CameraCustomWorkActivity.this.runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraCustomWorkActivity.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CameraCustomWorkActivity.this.seekBarClip.setProgress(CameraCustomWorkActivity.this.clip);
                        CameraCustomWorkActivity.this.seekBarTrigger.setProgress(CameraCustomWorkActivity.this.trigger);
                    }
                });
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                    return;
                }
                CameraCustomWorkActivity cameraCustomWorkActivity = CameraCustomWorkActivity.this;
                SnackBarUtils.topErrorMessage(cameraCustomWorkActivity, cameraCustomWorkActivity.titleBar, CameraCustomWorkActivity.this.getString(R.string.network_loading_error_string));
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                LoadingDialog.dismissDialog();
                AppLog.log(iOException.getMessage());
            }
        });
    }
}
