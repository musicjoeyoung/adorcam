package com.xm.adorcam.activity.user.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.codingending.popuplayout.PopupLayout;
import com.xm.adorcam.R;
import com.xm.adorcam.adapter.TextAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.common.DialogClickType;
import com.xm.adorcam.common.P2PStreamCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.CmdList;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ResultCode;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.LoadingDialog;
import com.xm.sdk.log.XMLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes2.dex */
public class VoiceCodeFragment extends Fragment {
    private CmdList<Integer> cmdList = new CmdList<>();
    private EditText codeET;
    DeviceInfo deviceInfo;
    List<DeviceInfo> deviceInfoList;
    boolean isPopupSubimt;
    private ListView listView;
    private ImageView mPswVisibleIv;
    private EditText passwordET;
    PopupLayout popupLayout;
    private View rootView;
    private Button saveButton;
    TextAdapter textAdapter;
    private String voiceCode;
    private TextView voiceDevTV;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.f_tab_voice_layout, viewGroup, false);
        this.rootView = viewInflate;
        initView(viewInflate);
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        try {
            if (EventBus.getDefault().isRegistered(this)) {
                return;
            }
            EventBus.getDefault().register(this);
        } catch (Exception e) {
            XMLog.log(e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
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
                case 48696:
                    if (!type.equals("129")) {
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
                setVoiceCode(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p2pErrorConnect(String str) {
        AppLog.log("p2pErrorConnect--->" + str);
        closeP2P();
        try {
            SnackBarUtils.topWarnMessage(this.saveButton, ResultCode.getP2PCodeMessage(Integer.valueOf(str).intValue()));
        } catch (Exception e) {
            AppLog.log(e);
        }
    }

    public void p2pErrorMessage(String str) {
        AppLog.log("p2pErrorMessage ------> " + str);
        closeP2P();
        JSONObject object = JSONObject.parseObject(str);
        if (object.containsKey(Constants.JsonKey.JSON_ERRNO_KEY)) {
            int intValue = object.getIntValue(Constants.JsonKey.JSON_ERRNO_KEY);
            if (intValue == 9999) {
                AppLog.log("不支持功能");
                SnackBarUtils.topWarnMessage(this.saveButton, ResultCode.getP2PCodeMessage(intValue));
            } else {
                SnackBarUtils.topErrorMessage(getContext(), this.saveButton, ResultCode.getP2PCodeMessage(intValue));
            }
        }
    }

    public void sendCmd() {
        XMLog.log("发送命令");
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(2000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                P2PStreamCall.getInstanceP2P().setVoiceCode(VoiceCodeFragment.this.voiceCode);
            }
        });
    }

    public void setVoiceCode(String str) {
        LoadingDialog.dismissDialog();
        this.popupLayout.dismiss();
        closeP2P();
        XMLog.log(str);
    }

    private void closeP2P() {
        LoadingDialog.dismissDialog();
        P2PStreamCall.getInstance().stopConnect();
        this.cmdList.clear();
    }

    private void initView(View view) {
        this.voiceDevTV = (TextView) view.findViewById(R.id.voice_code_tv);
        this.saveButton = (Button) view.findViewById(R.id.voice_change_password_bt);
        this.passwordET = (EditText) view.findViewById(R.id.sign_up_password_et);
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
        this.mPswVisibleIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VoiceCodeFragment.this.mPswVisibleIv.setSelected(!VoiceCodeFragment.this.mPswVisibleIv.isSelected());
                if (VoiceCodeFragment.this.mPswVisibleIv.isSelected()) {
                    VoiceCodeFragment.this.mPswVisibleIv.setImageResource(R.drawable.edit_display);
                    VoiceCodeFragment.this.passwordET.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                } else {
                    VoiceCodeFragment.this.mPswVisibleIv.setImageResource(R.drawable.edit_not_display);
                    VoiceCodeFragment.this.passwordET.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });
        View viewInflate = View.inflate(getActivity(), R.layout.footer_feedback_fast, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tab_events_cancel);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tab_events_confirm);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.title_message);
        textView.setText(getString(R.string.dialog_cancel));
        textView2.setVisibility(8);
        textView3.setText(getString(R.string.security_voice_code_play));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VoiceCodeFragment.this.isPopupSubimt = true;
                VoiceCodeFragment.this.popupLayout.dismiss();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VoiceCodeFragment.this.isPopupSubimt = true;
                VoiceCodeFragment.this.popupLayout.dismiss();
            }
        });
        this.listView = (ListView) viewInflate.findViewById(R.id.feedback_fast_footer_list_view);
        ArrayList arrayList = new ArrayList();
        List<DeviceInfo> cameraList = DBUtils.getInstance().getCameraList();
        this.deviceInfoList = cameraList;
        if (cameraList != null) {
            for (int i = 0; i < this.deviceInfoList.size(); i++) {
                arrayList.add(this.deviceInfoList.get(i).getName());
            }
        }
        TextAdapter textAdapter = new TextAdapter(getActivity(), arrayList);
        this.textAdapter = textAdapter;
        this.listView.setAdapter((ListAdapter) textAdapter);
        this.listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.5
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i2, long j) {
                LoadingDialog.showDialog(VoiceCodeFragment.this.getActivity());
                VoiceCodeFragment voiceCodeFragment = VoiceCodeFragment.this;
                voiceCodeFragment.deviceInfo = voiceCodeFragment.deviceInfoList.get(i2);
                long j2 = MMKVUtils.getAnnounceInstant().getLong(Constants.VOICE_CODE + VoiceCodeFragment.this.deviceInfo.getDeviceSn(), 0L);
                VoiceCodeFragment.this.voiceCode = MMKVUtils.getAnnounceInstant().getString(VoiceCodeFragment.this.deviceInfo.getDeviceSn() + "GET", null);
                if (VoiceCodeFragment.this.voiceCode != null && System.currentTimeMillis() - j2 < 600000) {
                    AppLog.log("-------->connectDevice ");
                    VoiceCodeFragment.this.connectDevice();
                } else {
                    XMAccountController.getVoiceCode(VoiceCodeFragment.this.deviceInfo.getDeviceSn(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.5.1
                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void success(Result result, Call call, String str) {
                            if (result.isResult()) {
                                JSONObject jSONObject = JSONObject.parseObject(str).getJSONObject(Constants.JsonKey.JSON_PAYLOAD_KEY);
                                XMLog.log(jSONObject.toJSONString());
                                VoiceCodeFragment.this.voiceCode = jSONObject.getString(Constants.VOICE_CODE);
                                MMKVUtils.getAnnounceInstant().encode(VoiceCodeFragment.this.deviceInfo.getDeviceSn() + "GET", VoiceCodeFragment.this.voiceCode);
                                MMKVUtils.getAnnounceInstant().encode(Constants.VOICE_CODE + VoiceCodeFragment.this.deviceInfo.getDeviceSn(), System.currentTimeMillis());
                                VoiceCodeFragment.this.connectDevice();
                            }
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
        });
        this.popupLayout = PopupLayout.init(getActivity(), viewInflate);
        this.voiceDevTV.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                XMLog.log("--------->voiceDevTV");
                VoiceCodeFragment.this.onSeleteDevice();
            }
        });
        this.saveButton.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                VoiceCodeFragment.this.changePassword();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectDevice() {
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.8
            @Override // java.lang.Runnable
            public void run() {
                P2PStreamCall.getInstance().connectDevice(VoiceCodeFragment.this.deviceInfo);
            }
        });
    }

    public void onSeleteDevice() {
        this.popupLayout.setDismissListener(new PopupLayout.DismissListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.9
            @Override // com.codingending.popuplayout.PopupLayout.DismissListener
            public void onDismiss() {
            }
        });
        this.popupLayout.setUseRadius(true);
        this.popupLayout.show();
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
        if (this.deviceInfo == null) {
            Toast.makeText(getActivity(), getString(R.string.security_voice_code_play), 0).show();
            return;
        }
        final String strTrim = this.passwordET.getText().toString().trim();
        LoadingDialog.showDialog(getActivity());
        final String userId = DBUtils.getInstance().getUserId();
        XMAccountController.postVoiceChangePassword(this.deviceInfo.getDeviceSn(), this.codeET.getText().toString().trim(), strTrim, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.10
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                XMLog.log(str);
                if (result.isResult()) {
                    int i = MMKVUtils.getUserInstant().getInt(Constants.COUNTRY_CODE, 1);
                    DBUtils.getInstance().saveEmailAndPsw(userId + i, strTrim);
                    MMKVUtils.getAnnounceInstant().encode(Constants.ANNOUNCE_KEY, System.currentTimeMillis());
                    MMKVUtils.getAnnounceInstant().encode(Constants.UPDATE_PASSWORD, 0);
                    IosDialog.defaultPositive(VoiceCodeFragment.this.getString(R.string.account_change_password_successfully), VoiceCodeFragment.this.getActivity(), new IosDialog.DialogClickListener() { // from class: com.xm.adorcam.activity.user.fragment.VoiceCodeFragment.10.1
                        @Override // com.xm.adorcam.utils.IosDialog.DialogClickListener
                        public void listener(DialogClickType dialogClickType) {
                            if (dialogClickType == DialogClickType.CLICK_TYPE_OK) {
                                VoiceCodeFragment.this.getActivity().finish();
                            }
                        }
                    });
                } else {
                    IosDialog.defaultPositive(result.getCode(), VoiceCodeFragment.this.getActivity());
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
