package com.xm.adorcam.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomSurfaceView extends SurfaceView implements SurfaceHolder.Callback, View.OnTouchListener {
    private static final int DRAG = 1;
    private static final float FLOAT_TYPE = 1.0f;
    private static final float MAX_ZOOM_SCALE = 4.0f;
    private static final float MIN_ZOOM_SCALE = 1.0f;
    private static final int NONE = 0;
    private static final int ZOOM = 2;
    private Bitmap mBitmap;
    private int mCenterX;
    private int mCenterY;
    private float mCurrentMaxScale;
    private float mCurrentScale;
    int mImageHeight;
    int mImageWidth;
    private Rect mRectDes;
    private Rect mRectSrc;
    private float mStartDistance;
    private PointF mStartPoint;
    private int mStatus;
    private SurfaceHolder mSurHolder;
    int mSurfaceHeight;
    int mSurfaceWidth;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public ZoomSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mStatus = 0;
        this.mCurrentMaxScale = MAX_ZOOM_SCALE;
        this.mCurrentScale = 1.0f;
        this.mRectSrc = new Rect();
        this.mRectDes = new Rect();
        this.mStartPoint = new PointF();
        this.mStartDistance = 0.0f;
        this.mSurHolder = null;
        SurfaceHolder holder = getHolder();
        this.mSurHolder = holder;
        holder.addCallback(this);
        setOnTouchListener(this);
    }

    private void init() {
        this.mCurrentMaxScale = Math.max(1.0f, Math.min((this.mImageHeight * 1.0f) / this.mSurfaceHeight, (this.mImageWidth * 1.0f) / this.mSurfaceWidth) * MAX_ZOOM_SCALE);
        this.mCurrentScale = 1.0f;
        this.mCenterX = this.mImageWidth / 2;
        this.mCenterY = this.mImageHeight / 2;
        calcRect();
    }

    private void adjustCenter() {
        int i = this.mRectSrc.right - this.mRectSrc.left;
        int i2 = this.mRectSrc.bottom - this.mRectSrc.top;
        int i3 = this.mCenterX;
        int i4 = i / 2;
        if (i3 - i4 < 0) {
            this.mCenterX = i4;
            this.mRectSrc.left = 0;
            this.mRectSrc.right = i;
        } else {
            int i5 = i3 + i4;
            int i6 = this.mImageWidth;
            if (i5 >= i6) {
                this.mCenterX = i6 - i4;
                this.mRectSrc.right = i6;
                Rect rect = this.mRectSrc;
                rect.left = rect.right - i;
            } else {
                this.mRectSrc.left = i3 - i4;
                Rect rect2 = this.mRectSrc;
                rect2.right = rect2.left + i;
            }
        }
        int i7 = this.mCenterY;
        int i8 = i2 / 2;
        if (i7 - i8 < 0) {
            this.mCenterY = i8;
            this.mRectSrc.top = 0;
            this.mRectSrc.bottom = i2;
            return;
        }
        int i9 = i7 + i8;
        int i10 = this.mImageHeight;
        if (i9 >= i10) {
            this.mCenterY = i10 - i8;
            this.mRectSrc.bottom = i10;
            Rect rect3 = this.mRectSrc;
            rect3.top = rect3.bottom - i2;
            return;
        }
        this.mRectSrc.top = i7 - i8;
        Rect rect4 = this.mRectSrc;
        rect4.bottom = rect4.top + i2;
    }

    private void calcRect() {
        int iMin;
        int i;
        int i2;
        float f = (this.mImageWidth * 1.0f) / this.mImageHeight;
        int i3 = this.mSurfaceWidth;
        int iMin2 = this.mSurfaceHeight;
        if (f < (i3 * 1.0f) / iMin2) {
            iMin = (int) (iMin2 * f);
        } else {
            iMin2 = (int) (i3 / f);
            iMin = i3;
        }
        float f2 = this.mCurrentScale;
        if (f2 > 1.0f) {
            iMin = Math.min(i3, (int) (iMin * f2));
            iMin2 = Math.min(this.mSurfaceHeight, (int) (iMin2 * this.mCurrentScale));
        } else {
            this.mCurrentScale = 1.0f;
        }
        this.mRectDes.left = (this.mSurfaceWidth - iMin) / 2;
        this.mRectDes.top = (this.mSurfaceHeight - iMin2) / 2;
        Rect rect = this.mRectDes;
        rect.right = rect.left + iMin;
        Rect rect2 = this.mRectDes;
        rect2.bottom = rect2.top + iMin2;
        float f3 = (iMin * 1.0f) / iMin2;
        if (f3 > f) {
            i2 = (int) (this.mImageHeight / this.mCurrentScale);
            i = (int) (i2 * f3);
        } else {
            i = (int) (this.mImageWidth / this.mCurrentScale);
            i2 = (int) (i / f3);
        }
        this.mRectSrc.left = this.mCenterX - (i / 2);
        this.mRectSrc.top = this.mCenterY - (i2 / 2);
        Rect rect3 = this.mRectSrc;
        rect3.right = rect3.left + i;
        Rect rect4 = this.mRectSrc;
        rect4.bottom = rect4.top + i2;
    }

    public void setMaxZoom(float f) {
        this.mCurrentMaxScale = f;
    }

    public void setBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        synchronized (ZoomSurfaceView.class) {
            this.mBitmap = bitmap;
            if (this.mImageHeight != bitmap.getHeight() || this.mImageWidth != this.mBitmap.getWidth()) {
                this.mImageHeight = this.mBitmap.getHeight();
                this.mImageWidth = this.mBitmap.getWidth();
                init();
            }
            showBitmap();
        }
    }

    private void showBitmap() {
        synchronized (ZoomSurfaceView.class) {
            Canvas canvasLockCanvas = getHolder().lockCanvas();
            if (canvasLockCanvas != null && this.mBitmap != null) {
                canvasLockCanvas.drawColor(-7829368);
                canvasLockCanvas.drawBitmap(this.mBitmap, this.mRectSrc, this.mRectDes, (Paint) null);
                getHolder().unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    private void dragAction(MotionEvent motionEvent) {
        synchronized (ZoomSurfaceView.class) {
            PointF pointF = new PointF();
            pointF.set(motionEvent.getX(), motionEvent.getY());
            int i = ((int) pointF.x) - ((int) this.mStartPoint.x);
            int i2 = ((int) pointF.y) - ((int) this.mStartPoint.y);
            this.mStartPoint = pointF;
            this.mCenterX -= i;
            this.mCenterY -= i2;
            adjustCenter();
            showBitmap();
        }
    }

    private void zoomAcition(MotionEvent motionEvent) {
        synchronized (ZoomSurfaceView.class) {
            float fSpacing = spacing(motionEvent);
            float f = fSpacing / this.mStartDistance;
            this.mStartDistance = fSpacing;
            float f2 = this.mCurrentScale * f;
            this.mCurrentScale = f2;
            this.mCurrentScale = Math.max(1.0f, Math.min(f2, this.mCurrentMaxScale));
            calcRect();
            adjustCenter();
            showBitmap();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mStartPoint.set(motionEvent.getX(), motionEvent.getY());
            this.mStatus = 1;
        } else if (action == 1) {
            this.mStatus = 0;
        } else if (action != 2) {
            if (action == 5) {
                float fSpacing = spacing(motionEvent);
                if (fSpacing > 10.0f) {
                    this.mStatus = 2;
                    this.mStartDistance = fSpacing;
                }
            } else if (action == 6) {
                this.mStatus = 0;
            }
        } else if (this.mStatus == 1) {
            dragAction(motionEvent);
        } else {
            if (motionEvent.getPointerCount() == 1) {
                return true;
            }
            zoomAcition(motionEvent);
        }
        return true;
    }

    private float spacing(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        synchronized (ZoomSurfaceView.class) {
            this.mRectDes.set(0, 0, i2, i3);
            this.mSurfaceHeight = i3;
            this.mSurfaceWidth = i2;
            init();
            if (this.mBitmap != null) {
                showBitmap();
            }
        }
    }
}
