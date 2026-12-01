package org.aspectj.lang;

/* JADX INFO: loaded from: classes2.dex */
public class Aspects14 {
    private static final Object[] a;
    static /* synthetic */ Class b;
    static /* synthetic */ Class c;

    static {
        if (b == null) {
            b = a("java.lang.Object");
        }
        if (c == null) {
            c = a("java.lang.Class");
        }
        a = new Object[0];
    }

    static /* synthetic */ Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }
}
