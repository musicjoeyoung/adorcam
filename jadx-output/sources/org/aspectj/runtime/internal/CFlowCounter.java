package org.aspectj.runtime.internal;

import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.ktx.BuildConfig;
import org.aspectj.runtime.internal.cflowstack.ThreadCounter;
import org.aspectj.runtime.internal.cflowstack.ThreadStackFactory;
import org.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl;
import org.aspectj.runtime.internal.cflowstack.ThreadStackFactoryImpl11;

/* JADX INFO: loaded from: classes2.dex */
public class CFlowCounter {
    private static ThreadStackFactory b;
    private ThreadCounter a = b.a();

    static {
        c();
    }

    private static String a(String str, String str2) {
        try {
            return System.getProperty(str, str2);
        } catch (SecurityException unused) {
            return str2;
        }
    }

    private static ThreadStackFactory a() {
        return new ThreadStackFactoryImpl();
    }

    private static ThreadStackFactory b() {
        return new ThreadStackFactoryImpl11();
    }

    private static void c() {
        String strA = a("aspectj.runtime.cflowstack.usethreadlocal", BuildConfig.VERSION_NAME);
        b = (!strA.equals(BuildConfig.VERSION_NAME) ? !(strA.equals("yes") || strA.equals("true")) : System.getProperty("java.class.version", IdManager.DEFAULT_VERSION_NAME).compareTo("46.0") < 0) ? a() : b();
    }
}
