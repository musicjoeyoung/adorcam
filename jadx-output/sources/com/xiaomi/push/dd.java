package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
/* synthetic */ class dd {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[hq.values().length];
        a = iArr;
        try {
            iArr[hq.Registration.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[hq.UnRegistration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[hq.Subscription.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[hq.UnSubscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[hq.SendMessage.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[hq.AckMessage.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[hq.SetConfig.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[hq.ReportFeedback.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[hq.MultiConnectionBroadcast.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[hq.MultiConnectionResult.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[hq.Notification.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            a[hq.Command.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
