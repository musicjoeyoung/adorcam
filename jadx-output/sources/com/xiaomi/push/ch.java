package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ch extends ck.e {
    private String a;

    public ch(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.a = str2;
    }

    public static ch a(Context context, String str, hu huVar) {
        byte[] bArrA = ja.a(huVar);
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", huVar.d());
        contentValues.put("messageItem", bArrA);
        contentValues.put("appId", by.a(context).b());
        contentValues.put("packageName", by.a(context).m665a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new ch(str, contentValues, "a job build to insert message to db");
    }
}
