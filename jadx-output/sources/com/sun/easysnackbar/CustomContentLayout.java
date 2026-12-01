package com.sun.easysnackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes3.dex */
public class CustomContentLayout extends LinearLayout implements BaseTransientBar.ContentViewCallback {
    @Override // com.sun.easysnackbar.BaseTransientBar.ContentViewCallback
    public void animateContentIn(int i, int i2) {
    }

    @Override // com.sun.easysnackbar.BaseTransientBar.ContentViewCallback
    public void animateContentOut(int i, int i2) {
    }

    public CustomContentLayout(Context context) {
        super(context);
    }

    public CustomContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomContentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CustomContentLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
