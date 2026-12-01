package com.xmitech.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class MP4Info {
    private String a;
    private boolean b;

    public String getFilePath() {
        return this.a;
    }

    public boolean isResult() {
        return this.b;
    }

    public void setFilePath(String str) {
        this.a = str;
    }

    public void setResult(boolean z) {
        this.b = z;
    }

    public String toString() {
        return "MP4Info{filePath='" + this.a + "', result=" + this.b + '}';
    }
}
