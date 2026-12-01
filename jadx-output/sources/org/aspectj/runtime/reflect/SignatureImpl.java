package org.aspectj.runtime.reflect;

import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.util.StringTokenizer;
import org.aspectj.lang.Signature;

/* JADX INFO: loaded from: classes2.dex */
abstract class SignatureImpl implements Signature {
    private static boolean h = true;
    int a;
    String b;
    String c;
    Class d;
    Cache e;
    private String f;
    ClassLoader g = null;

    private interface Cache {
        void a(int i, String str);

        String get(int i);
    }

    private static final class CacheImpl implements Cache {
        private SoftReference a;

        public CacheImpl() {
            b();
        }

        private String[] a() {
            return (String[]) this.a.get();
        }

        private String[] b() {
            String[] strArr = new String[3];
            this.a = new SoftReference(strArr);
            return strArr;
        }

        @Override // org.aspectj.runtime.reflect.SignatureImpl.Cache
        public void a(int i, String str) {
            String[] strArrA = a();
            if (strArrA == null) {
                strArrA = b();
            }
            strArrA[i] = str;
        }

        @Override // org.aspectj.runtime.reflect.SignatureImpl.Cache
        public String get(int i) {
            String[] strArrA = a();
            if (strArrA == null) {
                return null;
            }
            return strArrA[i];
        }
    }

    SignatureImpl(int i, String str, Class cls) {
        this.a = i;
        this.b = str;
        this.d = cls;
    }

    private ClassLoader c() {
        if (this.g == null) {
            this.g = getClass().getClassLoader();
        }
        return this.g;
    }

    int a(int i) {
        return Integer.parseInt(b(i), 16);
    }

    public Class a() {
        if (this.d == null) {
            this.d = c(2);
        }
        return this.d;
    }

    protected abstract String a(StringMaker stringMaker);

    public String b() {
        if (this.c == null) {
            this.c = a().getName();
        }
        return this.c;
    }

    String b(int i) {
        int iIndexOf = this.f.indexOf(45);
        int i2 = 0;
        while (true) {
            int i3 = i - 1;
            if (i <= 0) {
                break;
            }
            i2 = iIndexOf + 1;
            iIndexOf = this.f.indexOf(45, i2);
            i = i3;
        }
        if (iIndexOf == -1) {
            iIndexOf = this.f.length();
        }
        return this.f.substring(i2, iIndexOf);
    }

    String b(StringMaker stringMaker) {
        String strA;
        if (h) {
            Cache cache = this.e;
            if (cache == null) {
                try {
                    this.e = new CacheImpl();
                } catch (Throwable unused) {
                    h = false;
                }
                strA = null;
            } else {
                strA = cache.get(stringMaker.f);
            }
        } else {
            strA = null;
        }
        if (strA == null) {
            strA = a(stringMaker);
        }
        if (h) {
            this.e.a(stringMaker.f, strA);
        }
        return strA;
    }

    Class c(int i) {
        return Factory.a(b(i), c());
    }

    public int d() {
        if (this.a == -1) {
            this.a = a(0);
        }
        return this.a;
    }

    Class[] d(int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(b(i), Constants.COLON_SEPARATOR);
        int iCountTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[iCountTokens];
        for (int i2 = 0; i2 < iCountTokens; i2++) {
            clsArr[i2] = Factory.a(stringTokenizer.nextToken(), c());
        }
        return clsArr;
    }

    public String e() {
        if (this.b == null) {
            this.b = b(1);
        }
        return this.b;
    }

    public final String toString() {
        return b(StringMaker.h);
    }
}
