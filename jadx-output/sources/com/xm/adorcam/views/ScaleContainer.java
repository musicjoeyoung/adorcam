package com.xm.adorcam.views;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleContainer extends FrameLayout {
    private final float SCALE_MAX;
    private final float SCALE_MIN;
    private boolean isScale;
    private float mDistanceX;
    private float mDistanceY;
    private GestureDetector mGestureDetector;
    private Rect mRect;
    private float mScaleFactor;
    private ScaleGestureDetector mScaleGestureDetector;

    public ScaleContainer(Context context) {
        this(context, null);
    }

    public ScaleContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScaleContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.SCALE_MIN = 1.0f;
        this.SCALE_MAX = 4.0f;
        this.mScaleFactor = 1.0f;
        this.mRect = new Rect();
        this.mScaleGestureDetector = new ScaleGestureDetector(context, new OnScaleGestureListeners());
        this.mGestureDetector = new GestureDetector(context, new OnGestureListeners());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2 || this.mScaleFactor > 1.0f) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        if (motionEvent.getPointerCount() == 1 && !this.isScale) {
            this.mGestureDetector.onTouchEvent(motionEvent);
        } else if (motionEvent.getPointerCount() >= 2 || this.isScale) {
            this.isScale = motionEvent.getAction() != 1;
            this.mScaleGestureDetector.onTouchEvent(motionEvent);
        }
        return true;
    }

    private class OnScaleGestureListeners extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        private OnScaleGestureListeners() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            super.onScaleEnd(scaleGestureDetector);
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            ScaleContainer.this.mScaleFactor *= scaleGestureDetector.getScaleFactor();
            ScaleContainer scaleContainer = ScaleContainer.this;
            float f = 1.0f;
            if (scaleContainer.mScaleFactor >= 1.0f) {
                f = 4.0f;
                if (ScaleContainer.this.mScaleFactor <= 4.0f) {
                    f = ScaleContainer.this.mScaleFactor;
                }
            }
            scaleContainer.mScaleFactor = f;
            ScaleContainer.this.applyScaleChildView();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyScaleChildView() {
        if (getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            childAt.setScaleX(this.mScaleFactor);
            childAt.setScaleY(this.mScaleFactor);
            applyScaleChildView(childAt);
        }
    }

    private void applyScaleChildView(View view) {
        if (this.mScaleFactor <= 1.0f) {
            this.mDistanceX = 0.0f;
            this.mDistanceY = 0.0f;
            view.setTranslationX(0.0f);
            view.setTranslationY(this.mDistanceY);
            return;
        }
        view.getHitRect(this.mRect);
        float width = getWidth();
        float height = getHeight();
        float f = (this.mRect.right - this.mRect.left) - width;
        float f2 = (this.mRect.bottom - this.mRect.top) - height;
        if (f > 0.0f) {
            if (this.mRect.left >= 0) {
                view.setTranslationX(view.getTranslationX() - this.mRect.left);
                this.mDistanceX -= f / 2.0f;
            } else if (this.mRect.right <= width) {
                view.setTranslationX((view.getTranslationX() + width) - this.mRect.right);
                this.mDistanceX += f / 2.0f;
            }
        }
        if (f2 > 0.0f) {
            if (this.mRect.top >= 0) {
                view.setTranslationY(view.getTranslationY() - this.mRect.top);
                this.mDistanceY -= f2 / 2.0f;
            } else if (this.mRect.bottom <= height) {
                view.setTranslationY((view.getTranslationY() + height) - this.mRect.bottom);
                this.mDistanceY += f / 2.0f;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyScrollChildView(float f, float f2) {
        if (getChildCount() <= 0) {
            return;
        }
        float f3 = -f;
        float f4 = -f2;
        for (int i = 0; i < getChildCount(); i++) {
            applyScrollChildView(getChildAt(i), f3, f4);
        }
    }

    private void applyScrollChildView(View view, float f, float f2) {
        view.getHitRect(this.mRect);
        float f3 = this.mRect.right - this.mRect.left;
        float f4 = this.mRect.bottom - this.mRect.top;
        float width = (f3 - getWidth()) / 2.0f;
        float height = (f4 - getHeight()) / 2.0f;
        if (width > 0.0f) {
            float f5 = this.mDistanceX + f;
            this.mDistanceX = f5;
            if (f < 0.0f) {
                float f6 = -width;
                if (f5 <= f6) {
                    this.mDistanceX = f6;
                }
            } else if (f5 >= width) {
                this.mDistanceX = width;
            }
            view.setTranslationX(this.mDistanceX);
        }
        if (height > 0.0f) {
            float f7 = this.mDistanceY + f2;
            this.mDistanceY = f7;
            if (f2 < 0.0f) {
                float f8 = -height;
                if (f7 <= f8) {
                    this.mDistanceY = f8;
                }
            } else if (f7 >= height) {
                this.mDistanceY = height;
            }
            view.setTranslationY(this.mDistanceY);
        }
    }

    private class OnGestureListeners extends GestureDetector.SimpleOnGestureListener {
        private OnGestureListeners() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ScaleContainer.this.applyScrollChildView(f, f2);
            return true;
        }
    }
}
