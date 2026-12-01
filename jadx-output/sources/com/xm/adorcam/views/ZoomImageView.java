package com.xm.adorcam.views;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomImageView extends ImageView implements ViewTreeObserver.OnGlobalLayoutListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {
    private static final int TOUCH_SLOP = 8;
    private GestureDetector mGestureDetector;
    private boolean mHasInit;
    private float mInitScale;
    private boolean mIsAutoScaling;
    private int mLastPointerCount;
    private float mLastScaleX;
    private float mLastScaleY;
    private Matrix mMatrix;
    private float mMaxScale;
    private float mMidScale;
    private float mMinScale;
    private boolean mPicCanMove;
    private ScaleGestureDetector mScaleGestureDetector;
    private int mViewHeight;
    private int mViewWidth;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    public ZoomImageView(Context context) {
        this(context, null);
    }

    public ZoomImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZoomImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMatrix = new Matrix();
        setScaleType(ImageView.ScaleType.MATRIX);
        this.mScaleGestureDetector = new ScaleGestureDetector(context, this);
        setOnTouchListener(this);
        this.mGestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.xm.adorcam.views.ZoomImageView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (ZoomImageView.this.mIsAutoScaling) {
                    return true;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float scale = ZoomImageView.this.getScale();
                if (ZoomImageView.this.mMinScale <= scale && scale < ZoomImageView.this.mMidScale) {
                    ZoomImageView zoomImageView = ZoomImageView.this;
                    ZoomImageView zoomImageView2 = ZoomImageView.this;
                    zoomImageView.postDelayed(zoomImageView2.new AutoScaleRunnable(zoomImageView2.mMidScale, x, y), 0L);
                } else if (ZoomImageView.this.mMidScale <= scale && scale < ZoomImageView.this.mMaxScale) {
                    ZoomImageView zoomImageView3 = ZoomImageView.this;
                    ZoomImageView zoomImageView4 = ZoomImageView.this;
                    zoomImageView3.postDelayed(zoomImageView4.new AutoScaleRunnable(zoomImageView4.mMaxScale, x, y), 0L);
                } else {
                    ZoomImageView zoomImageView5 = ZoomImageView.this;
                    ZoomImageView zoomImageView6 = ZoomImageView.this;
                    zoomImageView5.postDelayed(zoomImageView6.new AutoScaleRunnable(zoomImageView6.mInitScale, x, y), 0L);
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                ViewParent parent = ZoomImageView.this.getParent();
                if (!(parent instanceof ViewPager)) {
                    return true;
                }
                Context context2 = ((ViewPager) parent).getContext();
                if (!(context2 instanceof Activity)) {
                    return true;
                }
                ((Activity) context2).finish();
                return true;
            }
        });
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Drawable drawable;
        this.mViewWidth = getWidth();
        this.mViewHeight = getHeight();
        if (this.mHasInit || (drawable = getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i = this.mViewWidth;
        float f = (i * 1.0f) / intrinsicWidth;
        this.mInitScale = f;
        this.mMinScale = 1.0f * f;
        this.mMidScale = 2.0f * f;
        this.mMaxScale = 4.0f * f;
        int i2 = (i / 2) - (intrinsicWidth / 2);
        int i3 = this.mViewHeight;
        float f2 = intrinsicHeight;
        this.mMatrix.postTranslate(i2, ((float) i3) > f * f2 ? (i3 / 2) - (intrinsicHeight / 2) : 0);
        Matrix matrix = this.mMatrix;
        float f3 = this.mInitScale;
        float f4 = this.mViewWidth / 2;
        int i4 = this.mViewHeight;
        matrix.postScale(f3, f3, f4, ((float) i4) > f2 * f3 ? i4 / 2 : 0.0f);
        setImageMatrix(this.mMatrix);
        this.mHasInit = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getScale() {
        float[] fArr = new float[9];
        this.mMatrix.getValues(fArr);
        return fArr[0];
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scale = getScale();
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (getDrawable() == null) {
            return true;
        }
        float f = this.mMaxScale;
        if ((scale < f && scaleFactor > 1.0f) || (scale > this.mMinScale && scaleFactor < 1.0f)) {
            float f2 = scale * scaleFactor;
            float f3 = this.mMinScale;
            if (f2 < f3) {
                scaleFactor = f3 / scale;
            } else if (f2 > f) {
                scaleFactor = f / scale;
            }
            this.mMatrix.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            drawableOffsetControl();
            setImageMatrix(this.mMatrix);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[PHI: r14
      0x00a8: PHI (r14v8 float) = (r14v7 float), (r14v10 float) binds: [B:30:0x008e, B:35:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float f;
        if (this.mGestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        this.mScaleGestureDetector.onTouchEvent(motionEvent);
        int pointerCount = motionEvent.getPointerCount();
        float x = 0.0f;
        float y = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            x += motionEvent.getX(i);
            y += motionEvent.getY(i);
        }
        float f2 = pointerCount;
        float f3 = x / f2;
        float f4 = y / f2;
        if (this.mLastPointerCount != pointerCount) {
            this.mLastPointerCount = pointerCount;
            this.mLastScaleX = f3;
            this.mLastScaleY = f4;
            this.mPicCanMove = false;
        }
        RectF matrixRectF = getMatrixRectF();
        float fWidth = matrixRectF.width();
        int action = motionEvent.getAction();
        if (action == 1) {
            this.mLastPointerCount = 0;
            this.mMatrix.postScale(1.00001f, 1.000001f, this.mViewWidth / 2, this.mViewHeight / 2);
            setImageMatrix(this.mMatrix);
        } else if (action == 2) {
            ViewParent parent = getParent();
            if (fWidth > ((double) this.mViewWidth) + 0.01d && (parent instanceof ViewPager)) {
                parent.requestDisallowInterceptTouchEvent(true);
                if (matrixRectF.right == this.mViewWidth || matrixRectF.left == 0.0f) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
            float f5 = f3 - this.mLastScaleX;
            float f6 = f4 - this.mLastScaleY;
            if (!this.mPicCanMove) {
                this.mPicCanMove = isMoveAction(f5, f6);
            } else {
                if (getDrawable() != null) {
                    if (matrixRectF.width() < this.mViewWidth) {
                        f5 = 0.0f;
                    }
                    f = matrixRectF.height() >= ((float) this.mViewHeight) ? f6 : 0.0f;
                }
                this.mMatrix.postTranslate(f5, f);
                drawableOffsetControl();
                setImageMatrix(this.mMatrix);
            }
            this.mLastScaleX = f3;
            this.mLastScaleY = f4;
        } else if (action == 3) {
            this.mLastPointerCount = 0;
            this.mMatrix.postScale(1.00001f, 1.000001f, this.mViewWidth / 2, this.mViewHeight / 2);
            setImageMatrix(this.mMatrix);
        }
        return true;
    }

    private boolean isMoveAction(float f, float f2) {
        return Math.sqrt((double) ((f * f) + (f2 * f2))) > 8.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drawableOffsetControl() {
        float f;
        float f2;
        RectF matrixRectF = getMatrixRectF();
        float fWidth = matrixRectF.width();
        float fHeight = matrixRectF.height();
        int i = this.mViewWidth;
        if (fWidth >= i) {
            f = matrixRectF.left > 0.0f ? -matrixRectF.left : 0.0f;
            float f3 = matrixRectF.right;
            int i2 = this.mViewWidth;
            if (f3 < i2) {
                f = i2 - matrixRectF.right;
            }
        } else {
            f = (fWidth / 2.0f) + ((i / 2) - matrixRectF.right);
        }
        int i3 = this.mViewHeight;
        if (fHeight >= i3) {
            f2 = matrixRectF.top > 0.0f ? -matrixRectF.top : 0.0f;
            float f4 = matrixRectF.bottom;
            int i4 = this.mViewHeight;
            if (f4 < i4) {
                f2 = i4 - matrixRectF.bottom;
            }
        } else {
            f2 = ((i3 / 2) - matrixRectF.bottom) + (fHeight / 2.0f);
        }
        this.mMatrix.postTranslate(f, f2);
    }

    private RectF getMatrixRectF() {
        Matrix matrix = this.mMatrix;
        RectF rectF = new RectF();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    private class AutoScaleRunnable implements Runnable {
        private static final float LARGER = 1.1f;
        private static final float SMALLER = 0.9f;
        private float mScaleValue;
        private float mScaleX;
        private float mScaleY;
        private float mTargetScale;

        AutoScaleRunnable(float f, float f2, float f3) {
            this.mScaleValue = 1.0f;
            this.mTargetScale = f;
            this.mScaleX = f2;
            this.mScaleY = f3;
            this.mScaleValue = ZoomImageView.this.getScale() < this.mTargetScale ? LARGER : SMALLER;
        }

        @Override // java.lang.Runnable
        public void run() {
            ZoomImageView.this.mIsAutoScaling = true;
            Matrix matrix = ZoomImageView.this.mMatrix;
            float f = this.mScaleValue;
            matrix.postScale(f, f, this.mScaleX, this.mScaleY);
            ZoomImageView.this.drawableOffsetControl();
            ZoomImageView zoomImageView = ZoomImageView.this;
            zoomImageView.setImageMatrix(zoomImageView.mMatrix);
            float scale = ZoomImageView.this.getScale();
            float f2 = this.mScaleValue;
            if ((f2 > 1.0f && this.mTargetScale > scale) || (f2 < 1.0f && this.mTargetScale < scale)) {
                ZoomImageView.this.postDelayed(this, 0L);
                return;
            }
            float f3 = this.mTargetScale / scale;
            ZoomImageView.this.mMatrix.postScale(f3, f3, this.mScaleX, this.mScaleY);
            ZoomImageView.this.drawableOffsetControl();
            ZoomImageView zoomImageView2 = ZoomImageView.this;
            zoomImageView2.setImageMatrix(zoomImageView2.mMatrix);
            ZoomImageView.this.mIsAutoScaling = false;
        }
    }
}
