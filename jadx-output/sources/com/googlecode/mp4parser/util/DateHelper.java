package com.googlecode.mp4parser.util;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class DateHelper {
    public static long a(Date date) {
        return (date.getTime() / 1000) + 2082844800;
    }

    public static Date a(long j) {
        return new Date((j - 2082844800) * 1000);
    }
}
