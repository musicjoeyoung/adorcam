package com.codingending.popuplayout;

import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class PopupLayout {
    public static int POSITION_BOTTOM = 80;
    public static int POSITION_CENTER = 17;
    public static int POSITION_LEFT = 3;
    public static int POSITION_RIGHT = 5;
    public static int POSITION_TOP = 48;
    private static final String TAG = "PopupLayout";
    private DismissListener mDismissListener;
    private PopupDialog mPopupDialog;

    public interface DismissListener {
        void onDismiss();
    }

    private PopupLayout() {
    }

    public static PopupLayout init(Context context, int i) {
        PopupLayout popupLayout = new PopupLayout();
        PopupDialog popupDialog = new PopupDialog(context);
        popupLayout.mPopupDialog = popupDialog;
        popupDialog.setContentLayout(i);
        popupLayout.initListener();
        return popupLayout;
    }

    public static PopupLayout init(Context context, View view) {
        PopupLayout popupLayout = new PopupLayout();
        PopupDialog popupDialog = new PopupDialog(context);
        popupLayout.mPopupDialog = popupDialog;
        popupDialog.setContentLayout(view);
        popupLayout.initListener();
        return popupLayout;
    }

    private void initListener() {
        this.mPopupDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.codingending.popuplayout.PopupLayout.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (PopupLayout.this.mDismissListener != null) {
                    PopupLayout.this.mDismissListener.onDismiss();
                }
            }
        });
    }

    public void setUseRadius(boolean z) {
        PopupDialog popupDialog = this.mPopupDialog;
        if (popupDialog != null) {
            popupDialog.setUseRadius(z);
        }
    }

    public void show() {
        show(POSITION_BOTTOM);
    }

    public void show(int i) {
        PopupDialog popupDialog = this.mPopupDialog;
        if (popupDialog == null) {
            Log.e(TAG, "Dialog init error,it's null");
        } else {
            popupDialog.setWindowGravity(i);
            this.mPopupDialog.show();
        }
    }

    public void setHeight(int i, boolean z) {
        if (z) {
            PopupDialog popupDialog = this.mPopupDialog;
            popupDialog.setWindowHeight(dp2Px(popupDialog.getContext(), i));
        } else {
            this.mPopupDialog.setWindowHeight(i);
        }
    }

    public void setWidth(int i, boolean z) {
        if (z) {
            PopupDialog popupDialog = this.mPopupDialog;
            popupDialog.setWindowWidth(dp2Px(popupDialog.getContext(), i));
        } else {
            this.mPopupDialog.setWindowWidth(i);
        }
    }

    public void hide() {
        PopupDialog popupDialog = this.mPopupDialog;
        if (popupDialog != null) {
            popupDialog.hide();
        }
    }

    public void dismiss() {
        PopupDialog popupDialog = this.mPopupDialog;
        if (popupDialog != null) {
            popupDialog.dismiss();
        }
    }

    public void setDismissListener(DismissListener dismissListener) {
        this.mDismissListener = dismissListener;
    }

    private static int dp2Px(Context context, int i) {
        if (context == null) {
            return 0;
        }
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }
}
