package com.yhao.floatwindow;

/* JADX INFO: loaded from: classes2.dex */
public interface ViewStateListener {
    void onBackToDesktop();

    void onDismiss();

    void onHide();

    void onMoveAnimEnd();

    void onMoveAnimStart();

    void onPositionUpdate(int i, int i2);

    void onShow();
}
