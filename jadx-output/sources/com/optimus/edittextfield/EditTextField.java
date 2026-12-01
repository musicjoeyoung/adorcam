package com.optimus.edittextfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;

/* JADX INFO: loaded from: classes3.dex */
public class EditTextField extends EditText {
    private int mButtonPadding;
    private Bitmap mClearButton;
    private ClearButtonMode mClearButtonMode;
    private boolean mClearStatus;
    private Context mContext;
    private int mInitPaddingRight;
    private Paint mPaint;

    public enum ClearButtonMode {
        NEVER,
        ALWAYS,
        WHILEEDITING,
        UNLESSEDITING
    }

    public EditTextField(Context context) {
        super(context);
        this.mClearStatus = false;
        this.mButtonPadding = dp2px(3.0f);
        init(context, null);
    }

    public EditTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mClearStatus = false;
        this.mButtonPadding = dp2px(3.0f);
        init(context, attributeSet);
    }

    public EditTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mClearStatus = false;
        this.mButtonPadding = dp2px(3.0f);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.EditTextField);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.EditTextField_clearButtonMode, 0);
        if (integer == 1) {
            this.mClearButtonMode = ClearButtonMode.ALWAYS;
        } else if (integer == 2) {
            this.mClearButtonMode = ClearButtonMode.WHILEEDITING;
        } else if (integer == 3) {
            this.mClearButtonMode = ClearButtonMode.UNLESSEDITING;
        } else {
            this.mClearButtonMode = ClearButtonMode.NEVER;
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.EditTextField_clearButtonDrawable, R.drawable.clear_button);
        typedArrayObtainStyledAttributes.recycle();
        this.mClearButton = ((BitmapDrawable) getDrawableCompat(resourceId)).getBitmap();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mInitPaddingRight = getPaddingRight();
    }

    /* JADX INFO: renamed from: com.optimus.edittextfield.EditTextField$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$optimus$edittextfield$EditTextField$ClearButtonMode;

        static {
            int[] iArr = new int[ClearButtonMode.values().length];
            $SwitchMap$com$optimus$edittextfield$EditTextField$ClearButtonMode = iArr;
            try {
                iArr[ClearButtonMode.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$optimus$edittextfield$EditTextField$ClearButtonMode[ClearButtonMode.WHILEEDITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$optimus$edittextfield$EditTextField$ClearButtonMode[ClearButtonMode.UNLESSEDITING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void buttonManager(Canvas canvas) {
        int i = AnonymousClass1.$SwitchMap$com$optimus$edittextfield$EditTextField$ClearButtonMode[this.mClearButtonMode.ordinal()];
        if (i == 1) {
            drawBitmap(canvas, getRect(true));
            this.mClearStatus = true;
        } else if (i == 2) {
            drawBitmap(canvas, getRect(hasFocus() && getText().length() > 0));
            this.mClearStatus = hasFocus() && getText().length() > 0;
        } else if (i == 3) {
            drawBitmap(canvas, getRect(!hasFocus() && getText().length() > 0));
            this.mClearStatus = !hasFocus() && getText().length() > 0;
        } else {
            drawBitmap(canvas, getRect(false));
            this.mClearStatus = false;
        }
    }

    private void setPadding(boolean z) {
        int i;
        int i2 = this.mInitPaddingRight;
        if (z) {
            int width = this.mClearButton.getWidth();
            int i3 = this.mButtonPadding;
            i = width + i3 + i3;
        } else {
            i = 0;
        }
        setPadding(getPaddingLeft(), getPaddingTop(), i2 + i, getPaddingBottom());
    }

    private Rect getRect(boolean z) {
        int i;
        if (z) {
            int measuredWidth = getMeasuredWidth() + getScrollX();
            int i2 = this.mButtonPadding;
            i = (measuredWidth - i2) - i2;
        } else {
            i = 0;
        }
        int width = z ? i - this.mClearButton.getWidth() : 0;
        int measuredHeight = z ? (getMeasuredHeight() - this.mClearButton.getHeight()) / 2 : 0;
        int height = z ? this.mClearButton.getHeight() + measuredHeight : 0;
        setPadding(z);
        return new Rect(width, measuredHeight, i, height);
    }

    private void drawBitmap(Canvas canvas, Rect rect) {
        if (rect != null) {
            canvas.drawBitmap(this.mClearButton, (Rect) null, rect, this.mPaint);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        buttonManager(canvas);
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && motionEvent.getX() - (getMeasuredWidth() - getPaddingRight()) >= 0.0f) {
            setError(null);
            setText("");
        }
        return super.onTouchEvent(motionEvent);
    }

    private Drawable getDrawableCompat(int i) {
        if (Build.VERSION.SDK_INT > 21) {
            return getResources().getDrawable(i, this.mContext.getTheme());
        }
        return getResources().getDrawable(i);
    }

    public void setButtonPadding(int i) {
        this.mButtonPadding = dp2px(i);
    }

    public void setClearButtonMode(ClearButtonMode clearButtonMode) {
        this.mClearButtonMode = clearButtonMode;
    }

    public boolean isShowing() {
        return this.mClearStatus;
    }

    public int dp2px(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }
}
