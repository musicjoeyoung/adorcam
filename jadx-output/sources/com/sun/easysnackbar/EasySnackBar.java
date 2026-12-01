package com.sun.easysnackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class EasySnackBar extends BaseTransientBar<EasySnackBar> {
    public static final int LENGTH_INDEFINITE = -2;
    public static final int LENGTH_LONG = 0;
    public static final int LENGTH_SHORT = -1;
    private BaseTransientBar.BaseCallback<EasySnackBar> mCallback;

    public static class Callback extends BaseTransientBar.BaseCallback<EasySnackBar> {
        public static final int DISMISS_EVENT_ACTION = 1;
        public static final int DISMISS_EVENT_CONSECUTIVE = 4;
        public static final int DISMISS_EVENT_MANUAL = 3;
        public static final int DISMISS_EVENT_SWIPE = 0;
        public static final int DISMISS_EVENT_TIMEOUT = 2;

        @Override // com.sun.easysnackbar.BaseTransientBar.BaseCallback
        public void onDismissed(EasySnackBar easySnackBar, int i) {
        }

        @Override // com.sun.easysnackbar.BaseTransientBar.BaseCallback
        public void onShown(EasySnackBar easySnackBar) {
        }
    }

    private EasySnackBar(ViewGroup viewGroup, View view, BaseTransientBar.ContentViewCallback contentViewCallback, boolean z) {
        super(viewGroup, view, contentViewCallback, z);
    }

    public static EasySnackBar make(View view, int i, int i2, boolean z) {
        return make(view, convertToContentView(view, i), i2, z);
    }

    public static EasySnackBar make(View view, View view2, int i, boolean z) {
        ViewGroup viewGroupFindSuitableParent = findSuitableParent(view);
        if (viewGroupFindSuitableParent == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        CustomContentLayout customContentLayout = (CustomContentLayout) LayoutInflater.from(viewGroupFindSuitableParent.getContext()).inflate(R.layout.layout_custom_snack_bar, viewGroupFindSuitableParent, false);
        customContentLayout.addView(view2);
        EasySnackBar easySnackBar = new EasySnackBar(viewGroupFindSuitableParent, customContentLayout, customContentLayout, z);
        easySnackBar.setDuration(i);
        return easySnackBar;
    }

    public static View convertToContentView(View view, int i) {
        View viewInflate;
        ViewGroup viewGroupFindSuitableParent = findSuitableParent(view);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroupFindSuitableParent.getContext());
        try {
            viewInflate = layoutInflaterFrom.inflate(i, viewGroupFindSuitableParent, false);
        } catch (Exception e) {
            e.printStackTrace();
            viewInflate = null;
        }
        return viewInflate == null ? layoutInflaterFrom.inflate(R.layout.layout_custom, viewGroupFindSuitableParent, false) : viewInflate;
    }

    private static ViewGroup findSuitableParent(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    public EasySnackBar setAction(int i, View.OnClickListener onClickListener) {
        return setAction(getContext().getText(i), onClickListener);
    }

    public EasySnackBar setAction(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button actionView = ((SnackbarContentLayout) this.mView.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
        } else {
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: com.sun.easysnackbar.EasySnackBar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(view);
                    EasySnackBar.this.dispatchDismiss(1);
                }
            });
        }
        return this;
    }

    public EasySnackBar setActionTextColor(ColorStateList colorStateList) {
        ((SnackbarContentLayout) this.mView.getChildAt(0)).getActionView().setTextColor(colorStateList);
        return this;
    }

    public EasySnackBar setActionTextColor(int i) {
        ((SnackbarContentLayout) this.mView.getChildAt(0)).getActionView().setTextColor(i);
        return this;
    }

    @Deprecated
    public EasySnackBar setCallback(Callback callback) {
        BaseTransientBar.BaseCallback<EasySnackBar> baseCallback = this.mCallback;
        if (baseCallback != null) {
            removeCallback(baseCallback);
        }
        if (callback != null) {
            addCallback(callback);
        }
        this.mCallback = callback;
        return this;
    }

    public static final class SnackBarLayout extends BaseTransientBar.SnackbarBaseLayout {
        public SnackBarLayout(Context context) {
            super(context);
        }

        public SnackBarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }
    }
}
