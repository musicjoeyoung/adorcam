package com.ns.yc.ycprogresslib;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes3.dex */
public class RingProgressBar extends View {
    public static final int UNIT_TEXT_ALIGN_MODE_CN = 1;
    public static final int UNIT_TEXT_ALIGN_MODE_DEFAULT = 0;
    public static final int UNIT_TEXT_ALIGN_MODE_EN = 2;
    private int dotBgColor;
    private int dotColor;
    private Bitmap mBitmap;
    private Canvas mCanvas;
    private float mCenterX;
    private float mCenterY;
    private Xfermode mClearCanvasXfermode;
    private Paint mPaint;
    private Xfermode mPercentThinXfermode;
    private Typeface mPercentTypeface;
    private float mSin_1;
    private int percent;
    private int percentTextColor;
    private float percentTextSize;
    private int percentThinPadding;
    private int progressMax;
    private int showMode;
    private String unitText;
    private int unitTextAlignMode;
    private int unitTextColor;
    private float unitTextSize;

    public RingProgressBar(Context context) {
        this(context, null);
    }

    public RingProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RingProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initialize(context, attributeSet);
        this.mSin_1 = (float) Math.sin(Math.toRadians(1.0d));
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPercentTypeface = Typeface.DEFAULT;
        this.mClearCanvasXfermode = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        if (this.percentThinPadding != 0) {
            this.mPercentThinXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        }
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RingProgressBar);
        this.progressMax = typedArrayObtainStyledAttributes.getInteger(R.styleable.RingProgressBar_progressMax, 100);
        this.dotColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RingProgressBar_dotColor, -1);
        this.dotBgColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RingProgressBar_dotBgColor, -7829368);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.RingProgressBar_showMode, 1);
        this.showMode = i;
        if (i != 0) {
            this.percentTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.RingProgressBar_percentTextSize, ProgressBarUtils.dp2px(context, 30.0f));
            this.percentTextColor = typedArrayObtainStyledAttributes.getInt(R.styleable.RingProgressBar_percentTextColor, -1);
            this.percentThinPadding = typedArrayObtainStyledAttributes.getInt(R.styleable.RingProgressBar_percentThinPadding, 0);
            this.unitText = typedArrayObtainStyledAttributes.getString(R.styleable.RingProgressBar_unitText);
            this.unitTextSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.RingProgressBar_unitTextSize, this.percentTextSize);
            this.unitTextColor = typedArrayObtainStyledAttributes.getInt(R.styleable.RingProgressBar_unitTextColor, ViewCompat.MEASURED_STATE_MASK);
            this.unitTextAlignMode = typedArrayObtainStyledAttributes.getInt(R.styleable.RingProgressBar_unitTextAlignMode, 0);
            if (this.unitText == null) {
                this.unitText = "%";
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawCircleDot(this.mCanvas);
        if (this.showMode != 0) {
            drawPercentUnit(this.mCanvas);
        }
        canvas.drawBitmap(this.mBitmap, 0.0f, 0.0f, (Paint) null);
    }

    private void drawCircleDot(Canvas canvas) {
        this.mPaint.setXfermode(this.mClearCanvasXfermode);
        this.mCanvas.drawPaint(this.mPaint);
        this.mPaint.setXfermode(null);
        float width = (getWidth() < getHeight() ? getWidth() : getHeight()) / 2.0f;
        this.mCenterX = getWidth() / 2.0f;
        this.mCenterY = getHeight() / 2.0f;
        float f = this.mSin_1;
        float f2 = (f * width) / (f + 1.0f);
        this.mPaint.setColor(this.dotColor);
        this.mPaint.setStyle(Paint.Style.FILL);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= this.percent) {
                break;
            }
            this.mCanvas.drawCircle(this.mCenterX, (this.mCenterY - width) + f2, f2, this.mPaint);
            this.mCanvas.rotate(3.6f, this.mCenterX, this.mCenterY);
            i = i2;
        }
        this.mPaint.setColor(this.dotBgColor);
        while (true) {
            int i3 = i + 1;
            if (i >= 100) {
                return;
            }
            this.mCanvas.drawCircle(this.mCenterX, (this.mCenterY - width) + f2, f2, this.mPaint);
            this.mCanvas.rotate(3.6f, this.mCenterX, this.mCenterY);
            i = i3;
        }
    }

    private void drawPercentUnit(Canvas canvas) {
        float f;
        float f2;
        float f3;
        this.mPaint.setTypeface(this.mPercentTypeface);
        this.mPaint.setTextSize(this.percentTextSize);
        float fMeasureText = this.mPaint.measureText(this.percent + "");
        this.mPaint.setTypeface(Typeface.DEFAULT);
        this.mPaint.setTextSize(this.unitTextSize);
        float fMeasureText2 = this.mPaint.measureText(this.unitText);
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        float f4 = fMeasureText2 + fMeasureText;
        if (this.showMode == 1) {
            float f5 = this.percentTextSize;
            float f6 = this.unitTextSize;
            if (f5 <= f6) {
                f5 = f6;
            }
            this.mPaint.setTextSize(f5);
            Paint.FontMetrics fontMetrics2 = this.mPaint.getFontMetrics();
            f = (this.mCenterY + ((fontMetrics2.descent - fontMetrics2.ascent) / 2.0f)) - fontMetrics2.descent;
        } else {
            f = 0.0f;
        }
        this.mPaint.setTypeface(this.mPercentTypeface);
        this.mPaint.setTextSize(this.percentTextSize);
        this.mPaint.setColor(this.percentTextColor);
        float f7 = f4 / 2.0f;
        canvas.drawText(this.percent + "", this.mCenterX - f7, f, this.mPaint);
        if (this.percentThinPadding != 0) {
            this.mPaint.setXfermode(this.mPercentThinXfermode);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(this.percentThinPadding);
            canvas.drawText(this.percent + "", this.mCenterX - f7, f, this.mPaint);
            this.mPaint.setXfermode(null);
            this.mPaint.setStyle(Paint.Style.FILL);
        }
        this.mPaint.setTypeface(Typeface.DEFAULT);
        this.mPaint.setTextSize(this.unitTextSize);
        this.mPaint.setColor(this.unitTextColor);
        int i = this.unitTextAlignMode;
        if (i == 1) {
            f2 = fontMetrics.descent;
            f3 = 4.0f;
        } else {
            if (i == 2) {
                f2 = fontMetrics.descent * 2.0f;
                f3 = 3.0f;
            }
            canvas.drawText(this.unitText, (this.mCenterX - f7) + fMeasureText, f, this.mPaint);
        }
        f -= f2 / f3;
        canvas.drawText(this.unitText, (this.mCenterX - f7) + fMeasureText, f, this.mPaint);
    }

    public synchronized void setProgressMax(int i) {
        try {
            if (i < 0 || i > 100) {
                throw new IllegalArgumentException("progressMax mustn't smaller than 0 or 100");
            }
            this.progressMax = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setProgress(int i) {
        if (i >= 0) {
            int i2 = this.progressMax;
            if (i <= i2) {
                this.percent = (i * 100) / i2;
                postInvalidate();
            }
        }
        throw new IllegalArgumentException(String.format(getResources().getString(R.string.progress_out_of_range), Integer.valueOf(this.progressMax)));
    }

    public void setDotColor(int i) {
        this.dotColor = i;
        invalidate();
    }

    public void setDotBgColor(int i) {
        this.dotBgColor = i;
        invalidate();
    }

    public void setShowMode(int i) {
        this.showMode = i;
    }

    public void setPercentTextSize(float f) {
        this.percentTextSize = f;
        invalidate();
    }

    public void setPercentTextColor(int i) {
        this.percentTextColor = i;
        invalidate();
    }

    public void setPercentThinPadding(int i) {
        this.percentThinPadding = i;
        invalidate();
    }

    public void setUnitText(String str) {
        this.unitText = str;
        invalidate();
    }

    public void setUnitTextSize(float f) {
        this.unitTextSize = f;
        invalidate();
    }

    public void setUnitTextColor(int i) {
        this.unitTextColor = i;
        invalidate();
    }
}
