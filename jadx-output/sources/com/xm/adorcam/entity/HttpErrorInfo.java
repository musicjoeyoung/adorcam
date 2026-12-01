package com.xm.adorcam.entity;

/* JADX INFO: loaded from: classes2.dex */
public class HttpErrorInfo {
    public static final int HTTP_NETWORK_ERROR = 1;
    private int code;
    private boolean isNetworkAvailable;

    public boolean isNetworkAvailable() {
        return this.isNetworkAvailable;
    }

    public void setNetworkAvailable(boolean z) {
        this.isNetworkAvailable = z;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }
}
