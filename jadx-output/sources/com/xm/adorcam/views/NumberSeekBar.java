package com.xm.adorcam.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.xm.adorcam.R;
import com.xm.adorcam.utils.AppLog;

/* JADX INFO: loaded from: classes2.dex */
public class NumberSeekBar extends SeekBar {
    private Bitmap bm;
    private int imagepaddingleft;
    private int imagepaddingtop;
    private boolean isMysetPadding;
    private float mImgHei;
    private float mImgWidth;
    private Paint mPaint;
    private String mText;
    private float mTextWidth;
    private int oldPaddingBottom;
    private int oldPaddingLeft;
    private int oldPaddingRight;
    private int oldPaddingTop;
    private Resources res;
    private int textpaddingleft;
    private int textpaddingtop;
    private int textsize;

    public NumberSeekBar(Context context) {
        super(context);
        this.isMysetPadding = true;
        this.textsize = 20;
        init();
    }

    public NumberSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isMysetPadding = true;
        this.textsize = 20;
        init();
    }

    public NumberSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isMysetPadding = true;
        this.textsize = 20;
        init();
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        if (this.isMysetPadding) {
            super.setPadding(i, i2, i3, i4);
        }
    }

    private void init() {
        this.res = getResources();
        initBitmap();
        initDraw();
        setPadding();
    }

    private void initDraw() {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setTypeface(Typeface.DEFAULT);
        this.mPaint.setTextSize(this.textsize);
        this.mPaint.setColor(-14418865);
    }

    private void initBitmap() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.res, R.drawable.seek_bar_bg);
        this.bm = bitmapDecodeResource;
        if (bitmapDecodeResource != null) {
            this.mImgWidth = bitmapDecodeResource.getWidth();
            this.mImgHei = this.bm.getHeight();
        } else {
            this.mImgWidth = 0.0f;
            this.mImgHei = 0.0f;
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            String str = getProgress() + "s";
            this.mText = str;
            this.mTextWidth = this.mPaint.measureText(str);
            Rect bounds = getProgressDrawable().getBounds();
            float fWidth = ((bounds.width() * getProgress()) / getMax()) + this.imagepaddingleft + this.oldPaddingLeft;
            float f = this.imagepaddingtop + this.oldPaddingTop;
            float fWidth2 = ((((bounds.width() * getProgress()) / getMax()) + (this.mImgWidth / 2.0f)) - (this.mTextWidth / 2.0f)) + this.textpaddingleft + this.oldPaddingLeft;
            float textHei = this.textpaddingtop + f + (this.mImgHei / 2.0f) + (getTextHei() / 4.0f);
            AppLog.log("xText--->" + fWidth2);
            canvas.drawBitmap(this.bm, fWidth, f, this.mPaint);
            canvas.drawText(this.mText, fWidth2, textHei, this.mPaint);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setPadding() {
        int bitmapHeigh = getBitmapHeigh() + this.oldPaddingTop;
        int bitmapWidth = (getBitmapWidth() / 2) + this.oldPaddingLeft;
        int bitmapWidth2 = (getBitmapWidth() / 2) + this.oldPaddingRight;
        int i = this.oldPaddingBottom;
        this.isMysetPadding = true;
        setPadding(bitmapWidth, bitmapHeigh, bitmapWidth2, i);
        this.isMysetPadding = false;
    }

    public void setBitmap(int i) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.res, i);
        this.bm = bitmapDecodeResource;
        if (bitmapDecodeResource != null) {
            this.mImgWidth = bitmapDecodeResource.getWidth();
            this.mImgHei = this.bm.getHeight();
        } else {
            this.mImgWidth = 0.0f;
            this.mImgHei = 0.0f;
        }
        setPadding();
    }

    public void setMyPadding(int i, int i2, int i3, int i4) {
        this.oldPaddingTop = i2;
        this.oldPaddingLeft = i;
        this.oldPaddingRight = i3;
        this.oldPaddingBottom = i4;
        this.isMysetPadding = true;
        setPadding(i + (getBitmapWidth() / 2), i2 + getBitmapHeigh(), i3 + (getBitmapWidth() / 2), i4);
        this.isMysetPadding = false;
    }

    public void setTextSize(int i) {
        this.textsize = i;
        this.mPaint.setTextSize(i);
    }

    public void setTextColor(int i) {
        this.mPaint.setColor(i);
    }

    public void setTextPadding(int i, int i2) {
        this.textpaddingleft = i2;
        this.textpaddingtop = i;
    }

    public void setImagePadding(int i, int i2) {
        this.imagepaddingleft = i2;
        this.imagepaddingtop = i;
    }

    private int getBitmapWidth() {
        return (int) Math.ceil(this.mImgWidth);
    }

    private int getBitmapHeigh() {
        return (int) Math.ceil(this.mImgHei);
    }

    private float getTextHei() {
        Paint.FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        return ((float) Math.ceil(fontMetrics.descent - fontMetrics.top)) + 2.0f;
    }

    public int getTextpaddingleft() {
        return this.textpaddingleft;
    }

    public int getTextpaddingtop() {
        return this.textpaddingtop;
    }

    public int getImagepaddingleft() {
        return this.imagepaddingleft;
    }

    public int getImagepaddingtop() {
        return this.imagepaddingtop;
    }

    public int getTextsize() {
        return this.textsize;
    }
}
