package com.xm.adorcam.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class ScalableImageView extends AppCompatImageView implements GestureDetector.OnGestureListener, View.OnTouchListener, GestureDetector.OnDoubleTapListener {
    private static final String TAG = "ScalableImageView";
    private Matrix currentMatrix;
    private int downX;
    private boolean isOnLeftBorder;
    private boolean isOnRightBorder;
    private int mDownBottom;
    private int mDownLeft;
    private int mDownRight;
    private int mDownTop;
    private float mDownX;
    private float mDownY;
    private ValueAnimator mFlingAnimator;
    private GestureDetector mGestureDetector;
    private float mHeight;
    public boolean mIsScaled;
    float mLargeHeight;
    float mLargeWidth;
    private View.OnClickListener mOnClickListener;
    private float mScaleRate;
    private float mScreenHeight;
    private float mScreenWidth;
    private float mWidth;

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public ScalableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentMatrix = new Matrix();
        this.mIsScaled = false;
        this.isOnRightBorder = false;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        this.mScreenWidth = point.x;
        this.mScreenHeight = point.y;
        setOnTouchListener(this);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        this.mGestureDetector = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.mHeight = bitmap.getHeight();
        float width = bitmap.getWidth();
        this.mWidth = width;
        this.mScaleRate = this.mScreenWidth / width;
        scaleImage();
    }

    public void scaleImage() {
        Matrix matrix = new Matrix();
        float f = this.mScaleRate;
        matrix.postScale(f, f);
        float f2 = this.mScreenHeight - (this.mHeight * this.mScaleRate);
        if (f2 > 0.0f) {
            matrix.postTranslate(0.0f, f2 / 2.0f);
        } else {
            matrix.postTranslate(0.0f, (-f2) / 2.0f);
        }
        matrix.postTranslate((-((this.mWidth * this.mScaleRate) - this.mScreenWidth)) / 2.0f, 0.0f);
        setImageMatrix(matrix);
    }

    public void getImageState() {
        float[] fArr = new float[9];
        getImageMatrix().getValues(fArr);
        ImageState imageState = new ImageState();
        imageState.setLeft(fArr[2]);
        imageState.setTop(fArr[5]);
        imageState.setRight(imageState.getLeft() + (this.mWidth * this.mScaleRate));
        imageState.setBottom(imageState.getTop() + (this.mHeight * this.mScaleRate));
        this.mDownLeft = (int) imageState.getLeft();
        this.mDownTop = (int) imageState.getTop();
        this.mDownBottom = (int) imageState.getBottom();
        Log.d(TAG, "getImageState: " + this.mDownBottom);
        this.mDownRight = (int) imageState.getRight();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.currentMatrix.set(getImageMatrix());
        this.mDownX = motionEvent.getX();
        this.mDownY = motionEvent.getY();
        getImageState();
        ValueAnimator valueAnimator = this.mFlingAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return true;
        }
        this.mFlingAnimator.pause();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        setTranslation(this.currentMatrix, motionEvent2.getX() - this.mDownX, motionEvent2.getY() - this.mDownY);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTranslation(Matrix matrix, float f, float f2) {
        float f3;
        Matrix matrix2 = new Matrix(matrix);
        if (this.mIsScaled) {
            int i = this.mDownLeft;
            if (i + f >= 0.0f) {
                f3 = -i;
                this.isOnLeftBorder = true;
            } else {
                f3 = f;
            }
            int i2 = this.mDownRight;
            float f4 = i2 + f;
            float f5 = this.mScreenWidth;
            if (f4 <= f5) {
                f3 = -(i2 - f5);
                this.isOnRightBorder = true;
            }
            int i3 = this.mDownTop;
            float f6 = ((float) i3) + f2 >= 0.0f ? -i3 : f2;
            int i4 = this.mDownBottom;
            float f7 = i4 + f2;
            float f8 = this.mScreenHeight;
            if (f7 < f8) {
                f6 = -(i4 - f8);
            }
            if (f8 > this.mLargeHeight) {
                f6 = 0.0f;
            }
            if (f3 != 0.0f) {
                this.isOnRightBorder = false;
                this.isOnLeftBorder = false;
            }
            matrix2.postTranslate(f3, f6);
            setImageMatrix(matrix2);
            return;
        }
        float f9 = this.mHeight * this.mScaleRate;
        float f10 = this.mScreenHeight;
        if (f9 > f10) {
            int i5 = this.mDownTop;
            float f11 = ((float) i5) + f2 >= 0.0f ? -i5 : f2;
            int i6 = this.mDownBottom;
            if (f2 + i6 < f10) {
                f11 = f10 - i6;
            }
            matrix2.postTranslate(0.0f, f11);
            setImageMatrix(matrix2);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, final float f, final float f2) {
        new ValueAnimator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(80.0f);
        this.mFlingAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        this.mFlingAnimator.setDuration(400L);
        this.mFlingAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xm.adorcam.views.ScalableImageView.1
            float dx = 0.0f;
            float dy = 0.0f;
            Matrix oldMatrix;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (this.oldMatrix == null) {
                    ScalableImageView.this.getImageState();
                    this.oldMatrix = new Matrix(ScalableImageView.this.getImageMatrix());
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 100.0f;
                float f3 = this.dx + (f / fFloatValue);
                this.dx = f3;
                float f4 = this.dy + (f2 / fFloatValue);
                this.dy = f4;
                ScalableImageView.this.setTranslation(this.oldMatrix, f3, f4);
            }
        });
        this.mFlingAnimator.start();
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        MotionEvent.obtain(motionEvent).setLocation(motionEvent.getRawX(), motionEvent.getRawY());
        return this.mGestureDetector.onTouchEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        View.OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener == null) {
            return false;
        }
        onClickListener.onClick(this);
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        float f = this.mWidth;
        float f2 = this.mScaleRate;
        this.mLargeWidth = f * f2 * 2.0f;
        this.mLargeHeight = this.mHeight * f2 * 2.0f;
        if (this.mIsScaled) {
            this.mScaleRate = f2 / 2.0f;
            scaleImage();
            this.mIsScaled = false;
        } else {
            this.mScaleRate = f2 * 2.0f;
            scaleImage();
            this.mIsScaled = true;
        }
        return true;
    }

    public boolean needMotionEvent(MotionEvent motionEvent) {
        if (!isScaled()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.downX = (int) motionEvent.getX();
            return false;
        }
        int x = (int) (this.downX - motionEvent.getX());
        if (x >= 0 || !isOnLeftBorder()) {
            return x <= 0 || !isOnRightBorder();
        }
        return false;
    }

    public boolean isScaled() {
        return this.mIsScaled;
    }

    public void setOnSingleTapListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    public boolean isOnLeftBorder() {
        return this.isOnLeftBorder;
    }

    public boolean isOnRightBorder() {
        return this.isOnRightBorder;
    }

    class ImageState {
        private float bottom;
        private float left;
        private float right;
        private float top;

        ImageState() {
        }

        public float getLeft() {
            return this.left;
        }

        public void setLeft(float f) {
            this.left = f;
        }

        public float getTop() {
            return this.top;
        }

        public void setTop(float f) {
            this.top = f;
        }

        public float getRight() {
            return this.right;
        }

        public void setRight(float f) {
            this.right = f;
        }

        public float getBottom() {
            return this.bottom;
        }

        public void setBottom(float f) {
            this.bottom = f;
        }
    }
}
