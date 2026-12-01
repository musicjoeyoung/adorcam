package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes3.dex */
class aw implements av, InvocationHandler {
    private static final String[][] a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f104a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Class f106a = null;
    private Class b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Method f108a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Method f109b = null;
    private Method c = null;
    private Method d = null;
    private Method e = null;
    private Method f = null;
    private Method g = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f107a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f102a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile long f103a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile a f105a = null;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Boolean f110a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f111a;
        String b;
        String c;
        String d;

        private a() {
            this.f110a = null;
            this.f111a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }

        boolean a() {
            if (!TextUtils.isEmpty(this.f111a) || !TextUtils.isEmpty(this.b) || !TextUtils.isEmpty(this.c) || !TextUtils.isEmpty(this.d)) {
                this.f110a = true;
            }
            return this.f110a != null;
        }
    }

    public aw(Context context) {
        this.f104a = context.getApplicationContext();
        a(context);
        b(context);
    }

    private static Class<?> a(Context context, String str) {
        try {
            return w.a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static <T> T a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            T t = (T) method.invoke(obj, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a() {
        synchronized (this.f107a) {
            try {
                this.f107a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    private void a(Context context) {
        Class<?> clsA = a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i = 0;
        while (true) {
            String[][] strArr = a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            Class<?> clsA2 = a(context, strArr2[0]);
            Class<?> clsA3 = a(context, strArr2[1]);
            if (clsA2 != null && clsA3 != null) {
                b("found class in index " + i);
                cls2 = clsA3;
                cls = clsA2;
                break;
            }
            i++;
            cls2 = clsA3;
            cls = clsA2;
        }
        this.f106a = clsA;
        this.f108a = a(clsA, "InitSdk", (Class<?>[]) new Class[]{Context.class, cls});
        this.b = cls;
        this.f109b = a(cls2, "getUDID", (Class<?>[]) new Class[0]);
        this.c = a(cls2, "getOAID", (Class<?>[]) new Class[0]);
        this.d = a(cls2, "getVAID", (Class<?>[]) new Class[0]);
        this.e = a(cls2, "getAAID", (Class<?>[]) new Class[0]);
        this.f = a(cls2, "isSupported", (Class<?>[]) new Class[0]);
        this.g = a(cls2, "shutDown", (Class<?>[]) new Class[0]);
    }

    private void a(String str) {
        if (this.f105a != null) {
            return;
        }
        long j = this.f103a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
        int i = this.f102a;
        if (jElapsedRealtime > 3000 && i < 3) {
            synchronized (this.f107a) {
                if (this.f103a == j && this.f102a == i) {
                    b("retry, current count is " + i);
                    this.f102a = this.f102a + 1;
                    b(this.f104a);
                    long j2 = this.f103a;
                    jElapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j2);
                    j = j2;
                }
            }
        }
        if (this.f105a != null || j < 0 || jElapsedRealtime > 3000 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f107a) {
            if (this.f105a == null) {
                try {
                    b(str + " wait...");
                    this.f107a.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    private static boolean a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }

    private void b(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = -jElapsedRealtime;
        Class cls = this.b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                a(this.f108a, this.f106a.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.b}, this));
            } catch (Throwable th) {
                b("call init sdk error:" + th);
                jElapsedRealtime = j;
            }
        } else {
            jElapsedRealtime = j;
        }
        this.f103a = jElapsedRealtime;
    }

    private static void b(String str) {
        com.xiaomi.channel.commonutils.logger.b.m538a("mdid:" + str);
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public String mo620a() {
        a("getUDID");
        if (this.f105a == null) {
            return null;
        }
        return this.f105a.f111a;
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public boolean mo621a() {
        a("isSupported");
        return this.f105a != null && Boolean.TRUE.equals(this.f105a.f110a);
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: b */
    public String mo622b() {
        a("getOAID");
        if (this.f105a == null) {
            return null;
        }
        return this.f105a.b;
    }

    @Override // com.xiaomi.push.av
    public String c() {
        a("getVAID");
        if (this.f105a == null) {
            return null;
        }
        return this.f105a.c;
    }

    @Override // com.xiaomi.push.av
    public String d() {
        a("getAAID");
        if (this.f105a == null) {
            return null;
        }
        return this.f105a.d;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f103a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            a aVar = new a();
            for (Object obj2 : objArr) {
                if (obj2 != null && !a(obj2)) {
                    aVar.f111a = (String) a(this.f109b, obj2, new Object[0]);
                    aVar.b = (String) a(this.c, obj2, new Object[0]);
                    aVar.c = (String) a(this.d, obj2, new Object[0]);
                    aVar.d = (String) a(this.e, obj2, new Object[0]);
                    aVar.f110a = (Boolean) a(this.f, obj2, new Object[0]);
                    a(this.g, obj2, new Object[0]);
                    if (aVar.a()) {
                        StringBuilder sb = new StringBuilder("has get succ, check duplicate:");
                        sb.append(this.f105a != null);
                        b(sb.toString());
                        synchronized (aw.class) {
                            if (this.f105a == null) {
                                this.f105a = aVar;
                            }
                        }
                        break;
                    }
                }
            }
        }
        a();
        return null;
    }
}
