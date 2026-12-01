package com.prolificinteractive.materialcalendarview;

import android.animation.Animator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.prolificinteractive.materialcalendarview.format.TitleFormatter;

/* JADX INFO: loaded from: classes3.dex */
class TitleChanger {
    public static final int DEFAULT_ANIMATION_DELAY = 400;
    public static final int DEFAULT_Y_TRANSLATION_DP = 20;
    private final int animDelay;
    private final int animDuration;
    private final TextView title;
    private final int translate;
    private TitleFormatter titleFormatter = TitleFormatter.DEFAULT;
    private final Interpolator interpolator = new DecelerateInterpolator(2.0f);
    private int orientation = 0;
    private long lastAnimTime = 0;
    private CalendarDay previousMonth = null;

    public TitleChanger(TextView textView) {
        this.title = textView;
        Resources resources = textView.getResources();
        this.animDelay = 400;
        this.animDuration = resources.getInteger(android.R.integer.config_shortAnimTime) / 2;
        this.translate = (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics());
    }

    public void change(CalendarDay calendarDay) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (calendarDay == null) {
            return;
        }
        if (TextUtils.isEmpty(this.title.getText()) || jCurrentTimeMillis - this.lastAnimTime < this.animDelay) {
            doChange(jCurrentTimeMillis, calendarDay, false);
        }
        if (calendarDay.equals(this.previousMonth)) {
            return;
        }
        if (calendarDay.getMonth() == this.previousMonth.getMonth() && calendarDay.getYear() == this.previousMonth.getYear()) {
            return;
        }
        doChange(jCurrentTimeMillis, calendarDay, true);
    }

    private void doChange(long j, CalendarDay calendarDay, boolean z) {
        this.title.animate().cancel();
        doTranslation(this.title, 0);
        this.title.setAlpha(1.0f);
        this.lastAnimTime = j;
        final CharSequence charSequence = this.titleFormatter.format(calendarDay);
        if (!z) {
            this.title.setText(charSequence);
        } else {
            final int i = this.translate * (this.previousMonth.isBefore(calendarDay) ? 1 : -1);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.title.animate();
            if (this.orientation == 1) {
                viewPropertyAnimatorAnimate.translationX(i * (-1));
            } else {
                viewPropertyAnimatorAnimate.translationY(i * (-1));
            }
            viewPropertyAnimatorAnimate.alpha(0.0f).setDuration(this.animDuration).setInterpolator(this.interpolator).setListener(new AnimatorListener() { // from class: com.prolificinteractive.materialcalendarview.TitleChanger.1
                @Override // com.prolificinteractive.materialcalendarview.AnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    TitleChanger titleChanger = TitleChanger.this;
                    titleChanger.doTranslation(titleChanger.title, 0);
                    TitleChanger.this.title.setAlpha(1.0f);
                }

                @Override // com.prolificinteractive.materialcalendarview.AnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TitleChanger.this.title.setText(charSequence);
                    TitleChanger titleChanger = TitleChanger.this;
                    titleChanger.doTranslation(titleChanger.title, i);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = TitleChanger.this.title.animate();
                    if (TitleChanger.this.orientation == 1) {
                        viewPropertyAnimatorAnimate2.translationX(0.0f);
                    } else {
                        viewPropertyAnimatorAnimate2.translationY(0.0f);
                    }
                    viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(TitleChanger.this.animDuration).setInterpolator(TitleChanger.this.interpolator).setListener(new AnimatorListener()).start();
                }
            }).start();
        }
        this.previousMonth = calendarDay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doTranslation(TextView textView, int i) {
        if (this.orientation == 1) {
            textView.setTranslationX(i);
        } else {
            textView.setTranslationY(i);
        }
    }

    public void setTitleFormatter(TitleFormatter titleFormatter) {
        if (titleFormatter == null) {
            titleFormatter = TitleFormatter.DEFAULT;
        }
        this.titleFormatter = titleFormatter;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void setPreviousMonth(CalendarDay calendarDay) {
        this.previousMonth = calendarDay;
    }
}
