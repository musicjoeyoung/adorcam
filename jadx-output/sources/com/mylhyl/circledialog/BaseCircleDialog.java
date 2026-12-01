package com.mylhyl.circledialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.mylhyl.circledialog.internal.CircleListeners;
import com.mylhyl.circledialog.internal.CircleParams;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.DialogParams;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseCircleDialog extends AbsBaseCircleDialog implements DialogInterface.OnShowListener, Controller.OnDialogInternalListener {
    private static final String SAVED_PARAMS = "circle:params";
    private Controller mController;
    private CircleParams mParams;

    public static BaseCircleDialog newAbsCircleDialog(CircleParams circleParams) {
        BaseCircleDialog baseCircleDialog = new BaseCircleDialog();
        baseCircleDialog.mParams = circleParams;
        Bundle bundle = new Bundle();
        bundle.putParcelable(SAVED_PARAMS, circleParams);
        baseCircleDialog.setArguments(bundle);
        return baseCircleDialog;
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.mParams = (CircleParams) bundle.getParcelable(SAVED_PARAMS);
        }
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        CircleParams circleParams = this.mParams;
        if (circleParams != null) {
            CircleListeners circleListeners = circleParams.circleListeners;
            if (CircleListeners.dismissListener != null) {
                CircleListeners circleListeners2 = this.mParams.circleListeners;
                CircleListeners.dismissListener.onDismiss(dialogInterface);
            }
            CircleListeners circleListeners3 = this.mParams.circleListeners;
            if (CircleListeners.cancelListener != null) {
                CircleListeners circleListeners4 = this.mParams.circleListeners;
                CircleListeners.cancelListener.onCancel(dialogInterface);
            }
        }
        this.mParams = null;
        this.mController = null;
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(SAVED_PARAMS, this.mParams);
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        DialogParams dialogParams = this.mParams.dialogParams;
        setGravity(dialogParams.gravity);
        setCanceledOnTouchOutside(dialogParams.canceledOnTouchOutside);
        setCanceledBack(dialogParams.cancelable);
        setWidth(dialogParams.width);
        setMaxHeight(dialogParams.maxHeight);
        int[] iArr = dialogParams.mPadding;
        if (iArr != null) {
            setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        setAnimations(dialogParams.animStyle);
        setDimEnabled(dialogParams.isDimEnabled);
        setRadius(dialogParams.radius);
        setAlpha(dialogParams.alpha);
        setX(dialogParams.xOff);
        setY(dialogParams.yOff);
        CircleParams circleParams = this.mParams;
        if (circleParams != null && circleParams.inputParams != null && this.mParams.inputParams.showSoftKeyboard && this.mController != null) {
            setSoftInputMode();
        }
        setSystemUiVisibility(dialogParams.systemUiVisibility);
        super.onViewCreated(view, bundle);
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog
    public View createView(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Controller controller = new Controller(context.getApplicationContext(), this.mParams, this);
        this.mController = controller;
        controller.createView();
        return this.mController.getView();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        if (isAdded()) {
            fragmentTransactionBeginTransaction.remove(this).commit();
        }
        fragmentTransactionBeginTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(this);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        CircleParams circleParams = this.mParams;
        if (circleParams != null) {
            CircleListeners circleListeners = circleParams.circleListeners;
            if (CircleListeners.showListener != null) {
                CircleListeners circleListeners2 = this.mParams.circleListeners;
                CircleListeners.showListener.onShow(dialogInterface);
            }
            if (this.mParams.popupParams == null || this.mParams.dialogParams.width == 0.0f) {
                return;
            }
            resizeSize();
        }
    }

    void resizeSize() {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        int screenWidth = getSystemBarConfig().getScreenWidth() / 3;
        float f = this.mParams.dialogParams.width;
        if (f > screenWidth) {
            screenWidth = (int) f;
        }
        attributes.width = screenWidth;
        window.setAttributes(attributes);
    }

    public void refreshView() {
        Controller controller = this.mController;
        if (controller != null) {
            controller.refreshView();
        }
    }

    @Override // com.mylhyl.circledialog.internal.Controller.OnDialogInternalListener
    public void dialogAtLocation(int i, int i2) {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        setX(i);
        setY(i2);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = i;
        attributes.y = i2;
        window.setAttributes(attributes);
    }

    @Override // com.mylhyl.circledialog.internal.Controller.OnDialogInternalListener
    public void dialogDismiss() {
        dismissAllowingStateLoss();
    }

    @Override // com.mylhyl.circledialog.internal.Controller.OnDialogInternalListener
    public int[] getScreenSize() {
        return getSystemBarConfig().getScreenSize();
    }

    @Override // com.mylhyl.circledialog.internal.Controller.OnDialogInternalListener
    public int getStatusBarHeight() {
        return getSystemBarConfig().getStatusBarHeight();
    }
}
