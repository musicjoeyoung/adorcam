package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class hn {
    private static HashMap<String, ArrayList<hu>> a(Context context, List<hu> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap<String, ArrayList<hu>> map = new HashMap<>();
        for (hu huVar : list) {
            a(context, huVar);
            ArrayList<hu> arrayList = map.get(huVar.c());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(huVar.c(), arrayList);
            }
            arrayList.add(huVar);
        }
        return map;
    }

    private static void a(Context context, hp hpVar, HashMap<String, ArrayList<hu>> map) {
        for (Map.Entry<String, ArrayList<hu>> entry : map.entrySet()) {
            try {
                ArrayList<hu> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    hpVar.a(value, value.get(0).e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Context context, hp hpVar, List<hu> list) {
        HashMap<String, ArrayList<hu>> mapA = a(context, list);
        if (mapA != null && mapA.size() != 0) {
            a(context, hpVar, mapA);
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:" + System.currentTimeMillis());
    }

    private static void a(Context context, hu huVar) {
        if (huVar.f478a) {
            huVar.a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(huVar.d())) {
            huVar.f(com.xiaomi.push.service.bs.a());
        }
        huVar.b(System.currentTimeMillis());
        if (TextUtils.isEmpty(huVar.e())) {
            huVar.e(context.getPackageName());
        }
        if (TextUtils.isEmpty(huVar.c())) {
            huVar.e(huVar.e());
        }
    }
}
