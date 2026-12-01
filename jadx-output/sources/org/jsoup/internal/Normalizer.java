package org.jsoup.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class Normalizer {
    public static String lowerCase(String str) {
        return str.toLowerCase(Locale.ENGLISH);
    }

    public static String normalize(String str) {
        return lowerCase(str).trim();
    }
}
