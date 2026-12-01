package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static List<a> a = new CopyOnWriteArrayList();

    private static class a {
        public final int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final long f957a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final String f958a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final Notification.Action[] f959a;

        a(String str, long j, int i, Notification.Action[] actionArr) {
            this.f958a = str;
            this.f957a = j;
            this.a = i;
            this.f959a = actionArr;
        }
    }

    private static void a() {
        for (int size = a.size() - 1; size >= 0; size--) {
            a aVar = a.get(size);
            if (SystemClock.elapsedRealtime() - aVar.f957a > 5000) {
                a.remove(aVar);
            }
        }
        if (a.size() > 10) {
            a.remove(0);
        }
    }

    protected static void a(Context context, StatusBarNotification statusBarNotification, int i) {
        if (!com.xiaomi.push.m.m1117a(context) || i <= 0 || statusBarNotification == null) {
            return;
        }
        a(new a(statusBarNotification.getKey(), SystemClock.elapsedRealtime(), i, as.m1187a(statusBarNotification.getNotification())));
    }

    private static void a(a aVar) {
        a.add(aVar);
        a();
    }
}
