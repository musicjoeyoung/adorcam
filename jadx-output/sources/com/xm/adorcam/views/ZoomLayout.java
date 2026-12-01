package com.xm.adorcam.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import com.xm.adorcam.listener.OnShakingListener;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomLayout extends FrameLayout implements ScaleGestureDetector.OnScaleGestureListener {
    private static final float MAX_ZOOM = 4.0f;
    private static final float MIN_ZOOM = 1.0f;
    private static final String TAG = "ZoomLayout";
    private float dx;
    private float dy;
    ScalableImageView imageView;
    boolean isDblclick;
    private boolean isLongShaking;
    private float lastScaleFactor;
    private Handler mHandler;
    OnShakingListener mOnShakingListener;
    private Runnable mRunnable;
    private Mode mode;
    private int motion;
    private float prevDx;
    private float prevDy;
    private float scale;
    private float startX;
    private float startY;
    private long time;
    ZoomListener zoomListener;

    private enum Mode {
        NONE,
        DRAG,
        ZOOM,
        SHAKING
    }

    public interface ZoomListener {
        void onDown();
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    public void setImageView(ScalableImageView scalableImageView) {
        this.imageView = scalableImageView;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ScalableImageView scalableImageView = this.imageView;
        if (scalableImageView == null || !scalableImageView.needMotionEvent(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.xm.adorcam.views.ZoomLayout$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ZoomLayout.this.mode == Mode.SHAKING && ZoomLayout.this.mOnShakingListener != null) {
                ZoomLayout.this.isLongShaking = true;
                ZoomLayout.this.onShaking();
                ZoomLayout.this.mHandler.postDelayed(new Runnable() { // from class: com.xm.adorcam.views.ZoomLayout$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.run();
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onShaking() {
        if (this.mOnShakingListener == null) {
            return;
        }
        if (Math.abs(this.dx) > Math.abs(this.dy)) {
            if (Math.abs(this.dx) >= ScreenUtil.dp2px(getContext(), 50.0f)) {
                if (this.dx > 0.0f) {
                    this.mOnShakingListener.onShaking(this.isLongShaking ? 7 : 3);
                    return;
                } else {
                    this.mOnShakingListener.onShaking(this.isLongShaking ? 5 : 1);
                    return;
                }
            }
            return;
        }
        if (Math.abs(this.dy) > ScreenUtil.dp2px(getContext(), 50.0f)) {
            if (this.dy > 0.0f) {
                this.mOnShakingListener.onShaking(this.isLongShaking ? 6 : 2);
            } else {
                this.mOnShakingListener.onShaking(this.isLongShaking ? 8 : 4);
            }
        }
    }

    public ZoomLayout(Context context) {
        super(context);
        this.mode = Mode.NONE;
        this.scale = 1.0f;
        this.lastScaleFactor = 0.0f;
        this.startX = 0.0f;
        this.startY = 0.0f;
        this.dx = 0.0f;
        this.dy = 0.0f;
        this.prevDx = 0.0f;
        this.prevDy = 0.0f;
        this.mHandler = new Handler();
        this.mRunnable = new AnonymousClass1();
        this.time = 0L;
        this.motion = 0;
        this.isDblclick = false;
        init(context);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public ZoomLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mode = Mode.NONE;
        this.scale = 1.0f;
        this.lastScaleFactor = 0.0f;
        this.startX = 0.0f;
        this.startY = 0.0f;
        this.dx = 0.0f;
        this.dy = 0.0f;
        this.prevDx = 0.0f;
        this.prevDy = 0.0f;
        this.mHandler = new Handler();
        this.mRunnable = new AnonymousClass1();
        this.time = 0L;
        this.motion = 0;
        this.isDblclick = false;
        init(context);
    }

    public ZoomLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mode = Mode.NONE;
        this.scale = 1.0f;
        this.lastScaleFactor = 0.0f;
        this.startX = 0.0f;
        this.startY = 0.0f;
        this.dx = 0.0f;
        this.dy = 0.0f;
        this.prevDx = 0.0f;
        this.prevDy = 0.0f;
        this.mHandler = new Handler();
        this.mRunnable = new AnonymousClass1();
        this.time = 0L;
        this.motion = 0;
        this.isDblclick = false;
        init(context);
    }

    private void init(Context context) {
        final ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, this);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.xm.adorcam.views.ZoomLayout.2
            /* JADX WARN: Code duplicated, block: B:22:0x0087  */
            /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
            /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
            /* JADX WARN: Code duplicated, block: B:39:0x010a  */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    AppLog.log(ZoomLayout.TAG, "DOWN");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - ZoomLayout.this.time < 200) {
                        ZoomLayout.this.isDblclick = true;
                    }
                    ZoomLayout.this.time = jCurrentTimeMillis;
                    ZoomLayout.this.mHandler.removeCallbacks(ZoomLayout.this.mRunnable);
                    if (ZoomLayout.this.scale > 1.0f) {
                        ZoomLayout.this.mode = Mode.DRAG;
                        ZoomLayout.this.startX = motionEvent.getX() - ZoomLayout.this.prevDx;
                        ZoomLayout.this.startY = motionEvent.getY() - ZoomLayout.this.prevDy;
                    } else {
                        ZoomLayout.this.isLongShaking = false;
                        ZoomLayout.this.mode = Mode.SHAKING;
                        ZoomLayout.this.startX = motionEvent.getX();
                        ZoomLayout.this.startY = motionEvent.getY();
                        ZoomLayout.this.dx = 0.0f;
                        ZoomLayout.this.dy = 0.0f;
                        ZoomLayout.this.mHandler.postDelayed(ZoomLayout.this.mRunnable, 500L);
                    }
                } else if (action == 1) {
                    AppLog.log("========== up ");
                    ZoomLayout.this.mHandler.removeCallbacks(ZoomLayout.this.mRunnable);
                    if (ZoomLayout.this.mode == Mode.SHAKING) {
                        if (ZoomLayout.this.isLongShaking) {
                            if (ZoomLayout.this.mOnShakingListener != null) {
                                ZoomLayout.this.mOnShakingListener.onShakingStop();
                            }
                        } else {
                            ZoomLayout.this.onShaking();
                        }
                    }
                    ZoomLayout.this.mode = Mode.NONE;
                    ZoomLayout zoomLayout = ZoomLayout.this;
                    zoomLayout.prevDx = zoomLayout.dx;
                    ZoomLayout zoomLayout2 = ZoomLayout.this;
                    zoomLayout2.prevDy = zoomLayout2.dy;
                    if (System.currentTimeMillis() - ZoomLayout.this.time < 150 && ZoomLayout.this.motion < 6 && ZoomLayout.this.zoomListener != null) {
                        ZoomLayout.this.zoomListener.onDown();
                    }
                    ZoomLayout.this.motion = 0;
                    if (ZoomLayout.this.isDblclick) {
                        ZoomLayout.this.isDblclick = false;
                        ZoomLayout.this.toRecoverAnimation();
                    }
                } else if (action != 2) {
                    if (action == 3) {
                        AppLog.log("========== up ");
                        ZoomLayout.this.mHandler.removeCallbacks(ZoomLayout.this.mRunnable);
                        if (ZoomLayout.this.mode == Mode.SHAKING) {
                            if (ZoomLayout.this.isLongShaking) {
                                if (ZoomLayout.this.mOnShakingListener != null) {
                                    ZoomLayout.this.mOnShakingListener.onShakingStop();
                                }
                            } else {
                                ZoomLayout.this.onShaking();
                            }
                        }
                        ZoomLayout.this.mode = Mode.NONE;
                        ZoomLayout zoomLayout3 = ZoomLayout.this;
                        zoomLayout3.prevDx = zoomLayout3.dx;
                        ZoomLayout zoomLayout4 = ZoomLayout.this;
                        zoomLayout4.prevDy = zoomLayout4.dy;
                        if (System.currentTimeMillis() - ZoomLayout.this.time < 150) {
                            ZoomLayout.this.zoomListener.onDown();
                        }
                        ZoomLayout.this.motion = 0;
                        if (ZoomLayout.this.isDblclick) {
                            ZoomLayout.this.isDblclick = false;
                            ZoomLayout.this.toRecoverAnimation();
                        }
                    } else if (action == 5) {
                        ZoomLayout.this.mode = Mode.ZOOM;
                    } else if (action == 6) {
                        ZoomLayout.this.mode = Mode.NONE;
                    }
                } else if (ZoomLayout.this.mode == Mode.DRAG) {
                    ZoomLayout.this.dx = motionEvent.getX() - ZoomLayout.this.startX;
                    ZoomLayout.this.dy = motionEvent.getY() - ZoomLayout.this.startY;
                } else if (ZoomLayout.this.mode == Mode.SHAKING) {
                    ZoomLayout.this.dx = motionEvent.getX() - ZoomLayout.this.startX;
                    ZoomLayout.this.dy = motionEvent.getY() - ZoomLayout.this.startY;
                }
                scaleGestureDetector.onTouchEvent(motionEvent);
                if ((ZoomLayout.this.mode == Mode.DRAG && ZoomLayout.this.scale >= 1.0f) || ZoomLayout.this.mode == Mode.ZOOM) {
                    ZoomLayout.this.getParent().requestDisallowInterceptTouchEvent(true);
                    float width = ZoomLayout.this.child().getWidth() * (ZoomLayout.this.scale - 1.0f);
                    float height = ZoomLayout.this.child().getHeight() * (ZoomLayout.this.scale - 1.0f);
                    ZoomLayout zoomLayout5 = ZoomLayout.this;
                    zoomLayout5.dx = Math.min(Math.max(zoomLayout5.dx, -width), 0.0f);
                    ZoomLayout zoomLayout6 = ZoomLayout.this;
                    zoomLayout6.dy = Math.min(Math.max(zoomLayout6.dy, -height), 0.0f);
                    ZoomLayout.this.motion++;
                    ZoomLayout.this.applyScaleAndTranslation();
                }
                return true;
            }
        });
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (this.lastScaleFactor == 0.0f || Math.signum(scaleFactor) == Math.signum(this.lastScaleFactor)) {
            float f = this.scale;
            float f2 = f * scaleFactor;
            this.scale = f2;
            float fMax = Math.max(1.0f, Math.min(f2, MAX_ZOOM));
            this.scale = fMax;
            this.lastScaleFactor = scaleFactor;
            float f3 = fMax / f;
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float f4 = this.dx;
            float f5 = f3 - 1.0f;
            this.dx = f4 + ((f4 - focusX) * f5);
            float f6 = this.dy;
            this.dy = f6 + ((f6 - focusY) * f5);
            return true;
        }
        this.lastScaleFactor = 0.0f;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        Log.i(TAG, "onScaleEnd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyScaleAndTranslation() {
        applyScaleAndTranslation(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyScaleAndTranslation(boolean z) {
        float f = this.scale;
        if (f < 0.0f || f > 102400.0f) {
            return;
        }
        child().setScaleX(this.scale);
        child().setScaleY(this.scale);
        child().setPivotX(0.0f);
        child().setPivotY(0.0f);
        child().setTranslationX(this.dx);
        child().setTranslationY(this.dy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View child() {
        return getChildAt(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toRecoverAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        final float f = this.scale;
        final float f2 = f - 1.0f;
        final float f3 = this.dy;
        final float f4 = this.dx;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xm.adorcam.views.ZoomLayout.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ZoomLayout.this.scale = f - (f2 * animatedFraction);
                float f5 = 1.0f - animatedFraction;
                ZoomLayout.this.dy = f3 * f5;
                ZoomLayout.this.dx = f4 * f5;
                ZoomLayout.this.applyScaleAndTranslation(true);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public void setZoomListener(ZoomListener zoomListener) {
        this.zoomListener = zoomListener;
    }

    public void setOnShakingListener(OnShakingListener onShakingListener) {
        this.mOnShakingListener = onShakingListener;
        this.mHandler.removeCallbacks(this.mRunnable);
    }
}
