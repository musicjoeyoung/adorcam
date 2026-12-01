package org.aspectj.internal.lang.reflect;

import org.aspectj.lang.reflect.DeclareAnnotation;
import org.aspectj.lang.reflect.SignaturePattern;
import org.aspectj.lang.reflect.TypePattern;

/* JADX INFO: loaded from: classes2.dex */
public class DeclareAnnotationImpl implements DeclareAnnotation {
    private String a;
    private DeclareAnnotation.Kind b;
    private TypePattern c;
    private SignaturePattern d;

    /* JADX INFO: renamed from: org.aspectj.internal.lang.reflect.DeclareAnnotationImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DeclareAnnotation.Kind.values().length];
            a = iArr;
            try {
                iArr[DeclareAnnotation.Kind.Type.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DeclareAnnotation.Kind.Method.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DeclareAnnotation.Kind.Field.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DeclareAnnotation.Kind.Constructor.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public String a() {
        return this.a;
    }

    public DeclareAnnotation.Kind b() {
        return this.b;
    }

    public SignaturePattern c() {
        return this.d;
    }

    public TypePattern d() {
        return this.c;
    }

    public String toString() {
        String strA;
        String str;
        StringBuffer stringBuffer = new StringBuffer("declare @");
        int i = AnonymousClass1.a[b().ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "method : ";
            } else {
                if (i != 3) {
                    if (i == 4) {
                        str = "constructor : ";
                    }
                    stringBuffer.append(" : ");
                    stringBuffer.append(a());
                    return stringBuffer.toString();
                }
                str = "field : ";
            }
            stringBuffer.append(str);
            strA = c().a();
        } else {
            stringBuffer.append("type : ");
            strA = d().a();
        }
        stringBuffer.append(strA);
        stringBuffer.append(" : ");
        stringBuffer.append(a());
        return stringBuffer.toString();
    }
}
