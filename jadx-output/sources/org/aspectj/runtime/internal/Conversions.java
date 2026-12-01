package org.aspectj.runtime.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class Conversions {
    private Conversions() {
    }

    public static Object a(double d) {
        return new Double(d);
    }

    public static Object a(float f) {
        return new Float(f);
    }

    public static Object a(int i) {
        return new Integer(i);
    }

    public static Object a(long j) {
        return new Long(j);
    }

    public static Object a(boolean z) {
        return new Boolean(z);
    }
}
