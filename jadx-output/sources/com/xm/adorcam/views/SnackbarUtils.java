package com.xm.adorcam.views;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import com.xm.adorcam.R;
import com.xm.adorcam.utils.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarUtils {
    private static final int color_confirm = -11751346;
    private static final int color_danger = -769226;
    private static final int color_info = -14641933;
    private static final int color_warning = -81915;
    private static Snackbar mSnackbar;

    private SnackbarUtils() {
        throw new RuntimeException("禁止无参创建实例");
    }

    public SnackbarUtils(Snackbar snackbar) {
        mSnackbar = snackbar;
    }

    public Snackbar getSnackbar() {
        return mSnackbar;
    }

    public static SnackbarUtils Short(View view, String str) {
        Snackbar snackbarMake = Snackbar.make(view, str, -1);
        mSnackbar = snackbarMake;
        return new SnackbarUtils(snackbarMake).backColor(-13487566);
    }

    public static SnackbarUtils Long(View view, String str) {
        Snackbar snackbarMake = Snackbar.make(view, str, 0);
        mSnackbar = snackbarMake;
        return new SnackbarUtils(snackbarMake).backColor(-13487566);
    }

    public static SnackbarUtils Indefinite(View view, String str) {
        Snackbar snackbarMake = Snackbar.make(view, str, -2);
        mSnackbar = snackbarMake;
        return new SnackbarUtils(snackbarMake).backColor(-13487566);
    }

    public static SnackbarUtils Custom(View view, String str, int i) {
        Snackbar snackbarMake = Snackbar.make(view, str, -1);
        mSnackbar = snackbarMake;
        snackbarMake.setDuration(i);
        return new SnackbarUtils(mSnackbar).backColor(-13487566);
    }

    public SnackbarUtils info() {
        mSnackbar.getView().setBackgroundColor(color_info);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils confirm() {
        mSnackbar.getView().setBackgroundColor(color_confirm);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils warning() {
        mSnackbar.getView().setBackgroundColor(color_warning);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils danger() {
        mSnackbar.getView().setBackgroundColor(color_danger);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils backColor(int i) {
        mSnackbar.getView().setBackgroundColor(i);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils messageColor(int i) {
        ((TextView) mSnackbar.getView().findViewById(R.id.snackbar_text)).setTextColor(i);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils actionColor(int i) {
        ((Button) mSnackbar.getView().findViewById(R.id.snackbar_action)).setTextColor(i);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils colors(int i, int i2, int i3) {
        mSnackbar.getView().setBackgroundColor(i);
        ((TextView) mSnackbar.getView().findViewById(R.id.snackbar_text)).setTextColor(i2);
        ((Button) mSnackbar.getView().findViewById(R.id.snackbar_action)).setTextColor(i3);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils alpha(float f) {
        if (f >= 1.0f) {
            f = 1.0f;
        } else if (f <= 0.0f) {
            f = 0.0f;
        }
        mSnackbar.getView().setAlpha(f);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils gravityFrameLayout(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(mSnackbar.getView().getLayoutParams().width, mSnackbar.getView().getLayoutParams().height);
        layoutParams.gravity = i;
        mSnackbar.getView().setLayoutParams(layoutParams);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils gravityCoordinatorLayout(int i) {
        CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(mSnackbar.getView().getLayoutParams().width, mSnackbar.getView().getLayoutParams().height);
        layoutParams.gravity = i;
        mSnackbar.getView().setLayoutParams(layoutParams);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils setAction(int i, View.OnClickListener onClickListener) {
        return setAction(getSnackbar().getView().getResources().getText(i), onClickListener);
    }

    public SnackbarUtils setAction(CharSequence charSequence, View.OnClickListener onClickListener) {
        mSnackbar.setAction(charSequence, onClickListener);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils setCallback(Snackbar.Callback callback) {
        mSnackbar.setCallback(callback);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils leftAndRightDrawable(Integer num, Integer num2) {
        Drawable drawable;
        Drawable drawable2 = null;
        if (num != null) {
            try {
                drawable = getSnackbar().getView().getResources().getDrawable(num.intValue());
            } catch (Exception unused) {
                Log.e("Jet", "getSnackbar().getView().getResources().getDrawable(leftDrawable.intValue())");
                drawable = null;
            }
        } else {
            drawable = null;
        }
        if (num2 != null) {
            try {
                drawable2 = getSnackbar().getView().getResources().getDrawable(num2.intValue());
            } catch (Exception unused2) {
                Log.e("Jet", "getSnackbar().getView().getResources().getDrawable(rightDrawable.intValue())");
            }
        }
        return leftAndRightDrawable(drawable, drawable2);
    }

    public SnackbarUtils leftAndRightDrawable(Drawable drawable, Drawable drawable2) {
        TextView textView = (TextView) mSnackbar.getView().findViewById(R.id.snackbar_text);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        textView.setLayoutParams(new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height, 0.0f));
        textView.setCompoundDrawablePadding(textView.getPaddingLeft());
        int textSize = (int) textView.getTextSize();
        Log.e("Jet", "textSize:" + textSize);
        if (drawable != null) {
            drawable.setBounds(0, 0, textSize, textSize);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, textSize, textSize);
        }
        textView.setCompoundDrawables(drawable, null, drawable2, null);
        ((Snackbar.SnackbarLayout) mSnackbar.getView()).addView(new Space(mSnackbar.getView().getContext()), 1, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils messageCenter() {
        TextView textView = (TextView) mSnackbar.getView().findViewById(R.id.snackbar_text);
        textView.setTextAlignment(1);
        textView.setGravity(17);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils messageRight() {
        TextView textView = (TextView) mSnackbar.getView().findViewById(R.id.snackbar_text);
        textView.setTextAlignment(1);
        textView.setGravity(21);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils addView(int i, int i2) {
        return addView(LayoutInflater.from(mSnackbar.getView().getContext()).inflate(i, (ViewGroup) null), i2);
    }

    public SnackbarUtils addView(View view, int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        view.setLayoutParams(layoutParams);
        ((Snackbar.SnackbarLayout) mSnackbar.getView()).addView(view, i);
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils margins(int i) {
        return margins(i, i, i, i);
    }

    public SnackbarUtils margins(int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = mSnackbar.getView().getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i, i2, i3, i4);
        mSnackbar.getView().setLayoutParams(layoutParams);
        return new SnackbarUtils(mSnackbar);
    }

    private GradientDrawable getRadiusDrawable(Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            return (GradientDrawable) drawable;
        }
        if (!(drawable instanceof ColorDrawable)) {
            return null;
        }
        int color = ((ColorDrawable) drawable).getColor();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    public SnackbarUtils radius(float f) {
        GradientDrawable radiusDrawable = getRadiusDrawable(mSnackbar.getView().getBackground());
        if (radiusDrawable != null) {
            if (f <= 0.0f) {
                f = 12.0f;
            }
            radiusDrawable.setCornerRadius(f);
            mSnackbar.getView().setBackgroundDrawable(radiusDrawable);
        }
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils radius(int i, int i2, int i3) {
        GradientDrawable radiusDrawable = getRadiusDrawable(mSnackbar.getView().getBackground());
        if (radiusDrawable != null) {
            if (i <= 0) {
                i = 12;
            }
            if (i2 <= 0) {
                i2 = 1;
            } else if (i2 >= mSnackbar.getView().findViewById(R.id.snackbar_text).getPaddingTop()) {
                i2 = 2;
            }
            radiusDrawable.setCornerRadius(i);
            radiusDrawable.setStroke(i2, i3);
            mSnackbar.getView().setBackgroundDrawable(radiusDrawable);
        }
        return new SnackbarUtils(mSnackbar);
    }

    private int calculateSnackBarHeight() {
        int iDp2px = ScreenUtil.dp2px(mSnackbar.getView().getContext(), 28.0f) + ScreenUtil.sp2px(mSnackbar.getView().getContext(), 14.0f);
        Log.e("Jet", "直接获取MessageView高度:" + mSnackbar.getView().findViewById(R.id.snackbar_text).getHeight());
        return iDp2px;
    }

    public SnackbarUtils above(View view, int i, int i2, int i3) {
        if (i2 <= 0) {
            i2 = 0;
        }
        if (i3 <= 0) {
            i3 = 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Log.e("Jet", "距离屏幕左侧:" + iArr[0] + "==距离屏幕顶部:" + iArr[1]);
        int iCalculateSnackBarHeight = calculateSnackBarHeight();
        StringBuilder sb = new StringBuilder("Snackbar高度:");
        sb.append(iCalculateSnackBarHeight);
        Log.e("Jet", sb.toString());
        if (iArr[1] >= i + iCalculateSnackBarHeight) {
            gravityFrameLayout(80);
            ViewGroup.LayoutParams layoutParams = mSnackbar.getView().getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, 0, i3, mSnackbar.getView().getResources().getDisplayMetrics().heightPixels - iArr[1]);
            mSnackbar.getView().setLayoutParams(layoutParams);
        }
        return new SnackbarUtils(mSnackbar);
    }

    public SnackbarUtils bellow(View view, int i, int i2, int i3) {
        if (i2 <= 0) {
            i2 = 0;
        }
        if (i3 <= 0) {
            i3 = 0;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int iCalculateSnackBarHeight = calculateSnackBarHeight();
        int screenHeight = ScreenUtil.getScreenHeight(mSnackbar.getView().getContext());
        if (iArr[1] + view.getHeight() >= i && iArr[1] + view.getHeight() + iCalculateSnackBarHeight + 2 <= screenHeight) {
            gravityFrameLayout(80);
            ViewGroup.LayoutParams layoutParams = mSnackbar.getView().getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, 0, i3, screenHeight - (((iArr[1] + view.getHeight()) + iCalculateSnackBarHeight) + 2));
            mSnackbar.getView().setLayoutParams(layoutParams);
        }
        return new SnackbarUtils(mSnackbar);
    }

    public void show() {
        Snackbar snackbar = mSnackbar;
        if (snackbar != null) {
            snackbar.show();
        }
    }
}
