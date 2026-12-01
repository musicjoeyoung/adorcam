package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.ey;
import com.xiaomi.push.im;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class am {
    abstract ey a(Context context, int i, String str, Map<String, String> map);

    abstract void a(im imVar, Map<String, String> map, int i, Notification notification);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    abstract boolean m1169a(Context context, int i, String str, Map<String, String> map);

    abstract boolean a(Map<String, String> map, int i, Notification notification);
}
