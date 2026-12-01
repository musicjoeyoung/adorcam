package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.hu;
import com.xiaomi.push.ja;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class bt {
    public static final Object a = new Object();

    public static void a(Context context, hu huVar) {
        if (bs.a(huVar.e())) {
            com.xiaomi.push.am.a(context).a(new bu(context, huVar));
        }
    }

    public static byte[] a(Context context) {
        String strA = com.xiaomi.push.s.a(context).a("mipush", "td_key", "");
        if (TextUtils.isEmpty(strA)) {
            strA = com.xiaomi.push.bq.a(20);
            com.xiaomi.push.s.a(context).m1123a("mipush", "td_key", strA);
        }
        return a(strA);
    }

    private static byte[] a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(com.xiaomi.push.bn.m652a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    public static void c(Context context, hu huVar) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        String str;
        String str2;
        ?? r0 = "TinyData write to cache file failed case too much data content item:";
        try {
            try {
                byte[] bArrB = com.xiaomi.push.i.b(a(context), ja.a(huVar));
                if (bArrB == null || bArrB.length < 1) {
                    str2 = "TinyData write to cache file failed case encryption fail item:" + huVar.d() + "  ts:" + System.currentTimeMillis();
                } else {
                    if (bArrB.length <= 10240) {
                        BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(new File(context.getFilesDir(), "tiny_data.data"), true));
                        try {
                            bufferedOutputStream3.write(com.xiaomi.push.ag.a(bArrB.length));
                            bufferedOutputStream3.write(bArrB);
                            bufferedOutputStream3.flush();
                            com.xiaomi.push.ac.a((Closeable) null);
                            com.xiaomi.push.ac.a(bufferedOutputStream3);
                            return;
                        } catch (IOException e) {
                            bufferedOutputStream2 = bufferedOutputStream3;
                            e = e;
                            str = "TinyData write to cache file failed cause io exception item:" + huVar.d();
                            r0 = bufferedOutputStream2;
                            com.xiaomi.channel.commonutils.logger.b.a(str, e);
                            com.xiaomi.push.ac.a((Closeable) null);
                            com.xiaomi.push.ac.a((Closeable) r0);
                            return;
                        } catch (Exception e2) {
                            bufferedOutputStream = bufferedOutputStream3;
                            e = e2;
                            str = "TinyData write to cache file  failed item:" + huVar.d();
                            r0 = bufferedOutputStream;
                            com.xiaomi.channel.commonutils.logger.b.a(str, e);
                            com.xiaomi.push.ac.a((Closeable) null);
                            com.xiaomi.push.ac.a((Closeable) r0);
                            return;
                        } catch (Throwable th) {
                            r0 = bufferedOutputStream3;
                            th = th;
                            com.xiaomi.push.ac.a((Closeable) null);
                            com.xiaomi.push.ac.a((Closeable) r0);
                            throw th;
                        }
                    }
                    str2 = "TinyData write to cache file failed case too much data content item:" + huVar.d() + "  ts:" + System.currentTimeMillis();
                }
                com.xiaomi.channel.commonutils.logger.b.m538a(str2);
                com.xiaomi.push.ac.a((Closeable) null);
                com.xiaomi.push.ac.a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedOutputStream2 = null;
        } catch (Exception e4) {
            e = e4;
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            r0 = 0;
        }
    }
}
