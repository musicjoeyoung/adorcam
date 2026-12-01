package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private static volatile int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, r> f813a = null;
    private static int b = -1;

    public static int a() {
        if (a == 0) {
            try {
                a = (TextUtils.isEmpty(m1114a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m1114a("ro.miui.ui.version.name"))) ? 2 : 1;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                a = 0;
            }
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + a);
        }
        return a;
    }

    public static int a(Context context) {
        String strM1114a = m1114a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM1114a) || !TextUtils.isDigitsOnly(strM1114a)) {
            return 0;
        }
        return Integer.parseInt(strM1114a);
    }

    public static r a(String str) {
        r rVarB = b(str);
        return rVarB == null ? r.Global : rVarB;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m1113a() {
        int iA = w.a();
        if (!m1116a() || iA <= 0) {
            return "";
        }
        if (iA < 2) {
            return "alpha";
        }
        return iA < 3 ? "development" : "stable";
    }

    public static String a(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.toString() + " " + a(intent.getExtras());
    }

    public static String a(Bundle bundle) {
        String strA;
        StringBuilder sb = new StringBuilder("Bundle[");
        if (bundle == null) {
            sb.append("null");
        } else {
            boolean z = true;
            for (String str : bundle.keySet()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append('=');
                Object obj = bundle.get(str);
                if (obj instanceof int[]) {
                    strA = Arrays.toString((int[]) obj);
                } else if (obj instanceof byte[]) {
                    strA = Arrays.toString((byte[]) obj);
                } else if (obj instanceof boolean[]) {
                    strA = Arrays.toString((boolean[]) obj);
                } else if (obj instanceof short[]) {
                    strA = Arrays.toString((short[]) obj);
                } else if (obj instanceof long[]) {
                    strA = Arrays.toString((long[]) obj);
                } else if (obj instanceof float[]) {
                    strA = Arrays.toString((float[]) obj);
                } else if (obj instanceof double[]) {
                    strA = Arrays.toString((double[]) obj);
                } else if (obj instanceof String[]) {
                    strA = Arrays.toString((String[]) obj);
                } else if (obj instanceof CharSequence[]) {
                    strA = Arrays.toString((CharSequence[]) obj);
                } else if (obj instanceof Parcelable[]) {
                    strA = Arrays.toString((Parcelable[]) obj);
                } else {
                    if (obj instanceof Bundle) {
                        strA = a((Bundle) obj);
                    } else {
                        sb.append(obj);
                    }
                    z = false;
                }
                sb.append(strA);
                z = false;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m1114a(String str) {
        try {
            try {
                return (String) bl.a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to get property. " + e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m1115a() {
        if (f813a != null) {
            return;
        }
        HashMap map = new HashMap();
        f813a = map;
        map.put("CN", r.China);
        f813a.put("FI", r.Europe);
        f813a.put("SE", r.Europe);
        f813a.put("NO", r.Europe);
        f813a.put("FO", r.Europe);
        f813a.put("EE", r.Europe);
        f813a.put("LV", r.Europe);
        f813a.put("LT", r.Europe);
        f813a.put("BY", r.Europe);
        f813a.put("MD", r.Europe);
        f813a.put("UA", r.Europe);
        f813a.put("PL", r.Europe);
        f813a.put("CZ", r.Europe);
        f813a.put("SK", r.Europe);
        f813a.put("HU", r.Europe);
        f813a.put("DE", r.Europe);
        f813a.put("AT", r.Europe);
        f813a.put("CH", r.Europe);
        f813a.put("LI", r.Europe);
        f813a.put("GB", r.Europe);
        f813a.put("IE", r.Europe);
        f813a.put("NL", r.Europe);
        f813a.put("BE", r.Europe);
        f813a.put("LU", r.Europe);
        f813a.put("FR", r.Europe);
        f813a.put("RO", r.Europe);
        f813a.put("BG", r.Europe);
        f813a.put("RS", r.Europe);
        f813a.put("MK", r.Europe);
        f813a.put("AL", r.Europe);
        f813a.put("GR", r.Europe);
        f813a.put("SI", r.Europe);
        f813a.put("HR", r.Europe);
        f813a.put("IT", r.Europe);
        f813a.put("SM", r.Europe);
        f813a.put("MT", r.Europe);
        f813a.put("ES", r.Europe);
        f813a.put("PT", r.Europe);
        f813a.put("AD", r.Europe);
        f813a.put("CY", r.Europe);
        f813a.put("DK", r.Europe);
        f813a.put("RU", r.Russia);
        f813a.put("IN", r.India);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1116a() {
        return a() == 1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1117a(Context context) {
        return context != null && m1118a(context.getPackageName());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1118a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    private static r b(String str) {
        m1115a();
        return f813a.get(str.toUpperCase());
    }

    public static String b() {
        String strA = v.a("ro.miui.region", "");
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = m1119b(v.a("ro.product.country.region", ""));
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = v.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("get region from system, region = " + strA);
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String country = Locale.getDefault().getCountry();
        com.xiaomi.channel.commonutils.logger.b.m538a("locale.default.country = " + country);
        return country;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static String m1119b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m1120b() {
        return a() == 2;
    }

    public static boolean b(Context context) {
        if (context == null || !m1117a(context)) {
            return false;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath)) {
            File file = new File(absolutePath + "/debug_for_xmsf");
            if (file.exists() && !file.isDirectory()) {
                return true;
            }
        }
        return false;
    }

    public static String c() {
        return m1114a("ro.miui.ui.version.name");
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m1121c() {
        if (b < 0) {
            Object objA = bl.a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            b = 0;
            if (objA != null && (objA instanceof Boolean) && !((Boolean) Boolean.class.cast(objA)).booleanValue()) {
                b = 1;
            }
        }
        return b > 0;
    }

    public static boolean d() {
        return !r.China.name().equalsIgnoreCase(a(b()).name());
    }
}
