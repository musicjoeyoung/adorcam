package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class af {
    private static int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final String f81a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final boolean f82a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static boolean e;
    public static final boolean f;
    public static final boolean g;

    static {
        int i;
        String str = ai.b ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f81a = str;
        boolean zContains = str.contains("2A2FE0D7");
        f82a = zContains;
        b = zContains || "DEBUG".equalsIgnoreCase(str);
        c = "LOGABLE".equalsIgnoreCase(str);
        d = str.contains("YY");
        e = str.equalsIgnoreCase("TEST");
        f = "BETA".equalsIgnoreCase(str);
        g = str.startsWith("RC");
        a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else {
            if (!str.equalsIgnoreCase("ONEBOX")) {
                a = 1;
                return;
            }
            i = 3;
        }
        a = i;
    }

    public static int a() {
        return a;
    }

    public static void a(int i) {
        a = i;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m610a() {
        return a == 2;
    }

    public static boolean b() {
        return a == 3;
    }
}
