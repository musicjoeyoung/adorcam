package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class dc {
    public static int a(Context context, int i) {
        int iA = hb.a(context);
        if (-1 == iA) {
            return -1;
        }
        return (i * (iA == 0 ? 13 : 11)) / 10;
    }

    public static int a(hq hqVar) {
        return ev.a(hqVar.a());
    }

    public static int a(jb jbVar, hq hqVar) {
        int iA;
        switch (dd.a[hqVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return ev.a(hqVar.a());
            case 11:
                iA = ev.a(hqVar.a());
                if (jbVar != null) {
                    try {
                        if (jbVar instanceof ih) {
                            String str = ((ih) jbVar).f588d;
                            if (!TextUtils.isEmpty(str) && ev.a(ev.m820a(str)) != -1) {
                                iA = ev.a(ev.m820a(str));
                            }
                        } else if (jbVar instanceof ip) {
                            String str2 = ((ip) jbVar).f647d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (ev.a(ev.m820a(str2)) != -1) {
                                    iA = ev.a(ev.m820a(str2));
                                }
                                if (ia.UploadTinyData.equals(ev.m820a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Notification type error");
                        return iA;
                    }
                }
                break;
            case 12:
                iA = ev.a(hqVar.a());
                if (jbVar != null) {
                    try {
                        if (jbVar instanceof il) {
                            String strB = ((il) jbVar).b();
                            if (!TextUtils.isEmpty(strB) && fg.a(strB) != -1) {
                                iA = fg.a(strB);
                            }
                        } else if (jbVar instanceof ik) {
                            String strA = ((ik) jbVar).a();
                            if (!TextUtils.isEmpty(strA) && fg.a(strA) != -1) {
                                return fg.a(strA);
                            }
                        }
                    } catch (Exception unused2) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Command type error");
                    }
                }
                break;
            default:
                return -1;
        }
        return iA;
    }

    public static void a(String str, Context context, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int iA = a(context, i2);
        if (i != ev.a(ia.UploadTinyData)) {
            ew.a(context.getApplicationContext()).a(str, i, 1L, iA);
        }
    }

    public static void a(String str, Context context, im imVar, int i) {
        hq hqVarA;
        if (context == null || imVar == null || (hqVarA = imVar.a()) == null) {
            return;
        }
        int iA = a(hqVarA);
        if (i <= 0) {
            byte[] bArrA = ja.a(imVar);
            i = bArrA != null ? bArrA.length : 0;
        }
        a(str, context, iA, i);
    }

    public static void a(String str, Context context, jb jbVar, hq hqVar, int i) {
        a(str, context, a(jbVar, hqVar), i);
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        im imVar = new im();
        try {
            ja.a(imVar, bArr);
            a(str, context, imVar, bArr.length);
        } catch (jg unused) {
            com.xiaomi.channel.commonutils.logger.b.m538a("fail to convert bytes to container");
        }
    }
}
