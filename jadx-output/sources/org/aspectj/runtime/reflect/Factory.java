package org.aspectj.runtime.reflect;

import com.gsls.gt.GT;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Hashtable;
import java.util.StringTokenizer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.reflect.MethodSignature;
import org.aspectj.lang.reflect.SourceLocation;

/* JADX INFO: loaded from: classes2.dex */
public final class Factory {
    static Hashtable e;
    private static Object[] f;
    static /* synthetic */ Class g;
    Class a;
    ClassLoader b;
    String c;
    int d = 0;

    static {
        Hashtable hashtable = new Hashtable();
        e = hashtable;
        hashtable.put("void", Void.TYPE);
        e.put("boolean", Boolean.TYPE);
        e.put(GT.Annotations.GT_Object.TYPE.BYTE, Byte.TYPE);
        e.put(GT.Annotations.GT_Object.TYPE.CHAR, Character.TYPE);
        e.put(GT.Annotations.GT_Object.TYPE.SHORT, Short.TYPE);
        e.put(GT.Annotations.GT_Object.TYPE.INT, Integer.TYPE);
        e.put(GT.Annotations.GT_Object.TYPE.LONG, Long.TYPE);
        e.put("float", Float.TYPE);
        e.put(GT.Annotations.GT_Object.TYPE.DOUBLE, Double.TYPE);
        f = new Object[0];
    }

    public Factory(String str, Class cls) {
        this.c = str;
        this.a = cls;
        this.b = cls.getClassLoader();
    }

    static /* synthetic */ Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    static Class a(String str, ClassLoader classLoader) {
        if (str.equals("*")) {
            return null;
        }
        Class cls = (Class) e.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return classLoader == null ? Class.forName(str) : Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            Class cls2 = g;
            if (cls2 != null) {
                return cls2;
            }
            Class clsA = a("java.lang.ClassNotFoundException");
            g = clsA;
            return clsA;
        }
    }

    public static JoinPoint a(JoinPoint.StaticPart staticPart, Object obj, Object obj2) {
        return new JoinPointImpl(staticPart, obj, obj2, f);
    }

    public static JoinPoint a(JoinPoint.StaticPart staticPart, Object obj, Object obj2, Object obj3) {
        return new JoinPointImpl(staticPart, obj, obj2, new Object[]{obj3});
    }

    public JoinPoint.StaticPart a(String str, Signature signature, int i) {
        int i2 = this.d;
        this.d = i2 + 1;
        return new JoinPointImpl.StaticPartImpl(i2, str, signature, a(i, -1));
    }

    public MethodSignature a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i = Integer.parseInt(str, 16);
        Class clsA = a(str3, this.b);
        StringTokenizer stringTokenizer = new StringTokenizer(str4, Constants.COLON_SEPARATOR);
        int iCountTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[iCountTokens];
        for (int i2 = 0; i2 < iCountTokens; i2++) {
            clsArr[i2] = a(stringTokenizer.nextToken(), this.b);
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str5, Constants.COLON_SEPARATOR);
        int iCountTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[iCountTokens2];
        for (int i3 = 0; i3 < iCountTokens2; i3++) {
            strArr[i3] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str6, Constants.COLON_SEPARATOR);
        int iCountTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[iCountTokens3];
        for (int i4 = 0; i4 < iCountTokens3; i4++) {
            clsArr2[i4] = a(stringTokenizer3.nextToken(), this.b);
        }
        return new MethodSignatureImpl(i, str2, clsA, clsArr, strArr, clsArr2, a(str7, this.b));
    }

    public SourceLocation a(int i, int i2) {
        return new SourceLocationImpl(this.a, this.c, i);
    }
}
