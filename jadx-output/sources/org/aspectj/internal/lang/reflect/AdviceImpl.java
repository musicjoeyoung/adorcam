package org.aspectj.internal.lang.reflect;

import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import org.aspectj.lang.annotation.AdviceName;
import org.aspectj.lang.reflect.Advice;
import org.aspectj.lang.reflect.AdviceKind;
import org.aspectj.lang.reflect.AjType;
import org.aspectj.lang.reflect.AjTypeSystem;
import org.aspectj.lang.reflect.PointcutExpression;

/* JADX INFO: loaded from: classes2.dex */
public class AdviceImpl implements Advice {
    private final AdviceKind a;
    private final Method b;
    private PointcutExpression c;
    private boolean d;
    private AjType[] e;
    private AjType[] f;

    /* JADX INFO: renamed from: org.aspectj.internal.lang.reflect.AdviceImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdviceKind.values().length];
            a = iArr;
            try {
                iArr[AdviceKind.AFTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AdviceKind.AFTER_RETURNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AdviceKind.AFTER_THROWING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AdviceKind.AROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[AdviceKind.BEFORE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public AjType<?>[] a() {
        if (this.f == null) {
            Class<?>[] exceptionTypes = this.b.getExceptionTypes();
            this.f = new AjType[exceptionTypes.length];
            for (int i = 0; i < exceptionTypes.length; i++) {
                this.f[i] = AjTypeSystem.a(exceptionTypes[i]);
            }
        }
        return this.f;
    }

    public AdviceKind b() {
        return this.a;
    }

    public String c() {
        String name = this.b.getName();
        if (!name.startsWith("ajc$")) {
            return name;
        }
        AdviceName adviceName = (AdviceName) this.b.getAnnotation(AdviceName.class);
        return adviceName != null ? adviceName.value() : "";
    }

    public AjType<?>[] d() {
        if (this.e == null) {
            Class<?>[] parameterTypes = this.b.getParameterTypes();
            int i = 0;
            int i2 = 0;
            for (Class<?> cls : parameterTypes) {
                if (cls.getPackage().getName().equals("org.aspectj.runtime.internal")) {
                    i2++;
                }
            }
            this.e = new AjType[parameterTypes.length - i2];
            while (true) {
                AjType[] ajTypeArr = this.e;
                if (i >= ajTypeArr.length) {
                    break;
                }
                ajTypeArr[i] = AjTypeSystem.a(parameterTypes[i]);
                i++;
            }
        }
        return this.e;
    }

    public PointcutExpression e() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00da A[SYNTHETIC] */
    public String toString() {
        String str;
        AjType<?>[] ajTypeArrD;
        int length;
        int i;
        int i2;
        int i3;
        AjType<?>[] ajTypeArrA;
        StringBuffer stringBuffer = new StringBuffer();
        if (c().length() > 0) {
            stringBuffer.append("@AdviceName(\"");
            stringBuffer.append(c());
            stringBuffer.append("\") ");
        }
        if (b() == AdviceKind.AROUND) {
            stringBuffer.append(this.b.getGenericReturnType().toString());
            stringBuffer.append(" ");
        }
        int i4 = AnonymousClass1.a[b().ordinal()];
        if (i4 == 1 || i4 == 2 || i4 == 3) {
            str = "after(";
        } else {
            if (i4 != 4) {
                if (i4 == 5) {
                    str = "before(";
                }
                ajTypeArrD = d();
                length = ajTypeArrD.length;
                if (this.d) {
                    length--;
                }
                i = 0;
                i2 = 0;
                while (i2 < length) {
                    stringBuffer.append(ajTypeArrD[i2].a());
                    i2++;
                    if (i2 < length) {
                        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                stringBuffer.append(") ");
                i3 = AnonymousClass1.a[b().ordinal()];
                if (i3 != 2) {
                    if (i3 == 3) {
                    }
                    ajTypeArrA = a();
                    if (ajTypeArrA.length > 0) {
                        stringBuffer.append("throws ");
                        while (i < ajTypeArrA.length) {
                            stringBuffer.append(ajTypeArrA[i].a());
                            i++;
                            if (i < ajTypeArrA.length) {
                                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        stringBuffer.append(" ");
                    }
                    stringBuffer.append(": ");
                    stringBuffer.append(e().a());
                    return stringBuffer.toString();
                }
                stringBuffer.append("returning");
                if (this.d) {
                    stringBuffer.append("(");
                    stringBuffer.append(ajTypeArrD[length - 1].a());
                    stringBuffer.append(") ");
                }
                stringBuffer.append("throwing");
                if (this.d) {
                    stringBuffer.append("(");
                    stringBuffer.append(ajTypeArrD[length - 1].a());
                    stringBuffer.append(") ");
                }
                ajTypeArrA = a();
                if (ajTypeArrA.length > 0) {
                    stringBuffer.append("throws ");
                    while (i < ajTypeArrA.length) {
                        stringBuffer.append(ajTypeArrA[i].a());
                        i++;
                        if (i < ajTypeArrA.length) {
                            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    stringBuffer.append(" ");
                }
                stringBuffer.append(": ");
                stringBuffer.append(e().a());
                return stringBuffer.toString();
            }
            str = "around(";
        }
        stringBuffer.append(str);
        ajTypeArrD = d();
        length = ajTypeArrD.length;
        if (this.d) {
            length--;
        }
        i = 0;
        i2 = 0;
        while (i2 < length) {
            stringBuffer.append(ajTypeArrD[i2].a());
            i2++;
            if (i2 < length) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        stringBuffer.append(") ");
        i3 = AnonymousClass1.a[b().ordinal()];
        if (i3 != 2) {
            if (i3 == 3) {
            }
            ajTypeArrA = a();
            if (ajTypeArrA.length > 0) {
                stringBuffer.append("throws ");
                while (i < ajTypeArrA.length) {
                    stringBuffer.append(ajTypeArrA[i].a());
                    i++;
                    if (i < ajTypeArrA.length) {
                        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                stringBuffer.append(" ");
            }
            stringBuffer.append(": ");
            stringBuffer.append(e().a());
            return stringBuffer.toString();
        }
        stringBuffer.append("returning");
        if (this.d) {
            stringBuffer.append("(");
            stringBuffer.append(ajTypeArrD[length - 1].a());
            stringBuffer.append(") ");
        }
        stringBuffer.append("throwing");
        if (this.d) {
            stringBuffer.append("(");
            stringBuffer.append(ajTypeArrD[length - 1].a());
            stringBuffer.append(") ");
        }
        ajTypeArrA = a();
        if (ajTypeArrA.length > 0) {
            stringBuffer.append("throws ");
            while (i < ajTypeArrA.length) {
                stringBuffer.append(ajTypeArrA[i].a());
                i++;
                if (i < ajTypeArrA.length) {
                    stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            stringBuffer.append(" ");
        }
        stringBuffer.append(": ");
        stringBuffer.append(e().a());
        return stringBuffer.toString();
    }
}
