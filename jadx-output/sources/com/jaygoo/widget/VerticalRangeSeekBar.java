package com.jaygoo.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class VerticalRangeSeekBar extends RangeSeekBar {
    public static final int DIRECTION_LEFT = 1;
    public static final int DIRECTION_RIGHT = 2;
    public static final int TEXT_DIRECTION_HORIZONTAL = 2;
    public static final int TEXT_DIRECTION_VERTICAL = 1;
    private int maxTickMarkWidth;
    private int orientation;
    private int tickMarkDirection;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DirectionDef {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TextDirectionDef {
    }

    public VerticalRangeSeekBar(Context context) {
        this(context, null);
    }

    public VerticalRangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.orientation = 1;
        this.tickMarkDirection = 1;
        initAttrs(attributeSet);
        initSeekBar(attributeSet);
    }

    private void initAttrs(AttributeSet attributeSet) {
        try {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.VerticalRangeSeekBar);
            this.orientation = typedArrayObtainStyledAttributes.getInt(R.styleable.VerticalRangeSeekBar_rsb_orientation, 1);
            this.tickMarkDirection = typedArrayObtainStyledAttributes.getInt(R.styleable.VerticalRangeSeekBar_rsb_tick_mark_orientation, 1);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initSeekBar(AttributeSet attributeSet) {
        this.leftSB = new VerticalSeekBar(this, attributeSet, true);
        this.rightSB = new VerticalSeekBar(this, attributeSet, false);
        this.rightSB.setVisible(getSeekBarMode() != 1);
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i2, i, i4, i3);
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onMeasure(int i, int i2) {
        int rawHeight;
        int iMakeMeasureSpec;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (mode == 1073741824) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else if (mode == Integer.MIN_VALUE && (getParent() instanceof ViewGroup) && size == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((ViewGroup) getParent()).getMeasuredHeight(), Integer.MIN_VALUE);
        } else {
            if (getGravity() == 2) {
                rawHeight = (getProgressTop() * 2) + getProgressHeight();
            } else {
                rawHeight = (int) getRawHeight();
            }
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(rawHeight, 1073741824);
        }
        super.onMeasure(iMakeMeasureSpec, i2);
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.orientation == 1) {
            canvas.rotate(-90.0f);
            canvas.translate(-getHeight(), 0.0f);
        } else {
            canvas.rotate(90.0f);
            canvas.translate(0.0f, -getWidth());
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010c  */
    @Override // com.jaygoo.widget.RangeSeekBar
    protected void onDrawTickMark(Canvas canvas, Paint paint) {
        float progressLeft;
        int progressBottom;
        int i;
        int progressLeft2;
        if (getTickMarkTextArray() != null) {
            int length = getTickMarkTextArray().length;
            int progressWidth = getProgressWidth() / (length - 1);
            for (int i2 = 0; i2 < length; i2++) {
                String string = getTickMarkTextArray()[i2].toString();
                if (!TextUtils.isEmpty(string)) {
                    paint.getTextBounds(string, 0, string.length(), this.tickMarkTextRect);
                    paint.setColor(getTickMarkTextColor());
                    if (getTickMarkMode() == 1) {
                        if (getTickMarkGravity() == 2) {
                            progressLeft2 = (getProgressLeft() + (i2 * progressWidth)) - this.tickMarkTextRect.width();
                        } else if (getTickMarkGravity() == 1) {
                            progressLeft = (getProgressLeft() + (i2 * progressWidth)) - (this.tickMarkTextRect.width() / 2.0f);
                        } else {
                            progressLeft2 = getProgressLeft() + (i2 * progressWidth);
                        }
                        progressLeft = progressLeft2;
                    } else {
                        float f = Utils.parseFloat(string);
                        SeekBarState[] rangeSeekBarState = getRangeSeekBarState();
                        if (Utils.compareFloat(f, rangeSeekBarState[0].value) != -1 && Utils.compareFloat(f, rangeSeekBarState[1].value) != 1 && getSeekBarMode() == 2) {
                            paint.setColor(getTickMarkInRangeTextColor());
                        }
                        progressLeft = (getProgressLeft() + ((getProgressWidth() * (f - getMinProgress())) / (getMaxProgress() - getMinProgress()))) - (this.tickMarkTextRect.width() / 2.0f);
                    }
                    if (getTickMarkLayoutGravity() == 0) {
                        progressBottom = getProgressTop() - getTickMarkTextMargin();
                    } else {
                        progressBottom = getProgressBottom() + getTickMarkTextMargin() + this.tickMarkTextRect.height();
                    }
                    float f2 = progressBottom;
                    float fWidth = (this.tickMarkTextRect.width() / 2.0f) + progressLeft;
                    float fHeight = f2 - (this.tickMarkTextRect.height() / 2.0f);
                    if (this.tickMarkDirection != 1) {
                        i = 0;
                    } else {
                        int i3 = this.orientation;
                        if (i3 == 1) {
                            i = 90;
                        } else if (i3 == 2) {
                            i = -90;
                        } else {
                            i = 0;
                        }
                    }
                    if (i != 0) {
                        canvas.rotate(i, fWidth, fHeight);
                    }
                    canvas.drawText(string, progressLeft, f2, paint);
                    if (i != 0) {
                        canvas.rotate(-i, fWidth, fHeight);
                    }
                }
            }
        }
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected int getTickMarkRawHeight() {
        int tickMarkTextMargin;
        int i;
        if (this.maxTickMarkWidth > 0) {
            tickMarkTextMargin = getTickMarkTextMargin();
            i = this.maxTickMarkWidth;
        } else {
            if (getTickMarkTextArray() == null || getTickMarkTextArray().length <= 0) {
                return 0;
            }
            int length = getTickMarkTextArray().length;
            this.maxTickMarkWidth = Utils.measureText(String.valueOf(getTickMarkTextArray()[0]), getTickMarkTextSize()).width();
            for (int i2 = 1; i2 < length; i2++) {
                int iWidth = Utils.measureText(String.valueOf(getTickMarkTextArray()[i2]), getTickMarkTextSize()).width();
                if (this.maxTickMarkWidth < iWidth) {
                    this.maxTickMarkWidth = iWidth;
                }
            }
            tickMarkTextMargin = getTickMarkTextMargin();
            i = this.maxTickMarkWidth;
        }
        return tickMarkTextMargin + i;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public void setTickMarkTextSize(int i) {
        super.setTickMarkTextSize(i);
        this.maxTickMarkWidth = 0;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public void setTickMarkTextArray(CharSequence[] charSequenceArr) {
        super.setTickMarkTextArray(charSequenceArr);
        this.maxTickMarkWidth = 0;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected float getEventX(MotionEvent motionEvent) {
        if (this.orientation == 1) {
            return getHeight() - motionEvent.getY();
        }
        return motionEvent.getY();
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected float getEventY(MotionEvent motionEvent) {
        if (this.orientation == 1) {
            return motionEvent.getX();
        }
        return (-motionEvent.getX()) + getWidth();
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public VerticalSeekBar getLeftSeekBar() {
        return (VerticalSeekBar) this.leftSB;
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    public VerticalSeekBar getRightSeekBar() {
        return (VerticalSeekBar) this.rightSB;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public int getTickMarkDirection() {
        return this.tickMarkDirection;
    }

    public void setTickMarkDirection(int i) {
        this.tickMarkDirection = i;
    }
}
