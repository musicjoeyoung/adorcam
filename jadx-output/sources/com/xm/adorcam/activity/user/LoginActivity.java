package com.xm.adorcam.activity.user;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.flod.loadingbutton.LoadingButton;
import com.google.gson.Gson;
import com.lzy.okgo.cookie.SerializableCookie;
import com.mylhyl.circledialog.callback.ConfigText;
import com.mylhyl.circledialog.callback.ConfigTitle;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.activity.home.HomeTabHostActivity;
import com.xm.adorcam.adapter.EmailAdapter;
import com.xm.adorcam.common.AccountURLCommon;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.CustomNetCall;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.service.MyMqttClient;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.NetWorkUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.SoftHideKeyBoardUtil;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.LoadingDialog;
import java.io.IOException;
import java.net.ConnectException;
import java.util.List;
import java.util.Locale;
import okhttp3.Call;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class LoginActivity extends BaseActivity {
    private int code;
    private TextView codeTv;
    private String country;
    private TextView countryTV;
    private ImageView deleteEmailIv;
    private ImageView deletePasswordIv;
    private ImageView displayIv;
    private EditText emailEt;
    private List<String> emailList;
    private ImageView emailListIv;
    private ListView listView;
    LoadingButton loadingButton;
    private EmailAdapter mEmailAdapter;
    private EditText passwordEt;
    private String region;
    private CommonTitleBar titleBar;
    private TextWatcher emailClick = new TextWatcher() { // from class: com.xm.adorcam.activity.user.LoginActivity.16
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (LoginActivity.this.emailEt.getText().toString().trim().length() > 0) {
                LoginActivity.this.deleteEmailIv.setVisibility(0);
            } else {
                LoginActivity.this.deleteEmailIv.setVisibility(8);
            }
            LoginActivity.this.passwordEt.setText(DBUtils.getInstance().getUserPsw(editable.toString() + LoginActivity.this.code));
        }
    };
    private TextWatcher passwordClick = new TextWatcher() { // from class: com.xm.adorcam.activity.user.LoginActivity.17
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (LoginActivity.this.passwordEt.getText().toString().trim().length() > 0) {
                LoginActivity.this.deletePasswordIv.setVisibility(0);
                LoginActivity.this.displayIv.setVisibility(0);
            } else {
                LoginActivity.this.deletePasswordIv.setVisibility(8);
                LoginActivity.this.displayIv.setVisibility(0);
            }
        }
    };

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_login_layout;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SoftHideKeyBoardUtil.assistActivity(this);
        this.titleBar = (CommonTitleBar) findViewById(R.id.common_title_bar);
        this.countryTV = (TextView) findViewById(R.id.sign_up_country);
        this.codeTv = (TextView) findViewById(R.id.sign_up_country_num);
        this.emailEt = (EditText) findViewById(R.id.login_name_et);
        this.passwordEt = (EditText) findViewById(R.id.login_password_et);
        this.deleteEmailIv = (ImageView) findViewById(R.id.login_delete_email_iv);
        this.displayIv = (ImageView) findViewById(R.id.login_password_show_iv);
        this.deletePasswordIv = (ImageView) findViewById(R.id.login_password_delete_iv);
        this.emailEt.addTextChangedListener(this.emailClick);
        this.passwordEt.addTextChangedListener(this.passwordClick);
        this.emailListIv = (ImageView) findViewById(R.id.login_email_list);
        this.listView = (ListView) findViewById(R.id.login_email_list_view);
        this.emailList = DBUtils.getInstance().getUserEmail();
        AppLog.log("emailList = " + this.emailList);
        Locale locale = Locale.getDefault();
        if (locale.getISO3Country().toUpperCase().equals("CHN")) {
            AppLog.log("pin ---- > 国内");
            this.country = locale.getDisplayCountry();
        } else {
            this.country = locale.getDisplayCountry(Locale.US);
        }
        this.region = locale.getCountry();
        this.code = getCountryZipCode(locale.getCountry());
        this.countryTV.setText(this.country);
        this.codeTv.setText(MqttTopic.SINGLE_LEVEL_WILDCARD + this.code);
        List<String> list = this.emailList;
        if (list == null || list.size() == 0) {
            this.emailListIv.setVisibility(8);
        } else {
            this.emailListIv.setVisibility(0);
            this.emailEt.setText(this.emailList.get(0));
        }
        EmailAdapter emailAdapter = new EmailAdapter(new EmailAdapter.OnClickItemListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.1
            @Override // com.xm.adorcam.adapter.EmailAdapter.OnClickItemListener
            public void onEmpty() {
                LoginActivity.this.listView.setVisibility(8);
                LoginActivity.this.emailListIv.setImageResource(R.drawable.down_arrow);
                LoginActivity.this.emailListIv.setVisibility(8);
            }

            @Override // com.xm.adorcam.adapter.EmailAdapter.OnClickItemListener
            public void onDeleteItem(String str) {
                if (LoginActivity.this.emailList.size() > 0) {
                    LoginActivity.this.emailList.remove(str);
                }
            }

            @Override // com.xm.adorcam.adapter.EmailAdapter.OnClickItemListener
            public void onClickItem(String str) {
                LoginActivity.this.emailEt.setText(str);
                LoginActivity.this.listView.setVisibility(8);
                LoginActivity.this.emailListIv.setImageResource(R.drawable.down_arrow);
                DBUtils.getInstance().saveUserEmail(str, false);
            }
        });
        this.mEmailAdapter = emailAdapter;
        this.listView.setAdapter((ListAdapter) emailAdapter);
        LoadingButton loadingButton = (LoadingButton) findViewById(R.id.login_user_bt);
        this.loadingButton = loadingButton;
        loadingButton.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginActivity loginActivity = LoginActivity.this;
                loginActivity.onLogin(loginActivity.loadingButton);
            }
        });
        this.emailListIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LoginActivity.this.listView.getVisibility() == 8) {
                    LoginActivity.this.mEmailAdapter.notifyDataSetChanged(DBUtils.getInstance().getUserEmail());
                    LoginActivity.this.listView.setVisibility(0);
                    LoginActivity.this.emailListIv.setImageResource(R.drawable.up_arrow);
                } else {
                    LoginActivity.this.listView.setVisibility(8);
                    LoginActivity.this.emailListIv.setImageResource(R.drawable.down_arrow);
                }
            }
        });
        this.deleteEmailIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginActivity.this.emailEt.setText("");
            }
        });
        this.emailEt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.5
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    Log.d("edit", "length = " + LoginActivity.this.passwordEt.getText().toString().trim().length());
                    if (LoginActivity.this.passwordEt.getText().toString().trim().length() > 0) {
                        LoginActivity.this.displayIv.setVisibility(0);
                    } else {
                        LoginActivity.this.displayIv.setVisibility(8);
                    }
                    LoginActivity.this.deletePasswordIv.setVisibility(8);
                    if (LoginActivity.this.emailEt.getText().toString().trim().length() > 0) {
                        LoginActivity.this.deleteEmailIv.setVisibility(0);
                    } else {
                        LoginActivity.this.deleteEmailIv.setVisibility(8);
                    }
                }
            }
        });
        this.passwordEt.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.6
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    Log.d("edit", "length = " + LoginActivity.this.passwordEt.getText().toString().trim().length());
                    LoginActivity.this.displayIv.setVisibility(0);
                    LoginActivity.this.deleteEmailIv.setVisibility(8);
                    if (LoginActivity.this.passwordEt.getText().toString().trim().length() > 0) {
                        LoginActivity.this.deletePasswordIv.setVisibility(0);
                    } else {
                        LoginActivity.this.deletePasswordIv.setVisibility(8);
                    }
                }
            }
        });
        this.displayIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LoginActivity.this.passwordEt.getTransformationMethod() == HideReturnsTransformationMethod.getInstance()) {
                    LoginActivity.this.displayIv.setImageResource(R.drawable.edit_not_display);
                    LoginActivity.this.passwordEt.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    LoginActivity.this.displayIv.setImageResource(R.drawable.edit_display);
                    LoginActivity.this.passwordEt.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
            }
        });
        this.deletePasswordIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LoginActivity.this.passwordEt.setText("");
            }
        });
        int intExtra = getIntent().getIntExtra("invalid", 0);
        if (getIntent().getBooleanExtra("exit", false)) {
            AppLog.log("退出 清除数据 ----->");
            DBUtils.getInstance().removeHeaderToken();
            DBUtils.getInstance().removeRequestServerUrl();
            DBUtils.getInstance().cleanData();
        }
        if (intExtra == 1) {
            AppLog.log("无效token 跳转 ----->");
            IosDialog.getDefaultDialog().setTitle(getString(R.string.security_hint_title)).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.activity.user.LoginActivity.11
                @Override // com.mylhyl.circledialog.callback.ConfigTitle
                public void onConfig(TitleParams titleParams) {
                    titleParams.textSize = 17;
                }
            }).setText(getString(R.string.invalid_token)).configText(new ConfigText() { // from class: com.xm.adorcam.activity.user.LoginActivity.10
                @Override // com.mylhyl.circledialog.callback.ConfigText
                public void onConfig(TextParams textParams) {
                    textParams.padding = new int[]{20, 20, 20, 20};
                    textParams.textSize = 14;
                    textParams.textColor = LoginActivity.this.getResources().getColor(R.color.color_title_text_black);
                }
            }).setPositive(getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                }
            }).show(getSupportFragmentManager());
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

    public void onSelectCountry(View view) {
        startActivityForResult(new Intent(this, (Class<?>) UserCountryActivity.class), 100);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 200) {
            String stringExtra = intent.getStringExtra("country");
            String stringExtra2 = intent.getStringExtra("countryName");
            if (stringExtra.isEmpty()) {
                return;
            }
            Locale locale = new Locale("", stringExtra);
            this.countryTV.setText(stringExtra2);
            this.code = getCountryZipCode(locale.getCountry());
            this.codeTv.setText(MqttTopic.SINGLE_LEVEL_WILDCARD + this.code);
            this.passwordEt.setText(DBUtils.getInstance().getUserPsw(this.emailEt.getText().toString().trim() + this.code));
            this.region = locale.getCountry();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        LoadingButton loadingButton = this.loadingButton;
        if (loadingButton != null) {
            loadingButton.cancel();
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.listView.setVisibility(8);
        return super.onTouchEvent(motionEvent);
    }

    public void onLogin(View view) {
        LoadingButton loadingButton = (LoadingButton) view;
        this.loadingButton = loadingButton;
        loadingButton.setEnableShrink(false).setLoadingEndDrawableSize(60).setLoadingStrokeWidth((int) (this.loadingButton.getTextSize() * 0.14f));
        final String strTrim = this.emailEt.getText().toString().trim();
        this.loadingButton.start();
        final String strTrim2 = this.passwordEt.getText().toString().trim();
        XMAccountController.getServerUrl(this.code, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.LoginActivity.12
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                AppLog.log("result = " + result.toString());
                if (result.isResult()) {
                    try {
                        String str2 = new JSONObject(new Gson().toJson(result.getPayload())).getString(SerializableCookie.HOST) + AccountURLCommon.V1_APP_URI;
                        AppLog.log("host = " + str2);
                        XMAccountController.setURL(str2);
                        LoginActivity.this.login(strTrim, strTrim2);
                    } catch (JSONException e) {
                        LoadingDialog.dismissDialog();
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                if (iOException instanceof ConnectException) {
                    LoginActivity loginActivity = LoginActivity.this;
                    SnackBarUtils.topErrorMessage(loginActivity, loginActivity.titleBar, LoginActivity.this.getString(R.string.network_loading_error_string));
                }
                LoadingDialog.dismissDialog();
                AppLog.log(iOException.toString());
                LoginActivity.this.dissLoading();
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (NetWorkUtils.getInstance().isNetworkAvailable()) {
                    return;
                }
                LoginActivity loginActivity = LoginActivity.this;
                SnackBarUtils.topErrorMessage(loginActivity, loginActivity.titleBar, LoginActivity.this.getString(R.string.network_loading_error_string));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void login(final String str, final String str2) {
        XMAccountController.LoginUser(str, str2, this.region, new CustomNetCall() { // from class: com.xm.adorcam.activity.user.LoginActivity.13
            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str3) {
                LoadingDialog.dismissDialog();
                if (result.isResult()) {
                    String json = new Gson().toJson(result.getPayload());
                    MMKVUtils.getUserInstant().encode(Constants.COUNTRY_CODE, LoginActivity.this.code);
                    MMKVUtils.getUserInstant().encode(Constants.Intent.REGION_JSON_KEY, LoginActivity.this.region);
                    DBUtils.getInstance().saveEmailAndPsw(str + LoginActivity.this.code, str2);
                    try {
                        OkHttpUtil.getInstance().setHeaderToken(new JSONObject(json).getString("access_token"));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    P2PStreamCall.refreshRegion();
                    OkHttpUtil.getInstance().setInvalid(false);
                    MyMqttClient.getInstance().init(LoginActivity.this);
                    DBUtils.getInstance().saveUserEmail(str, false);
                    LoginActivity.this.startActivity(new Intent(LoginActivity.this, (Class<?>) HomeTabHostActivity.class));
                    LoginActivity.this.finish();
                    return;
                }
                final int code = result.getCode();
                LoginActivity.this.dissLoading();
                IosDialog.defaultPositive().setText(ResultCode.getCodeMessage(code)).setPositive(LoginActivity.this.getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.LoginActivity.13.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (code == 201009) {
                            LoadingDialog.showDialog(LoginActivity.this);
                            LoginActivity.this.obtainVerificationCode(str, str2, 2);
                        }
                    }
                }).show(LoginActivity.this.getSupportFragmentManager());
                AppLog.log(result.toString());
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                if (iOException instanceof ConnectException) {
                    LoginActivity loginActivity = LoginActivity.this;
                    SnackBarUtils.topErrorMessage(loginActivity, loginActivity.titleBar, LoginActivity.this.getString(R.string.network_loading_error_string));
                }
                LoadingDialog.dismissDialog();
                AppLog.log(iOException.toString());
                LoginActivity.this.dissLoading();
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                super.error(httpErrorInfo);
                if (NetWorkUtils.getInstance().isNetworkAvailable()) {
                    return;
                }
                LoginActivity loginActivity = LoginActivity.this;
                SnackBarUtils.topErrorMessage(loginActivity, loginActivity.titleBar, LoginActivity.this.getString(R.string.network_loading_error_string));
            }
        });
    }

    public void onSignUp(View view) {
        startActivity(new Intent(this, (Class<?>) SignUpActivity.class));
    }

    public void dissLoading() {
        runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.LoginActivity.14
            @Override // java.lang.Runnable
            public void run() {
                if (LoginActivity.this.loadingButton != null) {
                    LoginActivity.this.loadingButton.cancel();
                }
            }
        });
    }

    public void onForgotPassword(View view) {
        Intent intent = new Intent(this, (Class<?>) ForgotPasswordActivity.class);
        intent.putExtra("email", this.emailEt.getText().toString().trim());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void obtainVerificationCode(final String str, final String str2, int i) {
        XMAccountController.forgotPasswordEmail(str, str2, this.region, i, new CustomNetCall() { // from class: com.xm.adorcam.activity.user.LoginActivity.15
            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str3) {
                LoadingDialog.dismissDialog();
                AppLog.log(str3);
                if (result.isResult()) {
                    Intent intent = new Intent(LoginActivity.this, (Class<?>) VerificationCodeActivity.class);
                    intent.putExtra(Constants.Intent.EMAIL_KEY, str);
                    intent.putExtra(Constants.Intent.REGION_JSON_KEY, LoginActivity.this.region);
                    intent.putExtra(Constants.Intent.LANGUAGE_JSON_KEY, str2);
                    intent.putExtra("code", LoginActivity.this.code);
                    LoginActivity.this.startActivity(intent);
                    DBUtils.getInstance().saveVerificationCodeFirstTime(Constants.Intent.FORGET_VER_CODE_TIME_KEY, System.currentTimeMillis());
                    return;
                }
                IosDialog.defaultPositive(result.getCode(), (AppCompatActivity) LoginActivity.this);
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                LoadingDialog.dismissDialog();
                if (iOException instanceof ConnectException) {
                    LoginActivity loginActivity = LoginActivity.this;
                    SnackBarUtils.topErrorMessage(loginActivity, loginActivity.titleBar, LoginActivity.this.getString(R.string.network_loading_error_string));
                }
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                super.error(httpErrorInfo);
                if (NetWorkUtils.getInstance().isNetworkAvailable()) {
                    return;
                }
                LoginActivity loginActivity = LoginActivity.this;
                SnackBarUtils.topErrorMessage(loginActivity, loginActivity.titleBar, LoginActivity.this.getString(R.string.network_loading_error_string));
            }
        });
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEventBusMsg(ABusBase aBusBase) {
        try {
            String type = aBusBase.getType();
            if (type.hashCode() == -1414145351 && type.equals("registerEmail")) {
                registerEmail(aBusBase.getTag().toString());
                EventBus.getDefault().removeStickyEvent(aBusBase);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void registerEmail(String str) {
        AppLog.log("registerEmail--->");
        this.emailEt.setText(str);
    }

    public int getCountryZipCode(String str) {
        String str2;
        try {
            for (String str3 : getResources().getStringArray(R.array.CountryCodes)) {
                String[] strArrSplit = str3.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit[1].trim().equals(str.trim())) {
                    str2 = strArrSplit[0];
                    return Integer.valueOf(str2).intValue();
                }
            }
            return Integer.valueOf(str2).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
        str2 = "0";
    }
}
