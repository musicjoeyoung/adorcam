package com.xm.adorcam.common;

/* JADX INFO: loaded from: classes2.dex */
public enum DialogClickType {
    CLICK_TYPE_OK(1);

    private int type;

    DialogClickType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}
