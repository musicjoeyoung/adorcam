package com.flod.drawabletextview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class DrawableTextView extends AppCompatTextView {
    private int canvasTransX;
    private int canvasTransY;
    private boolean enableCenterDrawables;
    private boolean enableTextInCenter;
    private boolean firstLayout;
    private boolean isCenterHorizontal;
    private boolean isCenterVertical;
    private Drawable[] mDrawables;
    private Rect[] mDrawablesBounds;
    private float mTextHeight;
    private float mTextWidth;

    @Retention(RetentionPolicy.SOURCE)
    public @interface POSITION {
        public static final int BOTTOM = 3;
        public static final int END = 2;
        public static final int START = 0;
        public static final int TOP = 1;
    }

    public DrawableTextView(Context context) {
        super(context);
        this.mDrawables = new Drawable[]{null, null, null, null};
        this.mDrawablesBounds = new Rect[4];
        this.canvasTransX = 0;
        this.canvasTransY = 0;
        init(context, null);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDrawables = new Drawable[]{null, null, null, null};
        this.mDrawablesBounds = new Rect[4];
        this.canvasTransX = 0;
        this.canvasTransY = 0;
        init(context, attributeSet);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDrawables = new Drawable[]{null, null, null, null};
        this.mDrawablesBounds = new Rect[4];
        this.canvasTransX = 0;
        this.canvasTransY = 0;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DrawableTextView);
        this.enableCenterDrawables = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DrawableTextView_enableCenterDrawables, true);
        this.enableTextInCenter = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DrawableTextView_enableTextInCenter, false);
        Drawable drawable = compoundDrawablesRelative[0];
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            bounds.right = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableStartWidth, compoundDrawablesRelative[0].getIntrinsicWidth());
            bounds.bottom = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableStartHeight, compoundDrawablesRelative[0].getIntrinsicHeight());
        }
        Drawable drawable2 = compoundDrawablesRelative[1];
        if (drawable2 != null) {
            Rect bounds2 = drawable2.getBounds();
            bounds2.right = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableTopWidth, compoundDrawablesRelative[1].getIntrinsicWidth());
            bounds2.bottom = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableTopHeight, compoundDrawablesRelative[1].getIntrinsicHeight());
        }
        Drawable drawable3 = compoundDrawablesRelative[2];
        if (drawable3 != null) {
            Rect bounds3 = drawable3.getBounds();
            bounds3.right = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableEndWidth, compoundDrawablesRelative[2].getIntrinsicWidth());
            bounds3.bottom = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableEndHeight, compoundDrawablesRelative[2].getIntrinsicHeight());
        }
        Drawable drawable4 = compoundDrawablesRelative[3];
        if (drawable4 != null) {
            Rect bounds4 = drawable4.getBounds();
            bounds4.right = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableBottomWidth, compoundDrawablesRelative[3].getIntrinsicWidth());
            bounds4.bottom = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.DrawableTextView_drawableBottomHeight, compoundDrawablesRelative[3].getIntrinsicHeight());
        }
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawables(compoundDrawablesRelative[0], compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.enableCenterDrawables) {
            int absoluteGravity = Gravity.getAbsoluteGravity(getGravity(), getLayoutDirection());
            this.isCenterHorizontal = (absoluteGravity & 7) == 1;
            this.isCenterVertical = (absoluteGravity & 112) == 16;
        }
        if (this.firstLayout) {
            return;
        }
        onFirstLayout(i, i2, i3, i4);
        this.firstLayout = true;
    }

    protected void onFirstLayout(int i, int i2, int i3, int i4) {
        measureTextWidth();
        measureTextHeight();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004d  */
    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int iWidth;
        if (this.enableCenterDrawables && (this.isCenterHorizontal | this.isCenterVertical)) {
            boolean z = !TextUtils.isEmpty(getText());
            int iHeight = 0;
            if (this.mDrawables[0] != null) {
                Rect rect = this.mDrawablesBounds[0];
                int iCalcOffset = (int) calcOffset(0);
                this.mDrawables[0].setBounds(rect.left + iCalcOffset, rect.top, rect.right + iCalcOffset, rect.bottom);
                if (this.isCenterHorizontal && z) {
                    iWidth = 0 - ((this.mDrawablesBounds[0].width() + getCompoundDrawablePadding()) >> 1);
                } else {
                    iWidth = 0;
                }
            } else {
                iWidth = 0;
            }
            if (this.mDrawables[1] != null) {
                Rect rect2 = this.mDrawablesBounds[1];
                int iCalcOffset2 = (int) calcOffset(1);
                this.mDrawables[1].setBounds(rect2.left, rect2.top + iCalcOffset2, rect2.right, rect2.bottom + iCalcOffset2);
                if (this.isCenterVertical && z) {
                    iHeight = 0 - ((this.mDrawablesBounds[1].height() + getCompoundDrawablePadding()) >> 1);
                }
            }
            if (this.mDrawables[2] != null) {
                Rect rect3 = this.mDrawablesBounds[2];
                int i = -((int) calcOffset(2));
                this.mDrawables[2].setBounds(rect3.left + i, rect3.top, rect3.right + i, rect3.bottom);
                if (this.isCenterHorizontal && z) {
                    iWidth += (this.mDrawablesBounds[2].width() + getCompoundDrawablePadding()) >> 1;
                }
            }
            if (this.mDrawables[3] != null) {
                Rect rect4 = this.mDrawablesBounds[3];
                int i2 = -((int) calcOffset(3));
                this.mDrawables[3].setBounds(rect4.left, rect4.top + i2, rect4.right, rect4.bottom + i2);
                if (this.isCenterVertical && z) {
                    iHeight += (this.mDrawablesBounds[3].height() + getCompoundDrawablePadding()) >> 1;
                }
            }
            if (this.enableTextInCenter && z) {
                canvas.translate(iWidth, iHeight);
                this.canvasTransX = iWidth;
                this.canvasTransY = iHeight;
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onDrawForeground(Canvas canvas) {
        canvas.translate(-this.canvasTransX, -this.canvasTransY);
        super.onDrawForeground(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    private float calcOffset(int i) {
        float width;
        float compoundPaddingStart;
        float textWidth;
        if (i == 0) {
            width = getWidth();
            compoundPaddingStart = getCompoundPaddingStart() + getCompoundPaddingEnd();
            textWidth = getTextWidth();
        } else {
            if (i != 1) {
                if (i == 2) {
                    width = getWidth();
                    compoundPaddingStart = getCompoundPaddingStart() + getCompoundPaddingEnd();
                    textWidth = getTextWidth();
                } else if (i != 3) {
                    return 0.0f;
                }
            }
            width = getHeight();
            compoundPaddingStart = getCompoundPaddingTop() + getCompoundPaddingBottom();
            textWidth = getTextHeight();
        }
        return (width - (compoundPaddingStart + textWidth)) / 2.0f;
    }

    protected int getCanvasTransX() {
        return this.canvasTransX;
    }

    protected int getCanvasTransY() {
        return this.canvasTransY;
    }

    protected void measureTextWidth() {
        String string;
        Rect rect = new Rect();
        getLineBounds(0, rect);
        if (getText() != null && getText().length() > 0) {
            string = getText().toString();
        } else if (getHint() != null && getHint().length() > 0) {
            string = getHint().toString();
        } else {
            string = "";
        }
        float fMeasureText = getPaint().measureText(string);
        float fWidth = rect.width();
        if (fMeasureText > fWidth && fWidth != 0.0f) {
            fMeasureText = fWidth;
        }
        this.mTextWidth = fMeasureText;
    }

    protected void measureTextHeight() {
        if ((getText() != null && getText().length() > 0) || (getHint() != null && getHint().length() > 0)) {
            this.mTextHeight = getLineHeight() * getLineCount();
        } else {
            this.mTextHeight = 0.0f;
        }
    }

    protected float getTextWidth() {
        return this.mTextWidth;
    }

    public float getTextHeight() {
        return this.mTextHeight;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        measureTextWidth();
        measureTextHeight();
    }

    public void setDrawable(int i, Drawable drawable, int i2, int i3) {
        this.mDrawables[i] = drawable;
        if (drawable != null) {
            Rect rect = new Rect();
            if (i2 == -1 && i3 == -1) {
                if (drawable.getBounds().width() > 0 && drawable.getBounds().height() > 0) {
                    Rect bounds = drawable.getBounds();
                    rect.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                } else {
                    rect.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                }
            } else {
                rect.right = i2;
                rect.bottom = i3;
            }
            this.mDrawables[i].setBounds(rect.left, rect.top, rect.right, rect.bottom);
            this.mDrawablesBounds[i] = rect;
        }
        Drawable[] drawableArr = this.mDrawables;
        super.setCompoundDrawables(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        storeDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        storeDrawables(drawable, drawable2, drawable3, drawable4);
    }

    private void storeDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        Drawable[] drawableArr = this.mDrawables;
        if (drawableArr != null) {
            if (drawable != null && drawable != drawableArr[0]) {
                this.mDrawablesBounds[0] = drawable.copyBounds();
            }
            Drawable[] drawableArr2 = this.mDrawables;
            drawableArr2[0] = drawable;
            if (drawable2 != null && drawable2 != drawableArr2[1]) {
                this.mDrawablesBounds[1] = drawable2.copyBounds();
            }
            Drawable[] drawableArr3 = this.mDrawables;
            drawableArr3[1] = drawable2;
            if (drawable3 != null && drawable3 != drawableArr3[2]) {
                this.mDrawablesBounds[2] = drawable3.copyBounds();
            }
            Drawable[] drawableArr4 = this.mDrawables;
            drawableArr4[2] = drawable3;
            if (drawable4 != null && drawable4 != drawableArr4[3]) {
                this.mDrawablesBounds[3] = drawable4.copyBounds();
            }
            this.mDrawables[3] = drawable4;
        }
    }

    protected Drawable[] copyDrawables(boolean z) {
        Drawable[] drawableArr = (Drawable[]) Arrays.copyOf(getDrawables(), 4);
        if (z) {
            clearOffset(drawableArr);
        }
        return drawableArr;
    }

    private void clearOffset(Drawable... drawableArr) {
        for (Drawable drawable : drawableArr) {
            if (drawable != null) {
                Rect bounds = drawable.getBounds();
                bounds.offset(-bounds.left, -bounds.top);
            }
        }
    }

    protected int dp2px(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public DrawableTextView setDrawableStart(Drawable drawable, int i, int i2) {
        setDrawable(0, drawable, dp2px(i), dp2px(i2));
        return this;
    }

    public DrawableTextView setDrawableStart(Drawable drawable) {
        setDrawableStart(drawable, -1, -1);
        return this;
    }

    public DrawableTextView setDrawableTop(Drawable drawable, int i, int i2) {
        setDrawable(1, drawable, dp2px(i), dp2px(i2));
        return this;
    }

    public DrawableTextView setDrawableTop(Drawable drawable) {
        setDrawableTop(drawable, -1, -1);
        return this;
    }

    public DrawableTextView setDrawableEnd(Drawable drawable, int i, int i2) {
        setDrawable(2, drawable, dp2px(i), dp2px(i2));
        return this;
    }

    public DrawableTextView setDrawableEnd(Drawable drawable) {
        setDrawableEnd(drawable, -1, -1);
        return this;
    }

    public DrawableTextView setDrawableBottom(Drawable drawable, int i, int i2) {
        setDrawable(3, drawable, dp2px(i), dp2px(i2));
        return this;
    }

    public DrawableTextView setDrawableBottom(Drawable drawable) {
        setDrawableBottom(drawable, -1, -1);
        return this;
    }

    public DrawableTextView setEnableCenterDrawables(boolean z) {
        if (this.enableCenterDrawables) {
            clearOffset(this.mDrawables);
        }
        this.enableCenterDrawables = z;
        return this;
    }

    public DrawableTextView setEnableTextInCenter(boolean z) {
        this.enableTextInCenter = z;
        return this;
    }

    public boolean isEnableTextInCenter() {
        return this.enableTextInCenter;
    }

    public boolean isEnableCenterDrawables() {
        return this.enableCenterDrawables;
    }

    public Drawable[] getDrawables() {
        return this.mDrawables;
    }
}
