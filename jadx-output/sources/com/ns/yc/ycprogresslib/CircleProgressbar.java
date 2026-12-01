package com.ns.yc.ycprogresslib;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.xm.sdk.struct.APPToDevS;

/* JADX INFO: loaded from: classes3.dex */
public class CircleProgressbar extends AppCompatTextView {
    final Rect bounds;
    private int circleColor;
    private ColorStateList inCircleColors;
    private int listenerWhat;
    private RectF mArcRect;
    private OnCircleProgressListener mCountdownProgressListener;
    private Paint mPaint;
    private int mProgressType;
    private int outLineColor;
    private int outLineWidth;
    private int progress;
    private Runnable progressChangeTask;
    private int progressLineColor;
    private int progressLineWidth;
    private long timeMillis;

    /* JADX INFO: Access modifiers changed from: private */
    public int validateProgress(int i) {
        if (i > 100) {
            return 100;
        }
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public CircleProgressbar(Context context) {
        this(context, null);
    }

    public CircleProgressbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgressbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.outLineColor = ViewCompat.MEASURED_STATE_MASK;
        this.outLineWidth = 2;
        this.inCircleColors = ColorStateList.valueOf(0);
        this.progressLineColor = -16776961;
        this.progressLineWidth = 8;
        this.mPaint = new Paint();
        this.mArcRect = new RectF();
        this.progress = 100;
        this.mProgressType = 2;
        this.timeMillis = 0L;
        this.bounds = new Rect();
        this.listenerWhat = 0;
        this.progressChangeTask = new Runnable() { // from class: com.ns.yc.ycprogresslib.CircleProgressbar.1
            @Override // java.lang.Runnable
            public void run() {
                CircleProgressbar.this.removeCallbacks(this);
                int i2 = CircleProgressbar.this.mProgressType;
                if (i2 == 1) {
                    CircleProgressbar.this.progress++;
                } else if (i2 == 2) {
                    CircleProgressbar.this.progress--;
                }
                if (CircleProgressbar.this.progress >= 0 && CircleProgressbar.this.progress <= 100) {
                    if (CircleProgressbar.this.mCountdownProgressListener != null) {
                        CircleProgressbar.this.mCountdownProgressListener.onProgress(CircleProgressbar.this.listenerWhat, CircleProgressbar.this.progress);
                    }
                    CircleProgressbar.this.invalidate();
                    if (CircleProgressbar.this.timeMillis == 0) {
                        CircleProgressbar circleProgressbar = CircleProgressbar.this;
                        circleProgressbar.postDelayed(circleProgressbar.progressChangeTask, 500L);
                        return;
                    } else {
                        CircleProgressbar circleProgressbar2 = CircleProgressbar.this;
                        circleProgressbar2.postDelayed(circleProgressbar2.progressChangeTask, CircleProgressbar.this.timeMillis / 100);
                        return;
                    }
                }
                CircleProgressbar circleProgressbar3 = CircleProgressbar.this;
                circleProgressbar3.progress = circleProgressbar3.validateProgress(circleProgressbar3.progress);
            }
        };
        initialize(context, attributeSet);
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        this.mPaint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleProgressbar);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CircleProgressbar_circle_color)) {
            this.inCircleColors = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.CircleProgressbar_circle_color);
        } else {
            this.inCircleColors = ColorStateList.valueOf(0);
        }
        this.circleColor = this.inCircleColors.getColorForState(getDrawableState(), 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        getDrawingRect(this.bounds);
        float fWidth = (this.bounds.height() > this.bounds.width() ? this.bounds.width() : this.bounds.height()) / 2;
        int colorForState = this.inCircleColors.getColorForState(getDrawableState(), 0);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(colorForState);
        canvas.drawCircle(this.bounds.centerX(), this.bounds.centerY(), fWidth - this.outLineWidth, this.mPaint);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.outLineWidth);
        this.mPaint.setColor(this.outLineColor);
        canvas.drawCircle(this.bounds.centerX(), this.bounds.centerY(), fWidth - (this.outLineWidth / 2), this.mPaint);
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(getText().toString(), this.bounds.centerX(), this.bounds.centerY() - ((paint.descent() + paint.ascent()) / 2.0f), paint);
        this.mPaint.setColor(this.progressLineColor);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.progressLineWidth);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        int i = (this.progressLineWidth + this.outLineWidth) / 2;
        this.mArcRect.set(this.bounds.left + i, this.bounds.top + i, this.bounds.right - i, this.bounds.bottom - i);
        canvas.drawArc(this.mArcRect, 0.0f, (this.progress * APPToDevS.XMP2P_CMD_SET_TAMPER_ALARM) / 100, false, this.mPaint);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = (this.outLineWidth + this.progressLineWidth) * 4;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= measuredHeight) {
            measuredWidth = measuredHeight;
        }
        int i4 = measuredWidth + i3;
        setMeasuredDimension(i4, i4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        validateCircleColor();
    }

    public void setOutLineColor(int i) {
        this.outLineColor = i;
        invalidate();
    }

    public void setOutLineWidth(int i) {
        this.outLineWidth = i;
        invalidate();
    }

    public void setInCircleColor(int i) {
        this.inCircleColors = ColorStateList.valueOf(i);
        invalidate();
    }

    private void validateCircleColor() {
        int colorForState = this.inCircleColors.getColorForState(getDrawableState(), 0);
        if (this.circleColor != colorForState) {
            this.circleColor = colorForState;
            invalidate();
        }
    }

    public void setProgressColor(int i) {
        this.progressLineColor = i;
        invalidate();
    }

    public void setProgressLineWidth(int i) {
        this.progressLineWidth = i;
        invalidate();
    }

    public void setProgress(int i) {
        this.progress = validateProgress(i);
        invalidate();
    }

    public int getProgress() {
        return this.progress;
    }

    public void setTimeMillis(long j) {
        this.timeMillis = j;
        invalidate();
    }

    public long getTimeMillis() {
        return this.timeMillis;
    }

    public void setProgressType(int i) {
        this.mProgressType = i;
        resetProgress();
        invalidate();
    }

    private void resetProgress() {
        int i = this.mProgressType;
        if (i == 1) {
            this.progress = 0;
        } else {
            if (i != 2) {
                return;
            }
            this.progress = 100;
        }
    }

    public int getProgressType() {
        return this.mProgressType;
    }

    public void setCountdownProgressListener(int i, OnCircleProgressListener onCircleProgressListener) {
        this.listenerWhat = i;
        this.mCountdownProgressListener = onCircleProgressListener;
    }

    public void start() {
        stop();
        post(this.progressChangeTask);
    }

    public void reStart() {
        resetProgress();
        start();
    }

    public void stop() {
        Runnable runnable = this.progressChangeTask;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
    }
}
