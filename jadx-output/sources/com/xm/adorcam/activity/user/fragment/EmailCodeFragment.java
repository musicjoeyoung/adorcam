package com.xm.adorcam.activity.user.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.lzy.okgo.OkGo;
import com.xiaomi.mipush.sdk.Constants;
import com.xm.adorcam.R;
import com.xm.adorcam.common.DialogClickType;
import com.xm.adorcam.entity.CustomNetCall;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.LoadingDialog;
import com.xm.sdk.log.XMLog;
import java.io.IOException;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import okhttp3.Call;

/* JADX INFO: loaded from: classes2.dex */
public class EmailCodeFragment extends Fragment {
    private final long MAX_TIME = OkGo.DEFAULT_MILLISECONDS;
    private EditText codeET;
    private TextView emailTv;
    private ImageView mPswVisibleIv;
    private Timer mTimer;
    private MyTimerTask mTimerTask;
    private TextView mVerCodeTv;
    private EditText passwordET;
    private String region;
    private View rootView;
    private Button savePassword;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.f_tab_email_layout, viewGroup, false);
            this.rootView = viewInflate;
            initView(viewInflate);
        }
        return this.rootView;
    }

    private void initView(View view) {
        this.mVerCodeTv = (TextView) view.findViewById(R.id.sign_up_ver_code_tv);
        this.passwordET = (EditText) view.findViewById(R.id.sign_up_password_et);
        this.savePassword = (Button) view.findViewById(R.id.email_change_passwor_bt);
        this.emailTv = (TextView) view.findViewById(R.id.email_send_tv);
        this.codeET = (EditText) view.findViewById(R.id.sign_up_ver_code_et);
        ImageView imageView = (ImageView) view.findViewById(R.id.guide_wifi_password_eye);
        this.mPswVisibleIv = imageView;
        if (!imageView.isSelected()) {
            this.mPswVisibleIv.setImageResource(R.drawable.edit_not_display);
            this.passwordET.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            this.mPswVisibleIv.setImageResource(R.drawable.edit_display);
            this.passwordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        this.mPswVisibleIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmailCodeFragment.this.mPswVisibleIv.setSelected(!EmailCodeFragment.this.mPswVisibleIv.isSelected());
                if (EmailCodeFragment.this.mPswVisibleIv.isSelected()) {
                    EmailCodeFragment.this.mPswVisibleIv.setImageResource(R.drawable.edit_display);
                    EmailCodeFragment.this.passwordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    EmailCodeFragment.this.mPswVisibleIv.setImageResource(R.drawable.edit_not_display);
                    EmailCodeFragment.this.passwordET.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });
        this.emailTv.setText(getString(R.string.security_email_send_code) + Constants.COLON_SEPARATOR + DBUtils.getInstance().getUserId());
        this.mVerCodeTv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmailCodeFragment.this.obtainVerificationCode();
            }
        });
        this.savePassword.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmailCodeFragment.this.changePassword();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        startTimer();
    }

    public int getCountryZipCode(String str) {
        String str2;
        for (String str3 : getResources().getStringArray(R.array.CountryCodes)) {
            String[] strArrSplit = str3.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit[1].trim().equals(str.trim())) {
                str2 = strArrSplit[0];
                return Integer.valueOf(str2).intValue();
            }
        }
        str2 = "";
        return Integer.valueOf(str2).intValue();
    }

    private String getLanguage(int i) {
        if (i == 86) {
            return "CN";
        }
        return "en";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void obtainVerificationCode() {
        XMAccountController.forgotPasswordEmail(DBUtils.getInstance().getUserId(), getLanguage(getCountryZipCode(Locale.getDefault().getCountry())), DBUtils.getInstance().getUserInfo().getRegion(), 2, new CustomNetCall() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.4
            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                XMLog.log(str);
                if (result.isResult()) {
                    DBUtils.getInstance().saveVerificationCodeFirstTime(com.xm.adorcam.common.Constants.Intent.SIGNUP_VER_CODE_TIME_KEY, System.currentTimeMillis());
                    EmailCodeFragment.this.startTimer();
                }
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                super.error(httpErrorInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeTv(boolean z, long j) {
        this.mVerCodeTv.setEnabled(z);
        if (z) {
            this.mVerCodeTv.setText(getString(R.string.security_email_get_code));
            return;
        }
        this.mVerCodeTv.setText(getString(R.string.forgot_verification_code_hint_info_two_string).replace("@", j + ""));
    }

    private class MyTimerTask extends TimerTask {
        private MyTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            final long jCurrentTimeMillis = System.currentTimeMillis() - DBUtils.getInstance().getVerificationCodeFirstTime(com.xm.adorcam.common.Constants.Intent.SIGNUP_VER_CODE_TIME_KEY);
            if (EmailCodeFragment.this.getActivity() == null) {
                return;
            }
            EmailCodeFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.MyTimerTask.1
                @Override // java.lang.Runnable
                public void run() {
                    if (jCurrentTimeMillis < OkGo.DEFAULT_MILLISECONDS) {
                        EmailCodeFragment.this.setTimeTv(false, (OkGo.DEFAULT_MILLISECONDS - jCurrentTimeMillis) / 1000);
                    } else {
                        EmailCodeFragment.this.setTimeTv(true, 0L);
                        EmailCodeFragment.this.stopTimer();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startTimer() {
        this.mTimer = new Timer();
        MyTimerTask myTimerTask = new MyTimerTask();
        this.mTimerTask = myTimerTask;
        this.mTimer.schedule(myTimerTask, 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void stopTimer() {
        MyTimerTask myTimerTask = this.mTimerTask;
        if (myTimerTask != null) {
            myTimerTask.cancel();
            this.mTimerTask = null;
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer.purge();
            this.mTimer = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        stopTimer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        stopTimer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changePassword() {
        if (TextUtils.isEmpty(this.codeET.getText().toString())) {
            Toast.makeText(getActivity(), getString(R.string.forgot_verification_code_error_string), 0).show();
            return;
        }
        if (this.passwordET.getText().toString().trim().length() < 8 || this.passwordET.getText().toString().trim().length() > 20) {
            Toast.makeText(getActivity(), getString(R.string.account_change_error_password), 0).show();
            return;
        }
        String region = DBUtils.getInstance().getUserInfo().getRegion();
        final String userId = DBUtils.getInstance().getUserId();
        final String strTrim = this.passwordET.getText().toString().trim();
        LoadingDialog.showDialog(getActivity());
        XMAccountController.resetPasswordEmail(userId, strTrim, region, region, this.codeET.getText().toString().trim(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.5
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                XMLog.log(str);
                if (result.isResult()) {
                    int i = MMKVUtils.getUserInstant().getInt(com.xm.adorcam.common.Constants.COUNTRY_CODE, 1);
                    DBUtils.getInstance().saveEmailAndPsw(userId + i, strTrim);
                    MMKVUtils.getAnnounceInstant().encode(com.xm.adorcam.common.Constants.ANNOUNCE_KEY, System.currentTimeMillis());
                    MMKVUtils.getAnnounceInstant().encode(com.xm.adorcam.common.Constants.UPDATE_PASSWORD, 0);
                    IosDialog.defaultPositive(EmailCodeFragment.this.getString(R.string.account_change_password_successfully), EmailCodeFragment.this.getActivity(), new IosDialog.DialogClickListener() { // from class: com.xm.adorcam.activity.user.fragment.EmailCodeFragment.5.1
                        @Override // com.xm.adorcam.utils.IosDialog.DialogClickListener
                        public void listener(DialogClickType dialogClickType) {
                            if (dialogClickType == DialogClickType.CLICK_TYPE_OK) {
                                EmailCodeFragment.this.getActivity().finish();
                            }
                        }
                    });
                } else {
                    IosDialog.defaultPositive(result.getCode(), EmailCodeFragment.this.getActivity());
                }
                LoadingDialog.dismissDialog();
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                LoadingDialog.dismissDialog();
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                LoadingDialog.dismissDialog();
            }
        });
    }
}
