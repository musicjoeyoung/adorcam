package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ht;
import com.xiaomi.push.hu;
import com.xiaomi.push.ia;
import com.xiaomi.push.ip;
import com.xiaomi.push.ja;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class bs {
    private static String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static SimpleDateFormat f946a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicLong f947a = new AtomicLong(0);

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f946a = simpleDateFormat;
        a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    private static ip a(String str, String str2, ht htVar) {
        return new ip("-1", false).d(str).b(str2).a(com.xiaomi.push.ac.a(ja.a(htVar))).c(ia.UploadTinyData.f503a);
    }

    public static synchronized String a() {
        String str;
        str = f946a.format(Long.valueOf(System.currentTimeMillis()));
        if (!TextUtils.equals(a, str)) {
            f947a.set(0L);
            a = str;
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f947a.incrementAndGet();
    }

    public static ArrayList<ip> a(List<hu> list, String str, String str2, int i) {
        int length;
        String str3;
        if (list == null) {
            str3 = "requests can not be null in TinyDataHelper.transToThriftObj().";
        } else {
            if (list.size() != 0) {
                ArrayList<ip> arrayList = new ArrayList<>();
                ht htVar = new ht();
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    hu huVar = list.get(i3);
                    if (huVar != null) {
                        if (huVar.m955a() == null || !huVar.m955a().containsKey("item_size")) {
                            length = 0;
                        } else {
                            String str4 = huVar.m955a().get("item_size");
                            if (TextUtils.isEmpty(str4)) {
                                length = 0;
                            } else {
                                try {
                                    length = Integer.parseInt(str4);
                                } catch (Exception unused) {
                                    length = 0;
                                }
                            }
                            if (huVar.m955a().size() == 1) {
                                huVar.a((Map<String, String>) null);
                            } else {
                                huVar.m955a().remove("item_size");
                            }
                        }
                        if (length <= 0) {
                            length = ja.a(huVar).length;
                        }
                        if (length > i) {
                            com.xiaomi.channel.commonutils.logger.b.d("TinyData is too big, ignore upload request item:" + huVar.d());
                        } else {
                            if (i2 + length > i) {
                                arrayList.add(a(str, str2, htVar));
                                htVar = new ht();
                                i2 = 0;
                            }
                            htVar.a(huVar);
                            i2 += length;
                        }
                    }
                }
                if (htVar.a() != 0) {
                    arrayList.add(a(str, str2, htVar));
                }
                return arrayList;
            }
            str3 = "requests.length is 0 in TinyDataHelper.transToThriftObj().";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str3);
        return null;
    }

    public static void a(Context context, String str, String str2, long j, String str3) {
        hu huVar = new hu();
        huVar.d(str);
        huVar.c(str2);
        huVar.a(j);
        huVar.b(str3);
        huVar.a("push_sdk_channel");
        huVar.g(context.getPackageName());
        huVar.e(context.getPackageName());
        huVar.a(true);
        huVar.b(System.currentTimeMillis());
        huVar.f(a());
        bt.a(context, huVar);
    }

    public static boolean a(hu huVar, boolean z) {
        String str;
        if (huVar == null) {
            str = "item is null, verfiy ClientUploadDataItem failed.";
        } else if (!z && TextUtils.isEmpty(huVar.f475a)) {
            str = "item.channel is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(huVar.f482d)) {
            str = "item.category is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (TextUtils.isEmpty(huVar.f481c)) {
            str = "item.name is null or empty, verfiy ClientUploadDataItem failed.";
        } else if (!com.xiaomi.push.bq.m654a(huVar.f482d)) {
            str = "item.category can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else if (!com.xiaomi.push.bq.m654a(huVar.f481c)) {
            str = "item.name can only contain ascii char, verfiy ClientUploadDataItem failed.";
        } else {
            if (huVar.f480b == null || huVar.f480b.length() <= 10240) {
                return false;
            }
            str = "item.data is too large(" + huVar.f480b.length() + "), max size for data is 10240 , verfiy ClientUploadDataItem failed.";
        }
        com.xiaomi.channel.commonutils.logger.b.m538a(str);
        return true;
    }

    public static boolean a(String str) {
        return !com.xiaomi.push.w.m1242b() || Constants.HYBRID_PACKAGE_NAME.equals(str);
    }
}
