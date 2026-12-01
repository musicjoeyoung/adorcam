package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hq;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class an {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[hq.values().length];
        a = iArr;
        try {
            iArr[hq.SendMessage.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[hq.Registration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[hq.UnRegistration.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[hq.Subscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[hq.UnSubscription.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[hq.Command.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[hq.Notification.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
