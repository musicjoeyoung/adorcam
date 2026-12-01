package com.flod.loadingbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.flod.drawabletextview.DrawableTextView;

/* JADX INFO: loaded from: classes.dex */
public class LoadingButton extends DrawableTextView {
    private int curStatus;
    private boolean disableClickOnLoading;
    private boolean enableShrink;
    private boolean isCancel;
    private boolean isFail;
    private boolean isSizeChanging;
    private int mDrawablePaddingSaved;
    private Drawable[] mDrawablesSaved;
    private boolean mEnableTextInCenterSaved;
    private EndDrawable mEndDrawable;
    private CircularProgressDrawable mLoadingDrawable;
    private int mLoadingPosition;
    private int mLoadingSize;
    private OnLoadingListener mOnLoadingListener;
    private int[] mRootViewSizeSaved;
    private ValueAnimator mShrinkAnimator;
    private int mShrinkDuration;
    private CharSequence mTextSaved;
    private boolean nextShrinkReverse;
    private boolean restoreTextWhenEnd;

    public interface OnLoadingListener {
        void onCanceled();

        void onCompleted();

        void onEndDrawableAppear(boolean z, EndDrawable endDrawable);

        void onEndDrawableAppearDone(boolean z);

        void onFailed();

        void onLoadingStart();

        void onLoadingStop();

        void onRestoring();

        void onShrinking();
    }

    public static class OnLoadingListenerAdapter implements OnLoadingListener {
        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onCanceled() {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onCompleted() {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onEndDrawableAppear(boolean z, EndDrawable endDrawable) {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onEndDrawableAppearDone(boolean z) {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onFailed() {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onLoadingStart() {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onLoadingStop() {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onRestoring() {
        }

        @Override // com.flod.loadingbutton.LoadingButton.OnLoadingListener
        public void onShrinking() {
        }
    }

    interface STATUS {
        public static final int END_DRAWABLE_SHOWING = 3;
        public static final int IDE = 0;
        public static final int LOADING = 2;
        public static final int RESTORING = 4;
        public static final int SHRINKING = 1;
    }

    public LoadingButton(Context context) {
        super(context);
        this.curStatus = 0;
        this.mRootViewSizeSaved = new int[]{0, 0};
        init(context, null);
    }

    public LoadingButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.curStatus = 0;
        this.mRootViewSizeSaved = new int[]{0, 0};
        init(context, attributeSet);
    }

    public LoadingButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.curStatus = 0;
        this.mRootViewSizeSaved = new int[]{0, 0};
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LoadingButton);
        this.enableShrink = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LoadingButton_enableShrink, true);
        this.disableClickOnLoading = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LoadingButton_disableClickOnLoading, true);
        this.restoreTextWhenEnd = typedArrayObtainStyledAttributes.getBoolean(R.styleable.LoadingButton_restoreTextWhenEnd, true);
        this.mShrinkDuration = typedArrayObtainStyledAttributes.getInt(R.styleable.LoadingButton_shrinkDuration, 450);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.LoadingButton_loadingEndDrawableSize, (int) (this.enableShrink ? getTextSize() * 2.0f : getTextSize()));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.LoadingButton_loadingDrawableColor, getTextColors().getDefaultColor());
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.LoadingButton_loadingDrawablePosition, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LoadingButton_endCompleteDrawable, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LoadingButton_endFailDrawable, -1);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.LoadingButton_endDrawableAppearTime, 300);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.LoadingButton_endDrawableDuration, 900);
        typedArrayObtainStyledAttributes.recycle();
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(context);
        this.mLoadingDrawable = circularProgressDrawable;
        circularProgressDrawable.setColorSchemeColors(color);
        this.mLoadingDrawable.setStrokeWidth(dimensionPixelSize * 0.14f);
        this.mLoadingSize = dimensionPixelSize;
        this.mLoadingPosition = i;
        setDrawable(i, this.mLoadingDrawable, dimensionPixelSize, dimensionPixelSize);
        if (resourceId != -1 || resourceId2 != -1) {
            EndDrawable endDrawable = new EndDrawable(resourceId, resourceId2);
            this.mEndDrawable = endDrawable;
            endDrawable.mAppearAnimator.setDuration(i2);
            this.mEndDrawable.setKeepDuration(i3);
        }
        setUpShrinkAnimator();
        setEnableTextInCenter(this.mLoadingPosition % 2 == 0);
        if (getRootView().isInEditMode()) {
            this.mLoadingDrawable.setStartEndTrim(0.0f, 0.8f);
        }
    }

    private void setUpShrinkAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mShrinkAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.mShrinkDuration);
        this.mShrinkAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.flod.loadingbutton.LoadingButton.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LoadingButton.this.getLayoutParams().width = (int) (((LoadingButton.this.getShrinkSize() - LoadingButton.this.mRootViewSizeSaved[0]) * ((Float) valueAnimator.getAnimatedValue()).floatValue()) + LoadingButton.this.mRootViewSizeSaved[0]);
                LoadingButton.this.getLayoutParams().height = (int) (((LoadingButton.this.getShrinkSize() - LoadingButton.this.mRootViewSizeSaved[1]) * ((Float) valueAnimator.getAnimatedValue()).floatValue()) + LoadingButton.this.mRootViewSizeSaved[1]);
                LoadingButton.this.requestLayout();
            }
        });
        this.mShrinkAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.flod.loadingbutton.LoadingButton.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (!LoadingButton.this.nextShrinkReverse) {
                    LoadingButton.this.curStatus = 1;
                    LoadingButton.this.isSizeChanging = true;
                    if (LoadingButton.this.mOnLoadingListener != null) {
                        LoadingButton.this.mOnLoadingListener.onShrinking();
                    }
                    LoadingButton.this.saveStatus();
                    LoadingButton.super.setText("", TextView.BufferType.NORMAL);
                    LoadingButton.this.setCompoundDrawablePadding(0);
                    LoadingButton loadingButton = LoadingButton.this;
                    loadingButton.setCompoundDrawablesRelative(loadingButton.mLoadingDrawable, null, null, null);
                    LoadingButton.this.setEnableTextInCenter(false);
                    return;
                }
                LoadingButton.this.curStatus = 4;
                LoadingButton.this.stopLoading();
                if (LoadingButton.this.mOnLoadingListener != null) {
                    LoadingButton.this.mOnLoadingListener.onRestoring();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!LoadingButton.this.nextShrinkReverse) {
                    LoadingButton.this.curStatus = 2;
                    LoadingButton.this.startLoading();
                    LoadingButton.this.nextShrinkReverse = true;
                } else {
                    LoadingButton.this.isSizeChanging = false;
                    LoadingButton.this.nextShrinkReverse = false;
                    LoadingButton.this.toIde();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginChangeSize(boolean z, boolean z2) {
        if (this.enableShrink) {
            if (this.mShrinkAnimator.isRunning()) {
                this.mShrinkAnimator.end();
            }
            this.nextShrinkReverse = z;
            if (!z) {
                this.mShrinkAnimator.start();
            } else {
                this.mShrinkAnimator.reverse();
            }
            if (z2) {
                this.mShrinkAnimator.end();
            }
        }
    }

    private void endCallbackListener() {
        OnLoadingListener onLoadingListener = this.mOnLoadingListener;
        if (onLoadingListener != null) {
            if (this.isCancel) {
                onLoadingListener.onCanceled();
            } else if (this.isFail) {
                onLoadingListener.onFailed();
            } else {
                onLoadingListener.onCompleted();
            }
        }
        this.isCancel = false;
        this.isFail = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveStatus() {
        this.mTextSaved = getText();
        this.mDrawablesSaved = copyDrawables(true);
        this.mDrawablePaddingSaved = getCompoundDrawablePadding();
        this.mEnableTextInCenterSaved = isEnableTextInCenter();
    }

    private void restoreStatus() {
        if (this.restoreTextWhenEnd) {
            setText(this.mTextSaved);
        }
        setCompoundDrawablePadding(this.mDrawablePaddingSaved);
        Drawable[] drawableArr = this.mDrawablesSaved;
        setCompoundDrawablesRelative(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
        setEnableTextInCenter(this.mEnableTextInCenterSaved);
        getLayoutParams().width = this.mRootViewSizeSaved[0];
        getLayoutParams().height = this.mRootViewSizeSaved[1];
        requestLayout();
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.flod.loadingbutton.LoadingButton.3
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                LoadingButton.this.measureTextHeight();
                LoadingButton.this.measureTextWidth();
                LoadingButton.this.removeOnLayoutChangeListener(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toIde() {
        this.curStatus = 0;
        restoreStatus();
        endCallbackListener();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.disableClickOnLoading || this.curStatus == 0) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoading() {
        this.curStatus = 2;
        if (!this.mLoadingDrawable.isRunning()) {
            this.mLoadingDrawable.start();
        }
        OnLoadingListener onLoadingListener = this.mOnLoadingListener;
        if (onLoadingListener != null) {
            onLoadingListener.onLoadingStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopLoading() {
        if (this.mLoadingDrawable.isRunning()) {
            this.mLoadingDrawable.stop();
            OnLoadingListener onLoadingListener = this.mOnLoadingListener;
            if (onLoadingListener != null) {
                onLoadingListener.onLoadingStop();
            }
        }
    }

    private void cancelAllRunning(boolean z) {
        int i = this.curStatus;
        if (i == 1) {
            beginChangeSize(true, !z);
            return;
        }
        if (i == 2) {
            if (this.enableShrink) {
                beginChangeSize(true, !z);
                return;
            } else {
                stopLoading();
                toIde();
                return;
            }
        }
        if (i == 3) {
            EndDrawable endDrawable = this.mEndDrawable;
            if (endDrawable == null) {
                beginChangeSize(true, !z);
                return;
            } else {
                endDrawable.cancel(z);
                return;
            }
        }
        if (i != 4) {
            return;
        }
        if (!z) {
            this.mShrinkAnimator.end();
        } else {
            this.nextShrinkReverse = true;
            this.mShrinkAnimator.reverse();
        }
    }

    public void start() {
        int i = this.curStatus;
        if (i == 1 || i == 2) {
            this.isCancel = true;
        }
        cancelAllRunning(false);
        if (this.enableShrink) {
            beginChangeSize(false, false);
            return;
        }
        saveStatus();
        if (TextUtils.isEmpty(getText())) {
            setCompoundDrawablePadding(0);
        }
        startLoading();
    }

    private void end(boolean z) {
        if (this.mEndDrawable != null) {
            if (this.mShrinkAnimator.isRunning()) {
                this.mShrinkAnimator.end();
            }
            stopLoading();
            this.mEndDrawable.show(z);
            return;
        }
        this.isFail = z;
        if (this.enableShrink) {
            if (this.curStatus == 2) {
                beginChangeSize(true, false);
                return;
            } else {
                beginChangeSize(true, true);
                return;
            }
        }
        stopLoading();
        toIde();
    }

    public void complete() {
        end(false);
    }

    public void fail() {
        end(true);
    }

    public void cancel() {
        cancel(true);
    }

    public void cancel(boolean z) {
        if (this.curStatus != 0) {
            this.isCancel = true;
            cancelAllRunning(z);
        }
    }

    public LoadingButton setDisableClickOnLoading(boolean z) {
        this.disableClickOnLoading = z;
        return this;
    }

    public LoadingButton setEnableShrink(boolean z) {
        this.enableShrink = z;
        return this;
    }

    public LoadingButton setRestoreTextWhenEnd(boolean z) {
        this.restoreTextWhenEnd = z;
        return this;
    }

    public int getShrinkSize() {
        int[] iArr = this.mRootViewSizeSaved;
        return Math.max(Math.min(iArr[0], iArr[1]), getLoadingEndDrawableSize());
    }

    public ValueAnimator getShrinkAnimator() {
        return this.mShrinkAnimator;
    }

    public LoadingButton setShrinkDuration(long j) {
        this.mShrinkAnimator.setDuration(j);
        return this;
    }

    public int getShrinkDuration() {
        return this.mShrinkDuration;
    }

    public CircularProgressDrawable getLoadingDrawable() {
        return this.mLoadingDrawable;
    }

    public LoadingButton setLoadingColor(int... iArr) {
        this.mLoadingDrawable.setColorSchemeColors(iArr);
        return this;
    }

    public LoadingButton setLoadingStrokeWidth(int i) {
        this.mLoadingDrawable.setStrokeWidth(i);
        return this;
    }

    public LoadingButton setLoadingPosition(int i) {
        boolean z = i % 2 == 0;
        setEnableTextInCenter(z);
        this.mEnableTextInCenterSaved = z;
        setDrawable(this.mLoadingPosition, null, 0, 0);
        this.mLoadingPosition = i;
        setDrawable(i, getLoadingDrawable(), getLoadingEndDrawableSize(), getLoadingEndDrawableSize());
        return this;
    }

    public LoadingButton setLoadingEndDrawableSize(int i) {
        this.mLoadingSize = i;
        setDrawable(this.mLoadingPosition, this.mLoadingDrawable, i, i);
        return this;
    }

    public int getLoadingEndDrawableSize() {
        return this.mLoadingSize;
    }

    public LoadingButton setCompleteDrawable(int i) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable == null) {
            this.mEndDrawable = new EndDrawable(i, -1);
        } else {
            endDrawable.setCompleteDrawable(i);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoadingButton setCompleteDrawable(Drawable drawable) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable == null) {
            this.mEndDrawable = new EndDrawable(drawable, (Drawable) null);
        } else {
            endDrawable.setCompleteDrawable(drawable);
        }
        return this;
    }

    public LoadingButton setFailDrawable(int i) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable == null) {
            this.mEndDrawable = new EndDrawable(-1, i);
        } else {
            endDrawable.setFailDrawable(i);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoadingButton setFailDrawable(Drawable drawable) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable == null) {
            this.mEndDrawable = new EndDrawable((Drawable) null, drawable);
        } else {
            endDrawable.setFailDrawable(drawable);
        }
        return this;
    }

    public LoadingButton setEndDrawableKeepDuration(long j) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable != null) {
            endDrawable.setKeepDuration(j);
        }
        return this;
    }

    public long getEndDrawableDuration() {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable != null) {
            return endDrawable.mKeepDuration;
        }
        return 300L;
    }

    public LoadingButton setEndDrawableAppearDuration(long j) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable != null) {
            endDrawable.getAppearAnimator().setDuration(j);
        }
        return this;
    }

    public ObjectAnimator getEndDrawableAnimator() {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable != null) {
            return endDrawable.getAppearAnimator();
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        super.setCompoundDrawablePadding(i);
        if (this.curStatus == 0) {
            this.mDrawablePaddingSaved = i;
        }
    }

    @Override // com.flod.drawabletextview.DrawableTextView, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (TextUtils.isEmpty(charSequence) && this.curStatus != 0) {
            setCompoundDrawablePadding(0);
        }
        if (this.enableShrink && this.isSizeChanging) {
            return;
        }
        super.setText(charSequence, bufferType);
    }

    @Override // com.flod.drawabletextview.DrawableTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.curStatus == 0) {
            this.mRootViewSizeSaved[0] = getWidth();
            this.mRootViewSizeSaved[1] = getHeight();
        }
    }

    @Override // com.flod.drawabletextview.DrawableTextView
    protected void onFirstLayout(int i, int i2, int i3, int i4) {
        super.onFirstLayout(i, i2, i3, i4);
        saveStatus();
    }

    @Override // com.flod.drawabletextview.DrawableTextView, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable != null) {
            endDrawable.draw(canvas);
        }
        super.onDraw(canvas);
    }

    public class EndDrawable {
        private static final int DEFAULT_APPEAR_DURATION = 300;
        private float animValue;
        private boolean isShowing;
        private ObjectAnimator mAppearAnimator;
        private Rect mBounds;
        private Path mCirclePath;
        private Bitmap mCompleteBitmap;
        private Bitmap mFailBitmap;
        private long mKeepDuration;
        private Paint mPaint;
        private Runnable mRunnable;
        int[] offsetTemp;

        private EndDrawable(Drawable drawable, Drawable drawable2) {
            this.mBounds = new Rect();
            this.offsetTemp = new int[]{0, 0};
            setCompleteDrawable(drawable);
            setFailDrawable(drawable2);
            init();
        }

        private EndDrawable(int i, int i2) {
            this.mBounds = new Rect();
            this.offsetTemp = new int[]{0, 0};
            setCompleteDrawable(i);
            setFailDrawable(i2);
            init();
        }

        private void init() {
            this.mPaint = new Paint(3);
            this.mCirclePath = new Path();
            this.mAppearAnimator = ObjectAnimator.ofFloat(this, "animValue", 1.0f);
            this.mRunnable = new Runnable() { // from class: com.flod.loadingbutton.LoadingButton.EndDrawable.1
                @Override // java.lang.Runnable
                public void run() {
                    EndDrawable.this.setAnimValue(0.0f);
                    if (LoadingButton.this.enableShrink) {
                        LoadingButton.this.beginChangeSize(true, !LoadingButton.this.nextShrinkReverse);
                    } else {
                        LoadingButton.this.toIde();
                    }
                    EndDrawable.this.isShowing = false;
                }
            };
            this.mAppearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.flod.loadingbutton.LoadingButton.EndDrawable.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    LoadingButton.this.curStatus = 3;
                    if (LoadingButton.this.mOnLoadingListener != null) {
                        LoadingButton.this.mOnLoadingListener.onEndDrawableAppear(!LoadingButton.this.isFail, LoadingButton.this.mEndDrawable);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (EndDrawable.this.isShowing) {
                        LoadingButton.this.postDelayed(EndDrawable.this.mRunnable, EndDrawable.this.mKeepDuration);
                    }
                    if (LoadingButton.this.mOnLoadingListener != null) {
                        LoadingButton.this.mOnLoadingListener.onEndDrawableAppearDone(!LoadingButton.this.isFail);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void show(boolean z) {
            if (this.isShowing) {
                cancel(false);
            }
            LoadingButton.this.isFail = z;
            this.mAppearAnimator.start();
            this.isShowing = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cancel(boolean z) {
            this.isShowing = false;
            LoadingButton.this.getHandler().removeCallbacks(this.mRunnable);
            if (this.mAppearAnimator.isRunning()) {
                this.mAppearAnimator.end();
            }
            if (LoadingButton.this.enableShrink) {
                LoadingButton.this.beginChangeSize(true, !z);
            } else {
                LoadingButton.this.toIde();
            }
            setAnimValue(0.0f);
        }

        private void hide() {
            if (this.isShowing) {
                cancel(false);
            }
            this.mAppearAnimator.reverse();
            this.isShowing = true;
        }

        private int[] calcOffset(Canvas canvas, Rect rect, int i) {
            int[] iArr = this.offsetTemp;
            iArr[0] = canvas.getWidth() / 2;
            iArr[1] = canvas.getHeight() / 2;
            if (i == 0) {
                iArr[0] = iArr[0] - (((((int) LoadingButton.this.getTextWidth()) / 2) + rect.width()) + LoadingButton.this.getCompoundDrawablePadding());
                if (LoadingButton.this.enableShrink && LoadingButton.this.nextShrinkReverse) {
                    iArr[0] = iArr[0] + (rect.width() / 2);
                } else if (!LoadingButton.this.isEnableTextInCenter()) {
                    iArr[0] = iArr[0] + ((rect.width() + LoadingButton.this.getCompoundDrawablePadding()) / 2);
                }
                iArr[1] = iArr[1] - (rect.height() / 2);
            } else if (i == 1) {
                iArr[0] = iArr[0] - (rect.width() / 2);
                iArr[1] = iArr[1] - (((((int) LoadingButton.this.getTextHeight()) / 2) + rect.height()) + LoadingButton.this.getCompoundDrawablePadding());
                if (LoadingButton.this.enableShrink && LoadingButton.this.nextShrinkReverse) {
                    iArr[1] = iArr[1] + (rect.height() / 2);
                } else if (!LoadingButton.this.isEnableTextInCenter()) {
                    iArr[1] = iArr[1] + ((rect.height() + LoadingButton.this.getCompoundDrawablePadding()) / 2);
                }
            } else if (i == 2) {
                iArr[0] = iArr[0] + (((int) LoadingButton.this.getTextWidth()) / 2) + LoadingButton.this.getCompoundDrawablePadding();
                if (LoadingButton.this.enableShrink && LoadingButton.this.nextShrinkReverse) {
                    iArr[0] = iArr[0] - (rect.width() / 2);
                } else if (!LoadingButton.this.isEnableTextInCenter()) {
                    iArr[0] = iArr[0] - ((rect.width() + LoadingButton.this.getCompoundDrawablePadding()) / 2);
                }
                iArr[1] = iArr[1] - (rect.height() / 2);
            } else if (i == 3) {
                iArr[0] = iArr[0] - (rect.width() / 2);
                iArr[1] = iArr[1] + (((int) LoadingButton.this.getTextHeight()) / 2) + LoadingButton.this.getCompoundDrawablePadding();
                if (LoadingButton.this.enableShrink && LoadingButton.this.nextShrinkReverse) {
                    iArr[1] = iArr[1] - (rect.height() / 2);
                } else if (!LoadingButton.this.isEnableTextInCenter()) {
                    iArr[1] = iArr[1] - ((rect.height() + LoadingButton.this.getCompoundDrawablePadding()) / 2);
                }
            }
            return iArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void draw(Canvas canvas) {
            if (getAnimValue() <= 0.0f || LoadingButton.this.mLoadingDrawable == null) {
                return;
            }
            Bitmap bitmap = LoadingButton.this.isFail ? this.mFailBitmap : this.mCompleteBitmap;
            if (bitmap != null) {
                Rect bounds = LoadingButton.this.mLoadingDrawable.getBounds();
                this.mBounds.right = bounds.width();
                this.mBounds.bottom = bounds.height();
                int[] iArrCalcOffset = calcOffset(canvas, this.mBounds, LoadingButton.this.mLoadingPosition);
                canvas.save();
                canvas.translate(iArrCalcOffset[0], iArrCalcOffset[1]);
                this.mCirclePath.reset();
                this.mCirclePath.addCircle(this.mBounds.centerX(), this.mBounds.centerY(), (LoadingButton.this.getLoadingEndDrawableSize() >> 1) * 1.5f * this.animValue, Path.Direction.CW);
                canvas.clipPath(this.mCirclePath);
                canvas.drawBitmap(bitmap, (Rect) null, this.mBounds, this.mPaint);
                canvas.restore();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAnimValue(float f) {
            this.animValue = f;
            LoadingButton.this.invalidate();
        }

        private float getAnimValue() {
            return this.animValue;
        }

        public ObjectAnimator getAppearAnimator() {
            return this.mAppearAnimator;
        }

        public void setKeepDuration(long j) {
            this.mKeepDuration = j;
        }

        public void setCompleteDrawable(Drawable drawable) {
            this.mCompleteBitmap = LoadingButton.this.getBitmap(drawable);
        }

        public void setCompleteDrawable(int i) {
            if (i != -1) {
                this.mCompleteBitmap = LoadingButton.this.getBitmap(ContextCompat.getDrawable(LoadingButton.this.getContext(), i));
            }
        }

        public void setFailDrawable(int i) {
            if (i != -1) {
                this.mFailBitmap = LoadingButton.this.getBitmap(ContextCompat.getDrawable(LoadingButton.this.getContext(), i));
            }
        }

        public void setFailDrawable(Drawable drawable) {
            this.mCompleteBitmap = LoadingButton.this.getBitmap(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getBitmap(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    protected void onDetachedFromWindow() {
        this.mShrinkAnimator.cancel();
        this.mLoadingDrawable.stop();
        EndDrawable endDrawable = this.mEndDrawable;
        if (endDrawable != null) {
            endDrawable.mAppearAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    public LoadingButton setOnLoadingListener(OnLoadingListener onLoadingListener) {
        this.mOnLoadingListener = onLoadingListener;
        return this;
    }
}
