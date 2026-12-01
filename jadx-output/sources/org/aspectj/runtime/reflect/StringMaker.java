package org.aspectj.runtime.reflect;

import java.lang.reflect.Modifier;
import kotlin.text.Typography;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
class StringMaker {
    static StringMaker g;
    static StringMaker h;
    static StringMaker i;
    boolean a = true;
    boolean b = true;
    boolean c = false;
    boolean d = false;
    boolean e = false;
    int f;

    static {
        StringMaker stringMaker = new StringMaker();
        g = stringMaker;
        stringMaker.a = true;
        stringMaker.b = false;
        stringMaker.c = false;
        stringMaker.d = false;
        stringMaker.e = true;
        stringMaker.f = 0;
        StringMaker stringMaker2 = new StringMaker();
        h = stringMaker2;
        stringMaker2.a = true;
        stringMaker2.b = true;
        stringMaker2.c = false;
        stringMaker2.d = false;
        stringMaker2.e = false;
        g.f = 1;
        StringMaker stringMaker3 = new StringMaker();
        i = stringMaker3;
        stringMaker3.a = false;
        stringMaker3.b = true;
        stringMaker3.c = false;
        stringMaker3.d = true;
        stringMaker3.e = false;
        stringMaker3.f = 2;
    }

    StringMaker() {
    }

    String a(int i2) {
        if (!this.d) {
            return "";
        }
        String string = Modifier.toString(i2);
        return string.length() == 0 ? "" : new StringBuffer().append(string).append(" ").toString();
    }

    public String a(Class cls) {
        return a(cls, cls.getName(), this.a);
    }

    public String a(Class cls, String str) {
        return a(cls, str, this.e);
    }

    String a(Class cls, String str, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (!cls.isArray()) {
            return z ? b(str).replace(Typography.dollar, '.') : str.replace(Typography.dollar, '.');
        }
        Class<?> componentType = cls.getComponentType();
        return new StringBuffer().append(a(componentType, componentType.getName(), z)).append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI).toString();
    }

    String a(String str) {
        int iLastIndexOf = str.lastIndexOf(45);
        return iLastIndexOf == -1 ? str : str.substring(iLastIndexOf + 1);
    }

    public void a(StringBuffer stringBuffer, Class[] clsArr) {
        String str;
        if (clsArr == null) {
            return;
        }
        if (this.b) {
            stringBuffer.append("(");
            c(stringBuffer, clsArr);
            str = ")";
        } else {
            str = clsArr.length == 0 ? "()" : "(..)";
        }
        stringBuffer.append(str);
    }

    String b(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(iLastIndexOf + 1);
    }

    public void b(StringBuffer stringBuffer, Class[] clsArr) {
        if (!this.c || clsArr == null || clsArr.length == 0) {
            return;
        }
        stringBuffer.append(" throws ");
        c(stringBuffer, clsArr);
    }

    public void c(StringBuffer stringBuffer, Class[] clsArr) {
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            if (i2 > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(a(clsArr[i2]));
        }
    }
}
