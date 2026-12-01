package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class bh implements bj {
    private final String a;
    private final String b;

    public bh(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
    }

    @Override // com.xiaomi.push.bj
    public String a() {
        return this.a;
    }

    @Override // com.xiaomi.push.bj
    public String b() {
        return this.b;
    }
}
