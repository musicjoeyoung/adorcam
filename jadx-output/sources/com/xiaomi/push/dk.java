package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class dk {
    private static Boolean a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f200a;

    public static int a() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m720a() {
        return Build.MANUFACTURER + "|" + Build.VERSION.INCREMENTAL;
    }

    public static String a(Context context) {
        if (f200a == null) {
            String packageName = context.getPackageName();
            f200a = packageName + "|" + g.m874a(context, packageName);
        }
        return f200a;
    }

    public static String a(String str) {
        try {
            String str2 = str.split("#n")[0];
            if (str2.contains("android.os.DeadSystemException")) {
                return "android.os.DeadSystemException";
            }
            return str2.contains(Constants.COLON_SEPARATOR) ? str2.substring(0, str2.indexOf(Constants.COLON_SEPARATOR)) : str2;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m721a() {
        if (a == null) {
            a = Boolean.valueOf(!m.d());
        }
        return a.booleanValue();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m722a(Context context) {
        return com.xiaomi.push.service.at.a(context).a(hv.SdkExceptionMonitorSwitch.a(), true);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m723a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : de.f190a) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    public static String b(Context context) {
        String strA;
        com.xiaomi.push.service.n nVarM1231a = com.xiaomi.push.service.o.m1231a(context);
        if (nVarM1231a == null || TextUtils.isEmpty(nVarM1231a.f983a)) {
            strA = null;
        } else {
            String[] strArrSplit = nVarM1231a.f983a.split("@");
            if (strArrSplit.length > 0) {
                strA = "@-" + strArrSplit[0];
            } else {
                strA = null;
            }
        }
        if (TextUtils.isEmpty(strA)) {
            strA = j.a(context, true);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uniqueId", strA);
        } catch (Exception unused) {
        }
        if (jSONObject.length() > 0) {
            return com.xiaomi.push.service.bl.a(jSONObject.toString());
        }
        return null;
    }

    public static String b(String str) {
        try {
            String[] strArrSplit = str.replaceAll("\\t", "").split("\\n");
            StringBuilder sb = new StringBuilder();
            int length = strArrSplit.length;
            for (int i = 0; i < length; i++) {
                String strReplaceAll = strArrSplit[i].replaceAll("((java:)|(length=)|(index=)|(Index:)|(Size:))\\d+", "$1XX").replaceAll("\\$[0-9a-fA-F]{1,10}@[0-9a-fA-F]{1,10}|@[0-9a-fA-F]{1,10}|0x[0-9a-fA-F]{1,10}", "XX");
                strArrSplit[i] = strReplaceAll;
                sb.append(strReplaceAll);
                sb.append("#n");
            }
            return sb.toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
