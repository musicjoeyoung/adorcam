package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class cg extends ck.d {
    protected String a;

    public cg(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.a = str3;
    }

    public static cg a(String str) {
        return new cg(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }
}
