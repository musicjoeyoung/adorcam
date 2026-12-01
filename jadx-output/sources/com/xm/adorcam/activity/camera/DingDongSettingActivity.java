package com.xm.adorcam.activity.camera;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mylhyl.circledialog.CircleDialog;
import com.mylhyl.circledialog.callback.ConfigButton;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.view.listener.OnCreateBodyViewListener;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.activity.device.DeviceInfoActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.TinkleBean;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.ToastUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.views.LoadingDialog;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.HttpUrl;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes2.dex */
public class DingDongSettingActivity extends BaseActivity implements View.OnClickListener {
    private String camera_sn;
    private View mCameraSettingBadgeView;
    private ImageView mCameraSettingCameraIcon;
    private TextView mCameraSettingInfoTv;
    private DeviceInfo mDeviceInfo;
    private TinkleBean mTinkleBean;
    private CommonTitleBar mTitleBar;
    private TextView mTvBellSet;
    private TextView mTvDeviceName;
    private TextView mTvEditName;
    private TextView mTvVolumeSet;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_dingdong_setting;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.camera_motion_title_bar);
        this.mTitleBar = commonTitleBar;
        commonTitleBar.getLeftImageButton().setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m1370x424bd669(view);
            }
        });
        this.mCameraSettingCameraIcon = (ImageView) findViewById(R.id.camera_setting_camera_icon);
        this.mTvDeviceName = (TextView) findViewById(R.id.tv_device_name);
        this.mCameraSettingInfoTv = (TextView) findViewById(R.id.camera_setting_info_tv);
        this.mCameraSettingBadgeView = findViewById(R.id.camera_setting_badge_view);
        this.mTvEditName = (TextView) findViewById(R.id.tv_edit_name);
        this.mTvBellSet = (TextView) findViewById(R.id.tv_bell_set);
        this.mTvVolumeSet = (TextView) findViewById(R.id.tv_volume_set);
        this.mTinkleBean = (TinkleBean) getIntent().getSerializableExtra(Constants.Intent.INTENT_KEY);
        this.camera_sn = getIntent().getStringExtra("camera_sn");
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(this.camera_sn);
        this.mDeviceInfo = deviceInfo;
        if (this.mTinkleBean == null || deviceInfo == null) {
            return;
        }
        findViewById(R.id.layout_info).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClick(view);
            }
        });
        findViewById(R.id.layout_guide).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClick(view);
            }
        });
        findViewById(R.id.layout_name).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClick(view);
            }
        });
        findViewById(R.id.layout_bell_set).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClick(view);
            }
        });
        findViewById(R.id.layout_volume_set).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClick(view);
            }
        });
        findViewById(R.id.bt_device_remove).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClick(view);
            }
        });
        initData();
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-xm-adorcam-activity-camera-DingDongSettingActivity, reason: not valid java name */
    /* synthetic */ void m1370x424bd669(View view) {
        onBackPressed();
    }

    private void initData() {
        this.mTvEditName.setText(this.mTinkleBean.getTinkle_name());
        this.mTvDeviceName.setText(this.mTinkleBean.getTinkle_name());
        this.mTvBellSet.setText(getString(R.string.text_bell) + this.mTinkleBean.getTinkle_music());
        this.mTvVolumeSet.setText(this.mTinkleBean.getTinkle_volume() + "%");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.bt_device_remove /* 2131296595 */:
                showDeleteTips();
                break;
            case R.id.layout_bell_set /* 2131297062 */:
                Intent intent = new Intent(this, (Class<?>) DingDongSoundActivity.class);
                intent.putExtra("camera_sn", this.camera_sn);
                intent.putExtra(Constants.Intent.INTENT_KEY, this.mTinkleBean);
                intent.putExtra("index", 1);
                startActivityForResult(intent, 2);
                break;
            case R.id.layout_guide /* 2131297067 */:
                startActivity(new Intent(this, (Class<?>) DingDongTipsActivity.class));
                break;
            case R.id.layout_info /* 2131297069 */:
                Intent intent2 = new Intent(this, (Class<?>) DeviceInfoActivity.class);
                intent2.putExtra("device_sn", this.camera_sn);
                intent2.putExtra(Constants.Intent.INTENT_KEY, this.mTinkleBean);
                startActivity(intent2);
                break;
            case R.id.layout_name /* 2131297072 */:
                Intent intent3 = new Intent(this, (Class<?>) DingDongNameActivity.class);
                intent3.putExtra("device_sn", this.mTinkleBean.getTinkle_sn());
                intent3.putExtra("name", this.mTinkleBean.getTinkle_name());
                intent3.putExtra("mode", R.string.text_ding_dong_change_name_succed);
                startActivityForResult(intent3, 0);
                break;
            case R.id.layout_volume_set /* 2131297075 */:
                Intent intent4 = new Intent(this, (Class<?>) DingDongSoundActivity.class);
                intent4.putExtra("camera_sn", this.camera_sn);
                intent4.putExtra(Constants.Intent.INTENT_KEY, this.mTinkleBean);
                startActivityForResult(intent4, 2);
                break;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 2 && intent != null) {
                TinkleBean tinkleBean = (TinkleBean) intent.getSerializableExtra(Constants.Intent.INTENT_KEY);
                if (tinkleBean != null) {
                    this.mTinkleBean.setTinkle_volume(tinkleBean.getTinkle_volume());
                    this.mTinkleBean.setTinkle_music(tinkleBean.getTinkle_music());
                    initData();
                }
            } else {
                EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_REFRESH_DEVICE));
                if (intent != null) {
                    updateInfo(intent.getStringExtra("device_sn"), intent.getStringExtra("name"));
                }
            }
            setResult(i2, intent);
        }
    }

    private void updateInfo(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.mTinkleBean.setTinkle_name(str2);
        initData();
    }

    private void showDeleteTips() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.dialog_delete_warning, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dialog_warning_message);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.dialog_title);
        viewInflate.findViewById(R.id.dialog_warning_icon).setVisibility(8);
        textView2.setText(R.string.delete_device);
        textView.setText(getString(R.string.dialog_remove_this_device).replace(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, ""));
        new CircleDialog.Builder().setWidth(0.75f).setBodyView(viewInflate, (OnCreateBodyViewListener) null).setCancelable(false).setCanceledOnTouchOutside(false).setPositive(getString(R.string.dialog_delete), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DingDongSettingActivity.this.connectDevice();
            }
        }).configPositive(new ConfigButton() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity.2
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
                buttonParams.textColor = Color.parseColor("#FD4A2E");
            }
        }).setNegative(getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }).show(getSupportFragmentManager());
    }

    /* JADX INFO: renamed from: com.xm.adorcam.activity.camera.DingDongSettingActivity$4, reason: invalid class name */
    class AnonymousClass4 implements OkHttpUtil.NetCall {
        final /* synthetic */ TinkleBean val$item;

        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
        public void failed(Call call, IOException iOException) {
        }

        AnonymousClass4(TinkleBean tinkleBean) {
            this.val$item = tinkleBean;
        }

        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
        public void success(Result result, Call call, String str) {
            if (result.isResult()) {
                Intent intent = new Intent();
                intent.putExtra(Constants.Intent.BUNDLE_DEVICE_SN_KEY, this.val$item.getTinkle_sn());
                DingDongSettingActivity.this.setResult(-1, intent);
                DingDongSettingActivity.this.mTitleBar.post(new Runnable() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$4$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1371xd4524025();
                    }
                });
                DingDongSettingActivity.this.mTitleBar.postDelayed(new Runnable() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity$4$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1372x613f5744();
                    }
                }, 1000L);
            }
        }

        /* JADX INFO: renamed from: lambda$success$0$com-xm-adorcam-activity-camera-DingDongSettingActivity$4, reason: not valid java name */
        /* synthetic */ void m1371xd4524025() {
            LoadingDialog.dismissDialog();
            ToastUtils.showToast(String.format(DingDongSettingActivity.this.getString(R.string.text_ding_dong_deleted), DingDongSettingActivity.this.mTinkleBean.getTinkle_name()));
        }

        /* JADX INFO: renamed from: lambda$success$1$com-xm-adorcam-activity-camera-DingDongSettingActivity$4, reason: not valid java name */
        /* synthetic */ void m1372x613f5744() {
            DingDongSettingActivity.this.finish();
        }

        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
        public void error(HttpErrorInfo httpErrorInfo) {
            LoadingDialog.dismissDialog();
        }
    }

    private void toDeleteDingDong(TinkleBean tinkleBean) {
        try {
            XMAccountController.deleteCameraSn(0, tinkleBean.getTinkle_sn(), new AnonymousClass4(tinkleBean));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice() {
        LoadingDialog.showDialog(this);
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.camera.DingDongSettingActivity.5
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(DingDongSettingActivity.this.mDeviceInfo);
            }
        });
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
                case 50801:
                    if (!type.equals("386")) {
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
                onDingDongDelete(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendCmd() {
        AppLog.log("发送命令");
        P2PStreamCall.getInstanceP2P().cleanTinkle(this.mTinkleBean.getTinkle_sn(), this.mTinkleBean.getTinkle_mac());
    }

    public void onDingDongDelete(String str) {
        AppLog.log("==================" + str);
        LoadingDialog.dismissDialog();
        closeP2P();
        toDeleteDingDong(this.mTinkleBean);
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect--->" + str);
        LoadingDialog.dismissDialog();
        closeP2P();
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage--->" + str);
        LoadingDialog.dismissDialog();
        closeP2P();
    }

    private void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        closeP2P();
    }
}
