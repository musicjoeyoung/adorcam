package com.mylhyl.circledialog.view;

import android.content.Context;
import android.view.View;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.view.listener.OnCreateButtonListener;

/* JADX INFO: loaded from: classes3.dex */
final class ConfirmButton extends AbsButton {
    public ConfirmButton(Context context, DialogParams dialogParams, ButtonParams buttonParams, ButtonParams buttonParams2, ButtonParams buttonParams3, OnCreateButtonListener onCreateButtonListener) {
        super(context, dialogParams, buttonParams, buttonParams2, buttonParams3, onCreateButtonListener);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void initView() {
        setOrientation(0);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void setNegativeButtonBackground(View view, int i) {
        BackgroundHelper.INSTANCE.handleNegativeButtonBackground(view, i);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void setNeutralButtonBackground(View view, int i) {
        BackgroundHelper.INSTANCE.handleNeutralButtonBackground(view, i);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void setPositiveButtonBackground(View view, int i) {
        BackgroundHelper.INSTANCE.handlePositiveButtonBackground(view, i);
    }
}
