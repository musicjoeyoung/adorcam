package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static String a = null;
    private static String b = null;
    private static String c = "";
    private static String d;
    private static String e;
    private static final String f = String.valueOf((char) 2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f793a = {"--", "a-", "u-", "v-", "o-", "g-"};
    private static String g = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile boolean f792a = false;

    private static double a(double d2) {
        int i = 1;
        while (true) {
            double d3 = i;
            if (d3 >= d2) {
                return d3;
            }
            i <<= 1;
        }
    }

    private static float a(int i) {
        float f2 = (((((i + 102400) / 524288) + 1) * 524288) / 1024.0f) / 1024.0f;
        double d2 = f2;
        return d2 > 0.5d ? (float) Math.ceil(d2) : f2;
    }

    public static int a() {
        Object objA = bl.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (objA == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(objA)).intValue();
    }

    private static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int length = str.length();
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt = (iCharAt * 31) + str.charAt(i);
        }
        return iCharAt;
    }

    private static long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m1084a() {
        return a(b()) + "GB";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m1085a(int i) {
        if (i > 0) {
            String[] strArr = f793a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f793a[0];
    }

    public static String a(Context context) {
        try {
            return k.a(context).a();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m538a("failure to get gaid:" + e2.getMessage());
            return null;
        }
    }

    public static String a(Context context, boolean z) {
        String strF;
        int i;
        if (d == null) {
            String strE = e(context);
            if (m.d()) {
                strF = "";
            } else {
                strF = z ? f(context) : o(context);
            }
            String strD = d(context);
            if (Build.VERSION.SDK_INT >= 26 && b(strF) && b(strD)) {
                String strMo620a = bb.a(context).mo620a();
                if (TextUtils.isEmpty(strMo620a)) {
                    String strN = n(context);
                    if (TextUtils.isEmpty(strN)) {
                        String strMo622b = bb.a(context).mo622b();
                        if (TextUtils.isEmpty(strMo622b)) {
                            i = 5;
                        } else {
                            strE = strMo622b;
                            i = 4;
                        }
                    } else {
                        strE = strN;
                        i = 3;
                    }
                } else {
                    strE = strMo620a + strE;
                    i = 2;
                }
            } else {
                strE = strF + strE + strD;
                i = 1;
            }
            com.xiaomi.channel.commonutils.logger.b.b("devid rule select:" + i);
            if (i == 3) {
                d = strE;
            } else {
                d = m1085a(i) + bq.b(strE);
            }
            b(context, d);
        }
        return d;
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g = str;
        y yVarA = null;
        try {
            if (m1092c(context)) {
                File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                if (file.exists() && file.isFile()) {
                    file.delete();
                }
                File file2 = new File(file, ".vdevid");
                yVarA = y.a(context, file2);
                ac.m607a(file2);
                ac.a(file2, g);
            }
            ac.a(new File(context.getFilesDir(), ".vdevid"), g);
        } catch (IOException unused) {
            com.xiaomi.channel.commonutils.logger.b.m538a("update vdevid failure.");
        } finally {
            if (yVarA != null) {
                yVarA.a();
            }
        }
    }

    public static void a(Context context, Map<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        String strN = n(context);
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        map.put("local_virt_devid", strN);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1086a(int i) {
        Integer num = (Integer) bl.a("android.os.UserHandle", "getUserId", Integer.valueOf(i));
        return num != null && num.intValue() == 999;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1087a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1088a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = f793a;
            if (i >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    public static int b() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        String[] strArrSplit;
        int i = 0;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                    try {
                        String line = bufferedReader.readLine();
                        if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("\\s+")) != null && strArrSplit.length >= 2 && TextUtils.isDigitsOnly(strArrSplit[1])) {
                            i = Integer.parseInt(strArrSplit[1]);
                        }
                        bufferedReader.close();
                    } catch (Exception unused) {
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return i;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (Exception unused4) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static String m1089b() {
        return a(((a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    public static String b(Context context) throws Throwable {
        y yVarA = null;
        if (!m1092c(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        String strA = ac.a(new File(context.getFilesDir(), ".vdevid"));
        g = strA;
        if (!TextUtils.isEmpty(strA)) {
            return g;
        }
        try {
            File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
            yVarA = y.a(context, file);
            g = "";
            String strA2 = ac.a(file);
            if (strA2 != null) {
                g = strA2;
            }
            return g;
        } catch (IOException unused) {
            com.xiaomi.channel.commonutils.logger.b.m538a("getVDevID failure.");
            return g;
        } finally {
            if (yVarA != null) {
                yVarA.a();
            }
        }
    }

    private static void b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        y yVarA = null;
        try {
            try {
                if (m1092c(context)) {
                    File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                    File file2 = new File(file, ".vdevidlocal");
                    if (file2.exists() && file2.isFile()) {
                        com.xiaomi.channel.commonutils.logger.b.b("vdr exists, not rewrite.");
                        return;
                    }
                    yVarA = y.a(context, file2);
                    ac.m607a(file2);
                    ac.a(file2, d + f + a(d));
                    com.xiaomi.channel.commonutils.logger.b.b("lvdd write succ.");
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m538a("not support write lvdd.");
                }
                if (yVarA == null) {
                    return;
                }
            } catch (IOException unused) {
                com.xiaomi.channel.commonutils.logger.b.m538a("write lvdd failure.");
                if (0 == 0) {
                    return;
                }
            }
            yVarA.a();
        } catch (Throwable th) {
            if (0 != 0) {
                yVarA.a();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m1090b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    private static boolean b(String str) {
        if (str == null) {
            return true;
        }
        String strTrim = str.trim();
        return strTrim.length() == 0 || strTrim.equalsIgnoreCase("null") || strTrim.equalsIgnoreCase(EnvironmentCompat.MEDIA_UNKNOWN);
    }

    private static int c() {
        return Build.VERSION.SDK_INT < 29 ? 10 : 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static String m1091c() {
        return b() + "KB";
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.xiaomi.push.y] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    public static String c(Context context) throws Throwable {
        y yVarA;
        String strA;
        ?? r1 = 0;
        if (!m1092c(context) || f792a) {
            return null;
        }
        f792a = true;
        ?? filesDir = context.getFilesDir();
        String strA2 = ac.a(new File((File) filesDir, ".vdevid"));
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
                yVarA = y.a(context, file);
                try {
                    strA = ac.a(file);
                    if (yVarA != null) {
                        yVarA.a();
                    }
                } catch (IOException unused) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("check id failure.");
                    if (yVarA != null) {
                        yVarA.a();
                    }
                    strA = null;
                }
            } catch (Throwable th) {
                th = th;
                r1 = filesDir;
                if (r1 != 0) {
                    r1.a();
                }
                throw th;
            }
        } catch (IOException unused2) {
            yVarA = null;
        } catch (Throwable th2) {
            th = th2;
            if (r1 != 0) {
                r1.a();
            }
            throw th;
        }
        filesDir = TextUtils.isEmpty(strA2);
        if (filesDir != 0) {
            com.xiaomi.channel.commonutils.logger.b.m538a("empty local vid");
            return "F*";
        }
        g = strA2;
        if (TextUtils.isEmpty(strA) || strA.length() > 128) {
            a(context, strA2);
        } else if (!TextUtils.equals(strA2, strA)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("vid changed, need sync");
            return strA;
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private static boolean m1092c(Context context) {
        if (Build.VERSION.SDK_INT >= 29 || !n.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") || m.m1116a()) {
            return false;
        }
        boolean z = Build.VERSION.SDK_INT >= 26;
        return !z ? w.m1241a(context) : z;
    }

    private static boolean c(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && bq.m656b(str) && !bq.c(str);
    }

    public static String d() {
        return (a(Environment.getDataDirectory()) / 1024) + "KB";
    }

    public static String d(Context context) {
        if (!m1093d(context)) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        return (String) bl.a("android.os.Build", "getSerial", (Object[]) null);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private static boolean m1093d(Context context) {
        String packageName = context.getPackageName();
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", packageName) == 0 || context.getPackageManager().checkPermission("android.permission.READ_PRIVILEGED_PHONE_STATE", packageName) == 0;
    }

    public static String e(Context context) {
        String str = b;
        if (str != null) {
            return str;
        }
        try {
            b = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("failure to get androidId: " + th);
        }
        return b;
    }

    public static String f(Context context) {
        int iC = c();
        String strG = g(context);
        while (strG == null) {
            int i = iC - 1;
            if (iC <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strG = g(context);
            iC = i;
        }
        return strG;
    }

    public static String g(Context context) {
        String deviceId;
        Object objA;
        Object objA2;
        Object objA3;
        if (m.d()) {
            return "";
        }
        String str = a;
        if (str != null) {
            return str;
        }
        try {
            if (m1093d(context)) {
                deviceId = (!m.m1116a() || (objA2 = bl.a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (objA3 = bl.a(objA2, "getMiuiDeviceId", new Object[0])) == null || !(objA3 instanceof String)) ? null : (String) String.class.cast(objA3);
                if (deviceId == null) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (Build.VERSION.SDK_INT < 26) {
                        deviceId = telephonyManager.getDeviceId();
                    } else {
                        if (1 == telephonyManager.getPhoneType()) {
                            objA = bl.a((Object) telephonyManager, "getImei", (Object[]) null);
                        } else if (2 == telephonyManager.getPhoneType()) {
                            objA = bl.a((Object) telephonyManager, "getMeid", (Object[]) null);
                        }
                        deviceId = (String) objA;
                    }
                }
            } else {
                deviceId = null;
            }
            if (!c(deviceId)) {
                return "";
            }
            a = deviceId;
            return deviceId;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("failure to get id:" + th);
            return null;
        }
    }

    public static String h(Context context) {
        int iC = c();
        String strJ = j(context);
        while (strJ == null) {
            int i = iC - 1;
            if (iC <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strJ = j(context);
            iC = i;
        }
        return strJ;
    }

    public static String i(Context context) {
        Object objA;
        if (m.d() || Build.VERSION.SDK_INT < 22) {
            return "";
        }
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        g(context);
        if (TextUtils.isEmpty(a)) {
            return "";
        }
        try {
            if (m1093d(context)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                Integer num = (Integer) bl.a((Object) telephonyManager, "getPhoneCount", new Object[0]);
                if (num != null && num.intValue() > 1) {
                    String str = null;
                    for (int i = 0; i < num.intValue(); i++) {
                        if (Build.VERSION.SDK_INT < 26) {
                            objA = bl.a((Object) telephonyManager, "getDeviceId", Integer.valueOf(i));
                        } else if (1 == telephonyManager.getPhoneType()) {
                            objA = bl.a((Object) telephonyManager, "getImei", Integer.valueOf(i));
                        } else {
                            if (2 == telephonyManager.getPhoneType()) {
                                objA = bl.a((Object) telephonyManager, "getMeid", Integer.valueOf(i));
                            }
                            if (TextUtils.isEmpty(str) && !TextUtils.equals(a, str) && c(str)) {
                                c += str + Constants.ACCEPT_TIME_SEPARATOR_SP;
                            }
                        }
                        str = (String) objA;
                        if (TextUtils.isEmpty(str)) {
                        }
                    }
                    int length = c.length();
                    if (length > 0) {
                        c = c.substring(0, length - 1);
                    }
                    return c;
                }
            }
            return "";
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m538a("failure to get ids: " + e2);
            return "";
        }
    }

    public static String j(Context context) {
        i(context);
        String str = "";
        if (TextUtils.isEmpty(c)) {
            return "";
        }
        for (String str2 : c.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (c(str2)) {
                str = str + bq.a(str2) + Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    public static synchronized String k(Context context) {
        String str = e;
        if (str != null) {
            return str;
        }
        String strB = bq.b(e(context) + d(context));
        e = strB;
        return strB;
    }

    public static synchronized String l(Context context) {
        return bq.b(e(context) + ((String) null));
    }

    public static String m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    private static String n(Context context) throws Throwable {
        String str;
        y yVar = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str2 = null;
        yVar = null;
        y yVar2 = null;
        try {
            if (!m1092c(context)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("not support read lvdd.");
                return null;
            }
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevidlocal");
                if (file.exists() && file.isFile()) {
                    y yVarA = y.a(context, file);
                    try {
                        String strA = ac.a(file);
                        if (!TextUtils.isEmpty(strA)) {
                            String[] strArrSplit = strA.split(f);
                            if (strArrSplit.length == 2) {
                                String str3 = strArrSplit[0];
                                try {
                                    if (a(str3) == Integer.parseInt(strArrSplit[1])) {
                                        str2 = str3;
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        }
                        if (TextUtils.isEmpty(str2)) {
                            ac.m607a(file);
                            com.xiaomi.channel.commonutils.logger.b.b("lvdd content invalid, remove it.");
                        }
                        String str4 = str2;
                        yVar2 = yVarA;
                        str = str4;
                    } catch (IOException unused2) {
                        String str5 = str2;
                        yVar2 = yVarA;
                        str = str5;
                        com.xiaomi.channel.commonutils.logger.b.m538a("get lvdd failure.");
                        if (yVar2 != null) {
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        yVar = yVarA;
                        if (yVar != null) {
                            yVar.a();
                        }
                        throw th;
                    }
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("lvdf not exists");
                    str = null;
                }
                if (yVar2 != null) {
                    yVar2.a();
                }
            } catch (IOException unused3) {
                str = null;
            }
            return str;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String o(Context context) {
        int iC = c();
        String strG = g(context);
        while (TextUtils.isEmpty(strG)) {
            int i = iC - 1;
            if (iC <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strG = g(context);
            iC = i;
        }
        return strG;
    }
}
