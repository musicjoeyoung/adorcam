package com.mylhyl.circledialog.view;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.view.listener.OnCreateTextListener;

/* JADX INFO: loaded from: classes3.dex */
final class BodyTextView extends AppCompatTextView {
    private DialogParams mDialogParams;
    private OnCreateTextListener mOnCreateTextListener;
    private TextParams mTextParams;

    public BodyTextView(Context context, DialogParams dialogParams, TextParams textParams, OnCreateTextListener onCreateTextListener) {
        super(context);
        this.mDialogParams = dialogParams;
        this.mTextParams = textParams;
        this.mOnCreateTextListener = onCreateTextListener;
        init();
    }

    public void refreshText() {
        TextParams textParams = this.mTextParams;
        if (textParams != null) {
            setText(textParams.text);
        }
    }

    private void init() {
        if (this.mTextParams == null) {
            TextParams textParams = new TextParams();
            this.mTextParams = textParams;
            textParams.height = 0;
            this.mTextParams.padding = null;
        }
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        setGravity(this.mTextParams.gravity);
        BackgroundHelper.INSTANCE.handleBodyBackground(this, this.mTextParams.backgroundColor != 0 ? this.mTextParams.backgroundColor : this.mDialogParams.backgroundColor);
        setMovementMethod(ScrollingMovementMethod.getInstance());
        setMinHeight(this.mTextParams.height);
        setTextColor(this.mTextParams.textColor);
        setTextSize(this.mTextParams.textSize);
        setText(this.mTextParams.text);
        setTypeface(getTypeface(), this.mTextParams.styleText);
        int[] iArr = this.mTextParams.padding;
        if (iArr != null) {
            setPadding(Controller.dp2px(getContext(), iArr[0]), Controller.dp2px(getContext(), iArr[1]), Controller.dp2px(getContext(), iArr[2]), Controller.dp2px(getContext(), iArr[3]));
        }
        OnCreateTextListener onCreateTextListener = this.mOnCreateTextListener;
        if (onCreateTextListener != null) {
            onCreateTextListener.onCreateText(this);
        }
    }
}
