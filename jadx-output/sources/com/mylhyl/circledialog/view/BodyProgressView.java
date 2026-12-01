package com.mylhyl.circledialog.view;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.ProgressParams;
import com.mylhyl.circledialog.res.values.CircleDimen;
import com.mylhyl.circledialog.view.listener.OnCreateProgressListener;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes3.dex */
final class BodyProgressView extends LinearLayout {
    private DialogParams mDialogParams;
    private OnCreateProgressListener mOnCreateProgressListener;
    private ProgressBar mProgressBar;
    private ProgressParams mProgressParams;
    private TextView mTextView;
    private Handler mViewUpdateHandler;

    public BodyProgressView(Context context, DialogParams dialogParams, ProgressParams progressParams, OnCreateProgressListener onCreateProgressListener) {
        super(context);
        this.mDialogParams = dialogParams;
        this.mProgressParams = progressParams;
        this.mOnCreateProgressListener = onCreateProgressListener;
        init();
    }

    protected static Field getDeclaredField(Object obj, String str) {
        return getDeclaredField((Class) obj.getClass(), str);
    }

    protected static void makeAccessible(Field field) {
        if (Modifier.isPublic(field.getModifiers()) && Modifier.isPublic(field.getDeclaringClass().getModifiers())) {
            return;
        }
        field.setAccessible(true);
    }

    protected static Field getDeclaredField(Class cls, String str) {
        while (cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    private static void setFieldValue(Object obj, String str, Object obj2) {
        Field declaredField = getDeclaredField(obj, str);
        if (declaredField == null) {
            throw new IllegalArgumentException("Could not find field [" + str + "] on target [" + obj + "]");
        }
        makeAccessible(declaredField);
        try {
            declaredField.set(obj, obj2);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    public synchronized void refreshProgress() {
        this.mProgressBar.setMax(this.mProgressParams.max);
        this.mProgressBar.setProgress(this.mProgressParams.progress);
        this.mProgressBar.setSecondaryProgress(this.mProgressParams.progress + 10);
        onProgressChanged();
    }

    private void init() {
        setOrientation(1);
        BackgroundHelper.INSTANCE.handleBodyBackground(this, this.mProgressParams.backgroundColor != 0 ? this.mProgressParams.backgroundColor : this.mDialogParams.backgroundColor);
        createProgressBar();
        createText();
        OnCreateProgressListener onCreateProgressListener = this.mOnCreateProgressListener;
        if (onCreateProgressListener != null) {
            onCreateProgressListener.onCreateProgressView(this.mProgressBar, this.mTextView);
        }
    }

    private void createText() {
        TextView textView = new TextView(getContext());
        this.mTextView = textView;
        textView.setGravity(17);
        this.mTextView.setTextSize(this.mProgressParams.textSize);
        this.mTextView.setTextColor(this.mProgressParams.textColor);
        TextView textView2 = this.mTextView;
        textView2.setTypeface(textView2.getTypeface(), this.mProgressParams.styleText);
        int[] iArr = this.mProgressParams.padding;
        if (iArr != null) {
            this.mTextView.setPadding(Controller.dp2px(getContext(), iArr[0]), Controller.dp2px(getContext(), iArr[1]), Controller.dp2px(getContext(), iArr[2]), Controller.dp2px(getContext(), iArr[3]));
        }
        addView(this.mTextView);
        if (!TextUtils.isEmpty(this.mProgressParams.text)) {
            this.mTextView.setText(this.mProgressParams.text);
        }
        this.mViewUpdateHandler = new Handler() { // from class: com.mylhyl.circledialog.view.BodyProgressView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (BodyProgressView.this.mProgressParams.style == 0) {
                    String str = ((int) ((BodyProgressView.this.mProgressBar.getProgress() / BodyProgressView.this.mProgressBar.getMax()) * 100.0f)) + "%";
                    if (BodyProgressView.this.mProgressParams.text.contains("%s")) {
                        BodyProgressView.this.mTextView.setText(String.format(BodyProgressView.this.mProgressParams.text, str));
                        return;
                    }
                    BodyProgressView.this.mTextView.setText(BodyProgressView.this.mProgressParams.text + str);
                    return;
                }
                BodyProgressView.this.mTextView.setText(BodyProgressView.this.mProgressParams.text);
            }
        };
        this.mTextView.setText(this.mProgressParams.text);
    }

    private void createProgressBar() {
        int i = this.mProgressParams.progressDrawableId;
        if (this.mProgressParams.style == 0) {
            if (i != 0) {
                ProgressBar progressBar = new ProgressBar(getContext());
                this.mProgressBar = progressBar;
                setFieldValue(progressBar, "mOnlyIndeterminate", new Boolean(false));
                this.mProgressBar.setIndeterminate(false);
                if (Controller.SDK_LOLLIPOP) {
                    this.mProgressBar.setProgressDrawableTiled(getContext().getDrawable(i));
                } else {
                    this.mProgressBar.setProgressDrawable(getContext().getResources().getDrawable(i));
                }
            } else {
                this.mProgressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
            }
            this.mProgressParams.progressHeight = CircleDimen.PROGRESS_HEIGHT_HORIZONTAL;
        } else {
            if (i != 0) {
                this.mProgressBar = new ProgressBar(getContext());
                if (Controller.SDK_LOLLIPOP) {
                    this.mProgressBar.setIndeterminateDrawableTiled(getContext().getDrawable(i));
                } else {
                    this.mProgressBar.setIndeterminateDrawable(getContext().getResources().getDrawable(i));
                }
            } else {
                this.mProgressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyle);
                if (this.mProgressParams.indeterminateColor != 0) {
                    this.mProgressBar.setIndeterminateTintList(ColorStateList.valueOf(this.mProgressParams.indeterminateColor));
                }
            }
            this.mProgressParams.progressHeight = CircleDimen.PROGRESS_HEIGHT_SPINNER;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, Controller.dp2px(getContext(), this.mProgressParams.progressHeight));
        int[] iArr = this.mProgressParams.margins;
        if (iArr != null) {
            layoutParams.setMargins(Controller.dp2px(getContext(), iArr[0]), Controller.dp2px(getContext(), iArr[1]), Controller.dp2px(getContext(), iArr[2]), Controller.dp2px(getContext(), iArr[3]));
        }
        addView(this.mProgressBar, layoutParams);
    }

    private void onProgressChanged() {
        Handler handler = this.mViewUpdateHandler;
        if (handler == null || handler.hasMessages(0)) {
            return;
        }
        this.mViewUpdateHandler.sendEmptyMessage(0);
    }
}
