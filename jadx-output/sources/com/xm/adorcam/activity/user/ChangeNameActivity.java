package com.xm.adorcam.activity.user;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.mylhyl.circledialog.BaseCircleDialog;
import com.optimus.edittextfield.EditTextField;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.views.LoadingDialog;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes2.dex */
public class ChangeNameActivity extends BaseActivity {
    private TextView cameraNameTV;
    private BaseCircleDialog dialog;
    private int index;
    private DeviceInfo mDeviceInfo;
    private EditTextField nickNameET;
    private String oldName;
    private String saveText;
    private CommonTitleBar titleBar;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_change_name;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.index = getIntent().getIntExtra("index", 0);
        initView();
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    private void initNickName() {
        this.oldName = getIntent().getStringExtra("name");
        String stringExtra = getIntent().getStringExtra("email_name");
        this.nickNameET.setText(this.oldName + "");
        this.nickNameET.setHint(stringExtra + "");
        this.titleBar.getCenterTextView().setText(R.string.account_change_name_title);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.user.ChangeNameActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    ChangeNameActivity.this.finish();
                    return;
                }
                if (i == 3) {
                    if (ChangeNameActivity.this.oldName.equals(ChangeNameActivity.this.nickNameET.getText().toString())) {
                        ChangeNameActivity.this.finish();
                    } else {
                        LoadingDialog.showDialog(ChangeNameActivity.this);
                        XMAccountController.changeUserInfo(ChangeNameActivity.this.nickNameET.getText().toString(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.ChangeNameActivity.1.1
                            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                            public void success(Result result, Call call, String str2) {
                                AppLog.log(str2);
                                if (result.isResult()) {
                                    DBUtils.getInstance().setUserName(ChangeNameActivity.this.nickNameET.getText().toString());
                                    ChangeNameActivity.this.finish();
                                }
                                LoadingDialog.dismissDialog();
                            }

                            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                            public void failed(Call call, IOException iOException) {
                                LoadingDialog.dismissDialog();
                            }

                            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                            public void error(HttpErrorInfo httpErrorInfo) {
                                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                                    return;
                                }
                                SnackBarUtils.topErrorMessage(ChangeNameActivity.this, ChangeNameActivity.this.titleBar, ChangeNameActivity.this.getString(R.string.network_loading_error_string));
                            }
                        });
                    }
                }
            }
        });
    }

    private void initCameraName() {
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
        this.mDeviceInfo = deviceInfo;
        if (deviceInfo == null) {
            return;
        }
        this.titleBar.getCenterTextView().setText(R.string.account_change_name_title_camera);
        String name = this.mDeviceInfo.getName();
        this.oldName = name;
        this.nickNameET.setText(name);
        this.nickNameET.setHint(this.oldName);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.user.ChangeNameActivity.2
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    ChangeNameActivity.this.finish();
                    return;
                }
                if (i == 3) {
                    if (ChangeNameActivity.this.oldName.equals(ChangeNameActivity.this.nickNameET.getText().toString())) {
                        ChangeNameActivity.this.finish();
                        return;
                    }
                    final String string = ChangeNameActivity.this.nickNameET.getText().toString();
                    if (string.isEmpty() || string.length() > 32 || string.getBytes(StandardCharsets.UTF_8).length > 32) {
                        String string2 = ChangeNameActivity.this.getResources().getString(R.string.dialog_hint);
                        String string3 = ChangeNameActivity.this.getResources().getString(R.string.change_name_restrictions_str);
                        if (ChangeNameActivity.this.dialog == null) {
                            ChangeNameActivity.this.dialog = IosDialog.showTitleAndMessage(string2, string3).setPositive(ChangeNameActivity.this.getString(R.string.dialog_ok), new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.ChangeNameActivity.2.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view2) {
                                }
                            }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xm.adorcam.activity.user.ChangeNameActivity.2.1
                                @Override // android.content.DialogInterface.OnDismissListener
                                public void onDismiss(DialogInterface dialogInterface) {
                                    ChangeNameActivity.this.dialog = null;
                                }
                            }).show(ChangeNameActivity.this.getSupportFragmentManager());
                            return;
                        }
                        return;
                    }
                    LoadingDialog.showDialog(ChangeNameActivity.this);
                    XMAccountController.changeCameraName(ChangeNameActivity.this.mDeviceInfo.getDeviceSn(), string, ChangeNameActivity.this.mDeviceInfo.getDeviceType(), -1, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.ChangeNameActivity.2.3
                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void success(Result result, Call call, String str2) {
                            AppLog.log(str2);
                            LoadingDialog.dismissDialog();
                            if (result.isResult()) {
                                ChangeNameActivity.this.mDeviceInfo.setName(string);
                                DBUtils.getInstance().saveDeviceInfo(ChangeNameActivity.this.mDeviceInfo.getDeviceSn(), ChangeNameActivity.this.mDeviceInfo);
                                EventBus.getDefault().postSticky(ABusBase.newInstance(Constants.BUS_LIST_RESET));
                                Intent intent = new Intent();
                                intent.putExtra(Constants.Intent.INTENT_CHANGE_DEVICE_NAME_KEY, string);
                                ChangeNameActivity.this.setResult(202, intent);
                                ChangeNameActivity.this.finish();
                                return;
                            }
                            SnackBarUtils.topErrorMessage(ChangeNameActivity.this, ChangeNameActivity.this.titleBar, ResultCode.getCodeMessage(result.getCode()));
                        }

                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void failed(Call call, IOException iOException) {
                            AppLog.log(iOException.toString());
                            LoadingDialog.dismissDialog();
                        }

                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void error(HttpErrorInfo httpErrorInfo) {
                            if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                                return;
                            }
                            SnackBarUtils.topErrorMessage(ChangeNameActivity.this, ChangeNameActivity.this.titleBar, ChangeNameActivity.this.getString(R.string.network_loading_error_string));
                        }
                    });
                }
            }
        });
    }

    private void initView() {
        this.nickNameET = (EditTextField) findViewById(R.id.account_change_name_et);
        this.titleBar = (CommonTitleBar) findViewById(R.id.account_change_name_title_bar);
        TextView textView = (TextView) findViewById(R.id.account_change_name_camera);
        this.cameraNameTV = textView;
        textView.setVisibility(8);
        this.titleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        if (this.index == 1) {
            initCameraName();
            this.cameraNameTV.setVisibility(0);
        } else {
            initNickName();
        }
    }
}
