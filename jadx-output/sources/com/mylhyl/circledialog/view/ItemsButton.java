package com.mylhyl.circledialog.view;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.view.listener.OnCreateButtonListener;

/* JADX INFO: loaded from: classes3.dex */
final class ItemsButton extends AbsButton {
    public ItemsButton(Context context, DialogParams dialogParams, ButtonParams buttonParams, ButtonParams buttonParams2, ButtonParams buttonParams3, OnCreateButtonListener onCreateButtonListener) {
        super(context, dialogParams, buttonParams, buttonParams2, buttonParams3, onCreateButtonListener);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void initView() {
        ButtonParams buttonParams;
        int i = 0;
        setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (this.mNegativeParams != null) {
            buttonParams = this.mNegativeParams;
        } else {
            if (this.mNeutralParams == null) {
                if (this.mPositiveParams != null) {
                    buttonParams = this.mPositiveParams;
                }
                if (i > 0) {
                    layoutParams.topMargin = Controller.dp2px(getContext(), i);
                }
                setLayoutParams(layoutParams);
            }
            buttonParams = this.mNeutralParams;
        }
        i = buttonParams.topMargin;
        if (i > 0) {
            layoutParams.topMargin = Controller.dp2px(getContext(), i);
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void setNegativeButtonBackground(View view, int i) {
        BackgroundHelper.INSTANCE.handleItemsNegativeButtonBackground(view, i);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void setNeutralButtonBackground(View view, int i) {
        BackgroundHelper.INSTANCE.handleItemsNeutralButtonBackground(view, i);
    }

    @Override // com.mylhyl.circledialog.view.AbsButton
    protected void setPositiveButtonBackground(View view, int i) {
        BackgroundHelper.INSTANCE.handleItemsPositiveButtonBackground(view, i);
    }
}
