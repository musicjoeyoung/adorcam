package com.xm.adorcam.activity.camera;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.mylhyl.circledialog.CircleDialog;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.activity.device.DeviceInfoActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.CmdList;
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
public class CameraSpotlightActivity extends BaseActivity {
    private CmdList<Integer> cmdList = new CmdList<>();
    private DeviceInfo mDeviceInfo;
    private int progress;
    private SeekBar seekBar;
    private TextView sen;
    private TextView senMessage;
    private LinearLayout sensitivityLL;
    private CommonTitleBar titleBar;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_camera_spotlight;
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
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setTextX(this.seekBar, this.progress);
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
                    if (iHashCode != 1606) {
                        if (iHashCode == 189365986 && type.equals(Constants.BUS_SEND_CMD_LIST)) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (type.equals("28")) {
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
                setSpotlightResult(aBusBase.getTag().toString());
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
                builderShowTitleAndMessage.setPositive(getString(R.string.gateway_version_check_firmware), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.CameraSpotlightActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Intent intent = new Intent(CameraSpotlightActivity.this, (Class<?>) DeviceInfoActivity.class);
                        intent.putExtra("device_sn", CameraSpotlightActivity.this.mDeviceInfo.getDeviceSn());
                        CameraSpotlightActivity.this.startActivity(intent);
                        CameraSpotlightActivity.this.finish();
                    }
                }).setNegative(getString(R.string.dialog_exit), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.CameraSpotlightActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        CameraSpotlightActivity.this.finish();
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

    public void setSpotlightResult(String str) {
        AppLog.log(str);
        try {
            if (new JSONObject(str).getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                this.mDeviceInfo.setSpotlightBri(this.seekBar.getProgress());
                this.progress = this.seekBar.getProgress();
                DBUtils.getInstance().saveDeviceInfo(this.mDeviceInfo.getDeviceSn(), this.mDeviceInfo);
            } else {
                this.seekBar.setProgress(this.progress);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        closeP2P();
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        P2PStreamCall.getInstanceP2P().setSpotlight(1, this.seekBar.getProgress());
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.camera_motion_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.camera.CameraSpotlightActivity.3
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    CameraSpotlightActivity.this.finish();
                }
            }
        });
        this.seekBar = (SeekBar) findViewById(R.id.camera_motion_sensitivity_seek);
        this.senMessage = (TextView) findViewById(R.id.camera_motion_sensitivity_message);
        this.sen = (TextView) findViewById(R.id.camera_motion_sensitivity_sen);
        this.sensitivityLL = (LinearLayout) findViewById(R.id.camera_motion_sensitivity_ll);
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null) {
            int spotlightBri = deviceInfo.getSpotlightBri();
            this.progress = spotlightBri;
            if (spotlightBri == -1) {
                this.progress = 100;
            }
            this.seekBar.setProgress(this.progress);
        }
        this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.xm.adorcam.activity.camera.CameraSpotlightActivity.4
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                CameraSpotlightActivity.this.setTextX(seekBar, i);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                CameraSpotlightActivity.this.connectDevice();
            }
        });
        this.seekBar.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraSpotlightActivity.5
            @Override // java.lang.Runnable
            public void run() {
                CameraSpotlightActivity cameraSpotlightActivity = CameraSpotlightActivity.this;
                cameraSpotlightActivity.setTextX(cameraSpotlightActivity.seekBar, CameraSpotlightActivity.this.progress);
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
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.CameraSpotlightActivity.6
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(CameraSpotlightActivity.this.mDeviceInfo);
            }
        });
    }

    public int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextX(SeekBar seekBar, int i) {
        this.sen.setText(String.valueOf(i));
        float width = this.sen.getWidth();
        float left = seekBar.getLeft();
        float fAbs = Math.abs(seekBar.getMax() - 40);
        float fDip2px = dip2px(this, 15.0f);
        this.sen.setX((left - (width / 2.0f)) + fDip2px + (((seekBar.getWidth() - (fDip2px * 2.0f)) / fAbs) * (i - 40)));
    }
}
