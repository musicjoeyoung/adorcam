package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes3.dex */
public class cp {
    private static String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f166a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f166a = simpleDateFormat;
        a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static hu a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        hu huVar = new hu();
        huVar.d("category_push_stat");
        huVar.a("push_sdk_stat_channel");
        huVar.a(1L);
        huVar.b(str);
        huVar.a(true);
        huVar.b(System.currentTimeMillis());
        huVar.g(by.a(context).m665a());
        huVar.e("com.xiaomi.xmsf");
        huVar.f("");
        huVar.c("push_stat");
        return huVar;
    }
}
