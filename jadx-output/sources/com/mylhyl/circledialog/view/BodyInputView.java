package com.mylhyl.circledialog.view;

import android.R;
import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.internal.EmojiFilter;
import com.mylhyl.circledialog.internal.MaxLengthEnWatcher;
import com.mylhyl.circledialog.internal.MaxLengthWatcher;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.InputParams;
import com.mylhyl.circledialog.params.SubTitleParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.mylhyl.circledialog.res.drawable.InputDrawable;
import com.mylhyl.circledialog.res.values.CircleDimen;
import com.mylhyl.circledialog.view.listener.InputView;
import com.mylhyl.circledialog.view.listener.OnCreateInputListener;
import com.mylhyl.circledialog.view.listener.OnInputCounterChangeListener;

/* JADX INFO: loaded from: classes3.dex */
final class BodyInputView extends RelativeLayout implements InputView {
    private DialogParams mDialogParams;
    private EditText mEditText;
    private InputParams mInputParams;
    private OnCreateInputListener mOnCreateInputListener;
    private OnInputCounterChangeListener mOnInputCounterChangeListener;
    private SubTitleParams mSubTitleParams;
    private TitleParams mTitleParams;
    private TextView mTvCounter;

    @Override // com.mylhyl.circledialog.view.listener.InputView
    public View getView() {
        return this;
    }

    public BodyInputView(Context context, DialogParams dialogParams, TitleParams titleParams, SubTitleParams subTitleParams, InputParams inputParams, OnInputCounterChangeListener onInputCounterChangeListener, OnCreateInputListener onCreateInputListener) {
        super(context);
        this.mDialogParams = dialogParams;
        this.mTitleParams = titleParams;
        this.mSubTitleParams = subTitleParams;
        this.mInputParams = inputParams;
        this.mOnInputCounterChangeListener = onInputCounterChangeListener;
        this.mOnCreateInputListener = onCreateInputListener;
        init();
    }

    @Override // com.mylhyl.circledialog.view.listener.InputView
    public EditText getInput() {
        return this.mEditText;
    }

    private void init() {
        int i;
        TitleParams titleParams = this.mTitleParams;
        if (titleParams == null) {
            SubTitleParams subTitleParams = this.mSubTitleParams;
            i = subTitleParams == null ? CircleDimen.TITLE_PADDING[1] : subTitleParams.padding[1];
        } else {
            i = titleParams.padding[1];
        }
        setPadding(0, Controller.dp2px(getContext(), i), 0, 0);
        BackgroundHelper.INSTANCE.handleBodyBackground(this, this.mInputParams.backgroundColor != 0 ? this.mInputParams.backgroundColor : this.mDialogParams.backgroundColor);
        createInput();
        createCounter();
        if (this.mInputParams.isEmojiInput) {
            this.mEditText.setFilters(new InputFilter[]{new EmojiFilter()});
        }
        OnCreateInputListener onCreateInputListener = this.mOnCreateInputListener;
        if (onCreateInputListener != null) {
            onCreateInputListener.onCreateText(this, this.mEditText, this.mTvCounter);
        }
    }

    private void createInput() {
        EditText editText = new EditText(getContext());
        this.mEditText = editText;
        editText.setId(R.id.input);
        if (this.mInputParams.inputType != 0) {
            this.mEditText.setInputType(this.mInputParams.inputType);
        }
        this.mEditText.setHint(this.mInputParams.hintText);
        this.mEditText.setHintTextColor(this.mInputParams.hintTextColor);
        this.mEditText.setTextSize(this.mInputParams.textSize);
        this.mEditText.setTextColor(this.mInputParams.textColor);
        this.mEditText.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mylhyl.circledialog.view.BodyInputView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                BodyInputView.this.mEditText.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (BodyInputView.this.mInputParams.inputHeight > BodyInputView.this.mEditText.getMeasuredHeight()) {
                    BodyInputView.this.mEditText.setHeight(Controller.dp2px(BodyInputView.this.getContext(), BodyInputView.this.mInputParams.inputHeight));
                }
            }
        });
        this.mEditText.setGravity(this.mInputParams.gravity);
        if (!TextUtils.isEmpty(this.mInputParams.text)) {
            this.mEditText.setText(this.mInputParams.text);
            this.mEditText.setSelection(this.mInputParams.text.length());
        }
        int i = this.mInputParams.inputBackgroundResourceId;
        if (i == 0) {
            BackgroundHelper.INSTANCE.handleBackground(this.mEditText, new InputDrawable(Controller.dp2px(getContext(), this.mInputParams.strokeWidth), this.mInputParams.strokeColor, this.mInputParams.inputBackgroundColor));
        } else {
            this.mEditText.setBackgroundResource(i);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int[] iArr = this.mInputParams.margins;
        if (iArr != null) {
            layoutParams.setMargins(Controller.dp2px(getContext(), iArr[0]), Controller.dp2px(getContext(), iArr[1]), Controller.dp2px(getContext(), iArr[2]), Controller.dp2px(getContext(), iArr[3]));
        }
        int[] iArr2 = this.mInputParams.padding;
        if (iArr2 != null) {
            this.mEditText.setPadding(Controller.dp2px(getContext(), iArr2[0]), Controller.dp2px(getContext(), iArr2[1]), Controller.dp2px(getContext(), iArr2[2]), Controller.dp2px(getContext(), iArr2[3]));
        }
        EditText editText2 = this.mEditText;
        editText2.setTypeface(editText2.getTypeface(), this.mInputParams.styleText);
        addView(this.mEditText, layoutParams);
    }

    private void createCounter() {
        if (this.mInputParams.maxLen > 0) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(7, R.id.input);
            layoutParams.addRule(8, R.id.input);
            if (this.mInputParams.counterMargins != null) {
                layoutParams.setMargins(0, 0, Controller.dp2px(getContext(), this.mInputParams.counterMargins[0]), Controller.dp2px(getContext(), this.mInputParams.counterMargins[1]));
            }
            TextView textView = new TextView(getContext());
            this.mTvCounter = textView;
            textView.setTextSize(CircleDimen.INPUT_COUNTER__TEXT_SIZE);
            this.mTvCounter.setTextColor(this.mInputParams.counterColor);
            if (this.mInputParams.isCounterAllEn) {
                this.mEditText.addTextChangedListener(new MaxLengthEnWatcher(this.mInputParams.maxLen, this.mEditText, this.mTvCounter, this.mOnInputCounterChangeListener));
            } else {
                this.mEditText.addTextChangedListener(new MaxLengthWatcher(this.mInputParams.maxLen, this.mEditText, this.mTvCounter, this.mOnInputCounterChangeListener));
            }
            addView(this.mTvCounter, layoutParams);
        }
    }
}
