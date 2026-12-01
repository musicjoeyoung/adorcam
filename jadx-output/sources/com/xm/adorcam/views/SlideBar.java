package com.xm.adorcam.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import com.xm.adorcam.R;

/* JADX INFO: loaded from: classes2.dex */
public class SlideBar extends View {
    private static final String TAG = "SlideBar";
    private int mActivePointerId;
    private float mAnimStep;
    private int mChoose;
    private final float mDensity;
    private float mHalfHeight;
    private float mHalfWidth;
    private float mInitialDownY;
    private boolean mIsBeingDragged;
    private RectF mIsDownRect;
    private float mLetterHeight;
    private String[] mLetters;
    private OnTouchingLetterChangedListener mOnTouchingLetterChangedListener;
    private Paint mPaint;
    private boolean mStartEndAnim;
    private int mTouchSlop;
    private float mY;

    public interface OnTouchingLetterChangedListener {
        void onTouchingLetterChanged(String str, int i);
    }

    public SlideBar(Context context) {
        this(context, null);
    }

    public SlideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLetters = null;
        this.mChoose = -1;
        this.mActivePointerId = -1;
        this.mIsDownRect = new RectF();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mPaint.setColor(-7829368);
        this.mLetters = context.getResources().getStringArray(R.array.letter_list);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mDensity = getContext().getResources().getDisplayMetrics().density;
        setPadding(0, 0, 0, dip2px(20));
    }

    public void setOnTouchingLetterChangedListener(OnTouchingLetterChangedListener onTouchingLetterChangedListener) {
        this.mOnTouchingLetterChangedListener = onTouchingLetterChangedListener;
    }

    private int getLettersSize() {
        return this.mLetters.length;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            this.mActivePointerId = pointerId;
            this.mIsBeingDragged = false;
            float motionEventY = getMotionEventY(motionEvent, pointerId);
            if (motionEventY == -1.0f || !this.mIsDownRect.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            this.mInitialDownY = motionEventY;
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.mActivePointerId;
                    if (i == -1) {
                        return false;
                    }
                    float motionEventY2 = getMotionEventY(motionEvent, i);
                    if (motionEventY2 == -1.0f) {
                        return false;
                    }
                    if (Math.abs(motionEventY2 - this.mInitialDownY) > this.mTouchSlop && !this.mIsBeingDragged) {
                        this.mIsBeingDragged = true;
                    }
                    try {
                        if (this.mIsBeingDragged) {
                            this.mY = motionEventY2;
                            float paddingTop = (motionEventY2 - getPaddingTop()) - (this.mLetterHeight / 1.64f);
                            float f = paddingTop / this.mHalfHeight;
                            String[] strArr = this.mLetters;
                            int length = (int) (f * strArr.length);
                            if (this.mChoose != length) {
                                if (length >= 0 && length < strArr.length) {
                                    this.mChoose = length;
                                }
                                this.mOnTouchingLetterChangedListener.onTouchingLetterChanged(strArr[this.mChoose], (int) paddingTop);
                            }
                            invalidate();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        onSecondaryPointerUp(motionEvent);
                    }
                }
            }
            OnTouchingLetterChangedListener onTouchingLetterChangedListener = this.mOnTouchingLetterChangedListener;
            if (onTouchingLetterChangedListener != null) {
                if (this.mIsBeingDragged) {
                    onTouchingLetterChangedListener.onTouchingLetterChanged(this.mLetters[this.mChoose], 0);
                } else {
                    float y = (motionEvent.getY() - getPaddingTop()) / this.mHalfHeight;
                    String[] strArr2 = this.mLetters;
                    int length2 = (int) (y * strArr2.length);
                    if (length2 >= 0 && length2 < strArr2.length) {
                        this.mOnTouchingLetterChangedListener.onTouchingLetterChanged(strArr2[length2], 0);
                    }
                }
            }
            this.mStartEndAnim = this.mIsBeingDragged;
            this.mIsBeingDragged = false;
            this.mActivePointerId = -1;
            this.mChoose = -1;
            this.mAnimStep = 0.0f;
            invalidate();
            return false;
        }
        return true;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mHalfWidth = i - dip2px(16);
        this.mHalfHeight = (i2 - getPaddingTop()) - getPaddingBottom();
        float lettersSize = getLettersSize();
        float f = this.mHalfHeight;
        this.mLetterHeight = f / lettersSize;
        this.mPaint.setTextSize((int) ((f * 0.7f) / lettersSize));
        this.mIsDownRect.set(i - dip2px(32), 0.0f, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        int i = 0;
        while (true) {
            float f3 = 0.0f;
            if (i >= getLettersSize()) {
                break;
            }
            int i2 = i + 1;
            float paddingTop = (this.mLetterHeight * i2) + getPaddingTop();
            if (this.mChoose != i || i == 0 || i == getLettersSize() - 1) {
                float fAbs = Math.abs(((this.mY - paddingTop) / this.mHalfHeight) * 7.0f);
                float fMax = Math.max(1.0f, 2.2f - fAbs);
                if (this.mStartEndAnim && fMax != 1.0f) {
                    fMax -= this.mAnimStep;
                    if (fMax <= 1.0f) {
                        fMax = 1.0f;
                    }
                } else if (!this.mIsBeingDragged) {
                    fMax = 1.0f;
                }
                float f4 = 50.0f * fAbs;
                f3 = fAbs * 100.0f;
                float f5 = fMax;
                f = (paddingTop < this.mY ? 1 : -1) * f4;
                f2 = f5;
            } else {
                f2 = 2.16f;
                f = 0.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, (this.mHalfWidth * 1.2f) + f3, f + paddingTop);
            if (f2 == 1.0f) {
                this.mPaint.setAlpha(255);
                this.mPaint.setTypeface(Typeface.DEFAULT);
            } else {
                this.mPaint.setAlpha(this.mChoose != i ? (int) ((1.0d - Math.min(0.9d, f2 - 1.0f)) * 255.0d) : 255);
                this.mPaint.setTypeface(Typeface.DEFAULT_BOLD);
            }
            canvas.drawText(this.mLetters[i], this.mHalfWidth, paddingTop, this.mPaint);
            canvas.restore();
            i = i2;
        }
        if (this.mChoose == -1 && this.mStartEndAnim) {
            float f6 = this.mAnimStep;
            if (f6 <= 0.6f) {
                this.mAnimStep = f6 + 0.6f;
                postInvalidateDelayed(25L);
                return;
            }
        }
        this.mAnimStep = 0.0f;
        this.mStartEndAnim = false;
    }

    private int dip2px(int i) {
        return (int) ((i * this.mDensity) + 0.5f);
    }

    private float getMotionEventY(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return MotionEventCompat.getY(motionEvent, iFindPointerIndex);
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.mActivePointerId) {
            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex == 0 ? 1 : 0);
        }
    }
}
