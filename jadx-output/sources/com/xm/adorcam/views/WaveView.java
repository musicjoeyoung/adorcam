package com.xm.adorcam.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.xm.adorcam.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WaveView extends View {
    private boolean isFill;
    private List<Integer> mAlphas;
    private int mColor;
    private int mImageRadius;
    private boolean mIsWave;
    private Integer mMaxRadius;
    private Paint mPaint;
    private List<Integer> mRadius;
    private int mWidth;

    public WaveView(Context context) {
        this(context, null);
    }

    public WaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mColor = getResources().getColor(R.color.colorAccent);
        this.mImageRadius = 100;
        this.mWidth = 3;
        this.mMaxRadius = 300;
        this.mIsWave = false;
        this.mAlphas = new ArrayList();
        this.mRadius = new ArrayList();
        this.isFill = true;
        init();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WaveView, i, 0);
        this.mColor = typedArrayObtainStyledAttributes.getColor(0, this.mColor);
        this.mWidth = typedArrayObtainStyledAttributes.getInt(2, this.mWidth);
        this.mImageRadius = typedArrayObtainStyledAttributes.getInt(1, this.mImageRadius);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void init() {
        this.mPaint = new Paint();
        this.mAlphas.add(125);
        this.mRadius.add(0);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.mMaxRadius = Integer.valueOf((getWidth() > getHeight() ? getHeight() : getWidth()) / 2);
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.mPaint.setColor(this.mColor);
        for (int i = 0; i < this.mAlphas.size(); i++) {
            Integer num = this.mAlphas.get(i);
            this.mPaint.setAlpha(num.intValue());
            Integer num2 = this.mRadius.get(i);
            if (this.isFill) {
                this.mPaint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mImageRadius + num2.intValue(), this.mPaint);
                this.mPaint.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mImageRadius + num2.intValue(), this.mPaint);
            } else {
                this.mPaint.setStyle(Paint.Style.STROKE);
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mImageRadius + num2.intValue(), this.mPaint);
            }
            if (num.intValue() > 0 && this.mImageRadius + num2.intValue() < this.mMaxRadius.intValue()) {
                this.mAlphas.set(i, Integer.valueOf((int) ((1.0f - (((this.mImageRadius + num2.intValue()) * 1.0f) / this.mMaxRadius.intValue())) * 125.0f)));
                this.mRadius.set(i, Integer.valueOf(num2.intValue() + 5));
            } else if (num.intValue() < 0 && this.mImageRadius + num2.intValue() > this.mMaxRadius.intValue()) {
                this.mRadius.remove(i);
                this.mAlphas.remove(i);
            }
        }
        List<Integer> list = this.mRadius;
        if (list.get(list.size() - 1).intValue() == this.mWidth) {
            addWave();
        }
        if (this.mIsWave) {
            invalidate();
        }
    }

    public void start() {
        this.mIsWave = true;
        invalidate();
    }

    public void stop() {
        this.mIsWave = false;
    }

    public boolean isWave() {
        return this.mIsWave;
    }

    public void setColor(int i) {
        this.mColor = i;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public void setMaxRadius(int i) {
        this.mMaxRadius = Integer.valueOf(i);
    }

    public void setImageRadius(int i) {
        this.mImageRadius = i;
    }

    public boolean isFill() {
        return this.isFill;
    }

    public void setFill(boolean z) {
        this.isFill = z;
    }

    public void addWave() {
        this.mAlphas.add(125);
        this.mRadius.add(0);
    }
}
