package com.xm.adorcam.activity.camera;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;

/* JADX INFO: loaded from: classes2.dex */
public class DingDongTipsActivity extends BaseActivity {
    private CommonTitleBar mTitleBar;
    private TextView mTvNext;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_dingdong_tips;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    private void initView() {
        this.mTitleBar = (CommonTitleBar) findViewById(R.id.camera_motion_title_bar);
        this.mTvNext = (TextView) findViewById(R.id.tv_next);
        this.mTitleBar.getCenterTextView().setText("添加叮咚流程");
        this.mTitleBar.getLeftImageButton().setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongTipsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m1388xb74fe9bd(view);
            }
        });
        final String stringExtra = getIntent().getStringExtra("device_sn");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.mTvNext.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongTipsActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m1389x448a9b3e(stringExtra, view);
                }
            });
        } else {
            this.mTvNext.setText(R.string.dialog_yes);
            this.mTvNext.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.camera.DingDongTipsActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m1390xd1c54cbf(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$initView$0$com-xm-adorcam-activity-camera-DingDongTipsActivity, reason: not valid java name */
    /* synthetic */ void m1388xb74fe9bd(View view) {
        onBackPressed();
    }

    /* JADX INFO: renamed from: lambda$initView$1$com-xm-adorcam-activity-camera-DingDongTipsActivity, reason: not valid java name */
    /* synthetic */ void m1389x448a9b3e(String str, View view) {
        Intent intent = new Intent(this, (Class<?>) DingDongBindingActivity.class);
        intent.putExtra("device_sn", str);
        startActivityForResult(intent, 0);
    }

    /* JADX INFO: renamed from: lambda$initView$2$com-xm-adorcam-activity-camera-DingDongTipsActivity, reason: not valid java name */
    /* synthetic */ void m1390xd1c54cbf(View view) {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("code", 1);
        setResult(i2, intent);
        if (i2 == -1) {
            finish();
        }
    }
}
