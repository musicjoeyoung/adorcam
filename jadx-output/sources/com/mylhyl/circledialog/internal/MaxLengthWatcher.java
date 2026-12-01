package com.mylhyl.circledialog.internal;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.mylhyl.circledialog.view.listener.OnInputCounterChangeListener;

/* JADX INFO: loaded from: classes3.dex */
public class MaxLengthWatcher implements TextWatcher {
    private EditText mEditText;
    private int mMaxLen;
    private OnInputCounterChangeListener mOnInputCounterChangeListener;
    private TextView mTvCounter;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public MaxLengthWatcher(int i, EditText editText, TextView textView, OnInputCounterChangeListener onInputCounterChangeListener) {
        this.mMaxLen = i;
        this.mEditText = editText;
        this.mTvCounter = textView;
        this.mOnInputCounterChangeListener = onInputCounterChangeListener;
        if (editText != null) {
            int iChineseLength = i - chineseLength(editText.getText().toString());
            OnInputCounterChangeListener onInputCounterChangeListener2 = this.mOnInputCounterChangeListener;
            if (onInputCounterChangeListener2 != null) {
                String strOnCounterChange = onInputCounterChangeListener2.onCounterChange(i, iChineseLength);
                this.mTvCounter.setText(strOnCounterChange == null ? "" : strOnCounterChange);
            } else {
                this.mTvCounter.setText(String.valueOf(iChineseLength));
            }
        }
    }

    private int chineseLength(String str) {
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 1;
            i2 = isChinese(str.substring(i, i3)) ? i2 + 2 : i2 + 1;
            i = i3;
        }
        return i2;
    }

    private boolean isChinese(String str) {
        Boolean bool = true;
        if (!TextUtils.isEmpty(str)) {
            int i = 0;
            while (i < str.length()) {
                int i2 = i + 1;
                if (!str.substring(i, i2).matches("[Α-￥]")) {
                    bool = false;
                }
                i = i2;
            }
        }
        return bool.booleanValue();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int selectionStart = this.mEditText.getSelectionStart();
        int selectionEnd = this.mEditText.getSelectionEnd();
        this.mEditText.removeTextChangedListener(this);
        if (!TextUtils.isEmpty(editable)) {
            while (chineseLength(editable.toString()) > this.mMaxLen) {
                editable.delete(selectionStart - 1, selectionEnd);
                selectionStart--;
                selectionEnd--;
            }
        }
        int iChineseLength = this.mMaxLen - chineseLength(editable.toString());
        OnInputCounterChangeListener onInputCounterChangeListener = this.mOnInputCounterChangeListener;
        if (onInputCounterChangeListener != null) {
            String strOnCounterChange = onInputCounterChangeListener.onCounterChange(this.mMaxLen, iChineseLength);
            TextView textView = this.mTvCounter;
            if (strOnCounterChange == null) {
                strOnCounterChange = "";
            }
            textView.setText(strOnCounterChange);
        } else {
            this.mTvCounter.setText(String.valueOf(iChineseLength));
        }
        this.mEditText.setSelection(selectionStart);
        this.mEditText.addTextChangedListener(this);
    }
}
