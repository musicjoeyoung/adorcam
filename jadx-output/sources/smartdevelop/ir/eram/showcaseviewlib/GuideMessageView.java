package smartdevelop.ir.eram.showcaseviewlib;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Spannable;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes4.dex */
class GuideMessageView extends LinearLayout {
    TextView confirm;
    int[] location;
    private TextView mContentTextView;
    private Paint mPaint;
    private RectF mRect;
    private TextView mTitleTextView;

    GuideMessageView(Context context) {
        super(context);
        this.location = new int[2];
        float f = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        setOrientation(1);
        setGravity(17);
        this.mRect = new RectF();
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        int i = (int) (10.0f * f);
        int i2 = (int) (f * 3.0f);
        TextView textView = new TextView(context);
        this.mTitleTextView = textView;
        textView.setPadding(i, i, i, i2);
        this.mTitleTextView.setGravity(17);
        this.mTitleTextView.setTextSize(1, 18.0f);
        this.mTitleTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.mTitleTextView.setVisibility(8);
        addView(this.mTitleTextView, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(context);
        this.mContentTextView = textView2;
        textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.mContentTextView.setTextSize(1, 14.0f);
        this.mContentTextView.setPadding(i, i, i, i2);
        this.mContentTextView.setGravity(17);
        addView(this.mContentTextView, new LinearLayout.LayoutParams(-2, -2));
        TextView textView3 = new TextView(context);
        this.confirm = textView3;
        textView3.setTextColor(Color.parseColor("#2CCAB1"));
        this.confirm.setGravity(17);
        this.confirm.setTextSize(1, 14.0f);
        this.confirm.setPadding(30, 30, 40, 30);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 5;
        addView(this.confirm, layoutParams);
    }

    public void setConfirm(String str) {
        this.confirm.setText(str);
    }

    public void setTitle(String str) {
        if (str == null) {
            removeView(this.mTitleTextView);
        } else {
            this.mTitleTextView.setText(str);
        }
    }

    public void setContentText(String str) {
        this.mContentTextView.setText(str);
    }

    public void setContentSpan(Spannable spannable) {
        this.mContentTextView.setText(spannable);
    }

    public void setContentTypeFace(Typeface typeface) {
        this.mContentTextView.setTypeface(typeface);
    }

    public void setTitleTypeFace(Typeface typeface) {
        this.mTitleTextView.setTypeface(typeface);
    }

    public void setTitleTextSize(int i) {
        this.mTitleTextView.setTextSize(2, i);
    }

    public void setContentTextSize(int i) {
        this.mContentTextView.setTextSize(2, i);
    }

    public void setColor(int i) {
        this.mPaint.setAlpha(255);
        this.mPaint.setColor(i);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getLocationOnScreen(this.location);
        this.mRect.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        canvas.drawRoundRect(this.mRect, 15.0f, 15.0f, this.mPaint);
    }
}
