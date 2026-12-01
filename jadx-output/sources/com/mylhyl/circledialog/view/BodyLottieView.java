package com.mylhyl.circledialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.LottieParams;
import com.mylhyl.circledialog.view.listener.OnCreateLottieListener;

/* JADX INFO: loaded from: classes3.dex */
final class BodyLottieView extends LinearLayout {
    private DialogParams mDialogParams;
    private LottieAnimationView mLottieAnimationView;
    private LottieParams mLottieParams;
    private OnCreateLottieListener mOnCreateLottieListener;
    private TextView mTextView;

    public BodyLottieView(Context context, DialogParams dialogParams, LottieParams lottieParams, OnCreateLottieListener onCreateLottieListener) {
        super(context);
        this.mDialogParams = dialogParams;
        this.mLottieParams = lottieParams;
        this.mOnCreateLottieListener = onCreateLottieListener;
        init();
    }

    private void init() {
        setOrientation(1);
        BackgroundHelper.INSTANCE.handleBodyBackground(this, this.mLottieParams.backgroundColor != 0 ? this.mLottieParams.backgroundColor : this.mDialogParams.backgroundColor);
        createLottieView();
        createText();
        OnCreateLottieListener onCreateLottieListener = this.mOnCreateLottieListener;
        if (onCreateLottieListener != null) {
            onCreateLottieListener.onCreateLottieView(this.mLottieAnimationView, this.mTextView);
        }
    }

    private void createLottieView() {
        this.mLottieAnimationView = new LottieAnimationView(getContext());
        int iDp2px = Controller.dp2px(getContext(), this.mLottieParams.lottieWidth);
        int iDp2px2 = Controller.dp2px(getContext(), this.mLottieParams.lottieHeight);
        if (iDp2px <= 0) {
            iDp2px = -2;
        }
        if (iDp2px2 <= 0) {
            iDp2px2 = -2;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px, iDp2px2);
        int[] iArr = this.mLottieParams.margins;
        if (iArr != null) {
            layoutParams.setMargins(Controller.dp2px(getContext(), iArr[0]), Controller.dp2px(getContext(), iArr[1]), Controller.dp2px(getContext(), iArr[2]), Controller.dp2px(getContext(), iArr[3]));
        }
        layoutParams.gravity = 17;
        if (this.mLottieParams.animationResId != 0) {
            this.mLottieAnimationView.setAnimation(this.mLottieParams.animationResId);
        }
        if (!TextUtils.isEmpty(this.mLottieParams.animationFileName)) {
            this.mLottieAnimationView.setAnimation(this.mLottieParams.animationFileName);
        }
        if (!TextUtils.isEmpty(this.mLottieParams.imageAssetsFolder)) {
            this.mLottieAnimationView.setImageAssetsFolder(this.mLottieParams.imageAssetsFolder);
        }
        if (this.mLottieParams.autoPlay) {
            this.mLottieAnimationView.playAnimation();
        }
        if (this.mLottieParams.loop) {
            this.mLottieAnimationView.setRepeatCount(-1);
        }
        addView(this.mLottieAnimationView, layoutParams);
    }

    private void createText() {
        if (TextUtils.isEmpty(this.mLottieParams.text)) {
            return;
        }
        this.mTextView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int[] iArr = this.mLottieParams.textMargins;
        if (iArr != null) {
            layoutParams.setMargins(Controller.dp2px(getContext(), iArr[0]), Controller.dp2px(getContext(), iArr[1]), Controller.dp2px(getContext(), iArr[2]), Controller.dp2px(getContext(), iArr[3]));
        }
        this.mTextView.setText(this.mLottieParams.text);
        this.mTextView.setTextSize(this.mLottieParams.textSize);
        this.mTextView.setTextColor(this.mLottieParams.textColor);
        TextView textView = this.mTextView;
        textView.setTypeface(textView.getTypeface(), this.mLottieParams.styleText);
        int[] iArr2 = this.mLottieParams.textPadding;
        if (iArr2 != null) {
            this.mTextView.setPadding(Controller.dp2px(getContext(), iArr2[0]), Controller.dp2px(getContext(), iArr2[1]), Controller.dp2px(getContext(), iArr2[2]), Controller.dp2px(getContext(), iArr2[3]));
        }
        addView(this.mTextView, layoutParams);
    }
}
