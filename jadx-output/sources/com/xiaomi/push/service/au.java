package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.hw;
import com.xiaomi.push.hx;
import com.xiaomi.push.hz;
import com.xiaomi.push.ib;
import com.xiaomi.push.in;
import com.xiaomi.push.io;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class au {
    public static int a(at atVar, hw hwVar) {
        return atVar.a(hwVar, av.a[hwVar.ordinal()] != 1 ? 0 : 1);
    }

    private static List<Pair<Integer, Object>> a(List<ib> list, boolean z) {
        Pair pair;
        if (com.xiaomi.push.ah.a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ib ibVar : list) {
            int iA = ibVar.a();
            hx hxVarA = hx.a(ibVar.b());
            if (hxVarA != null) {
                if (z && ibVar.f509a) {
                    arrayList.add(new Pair(Integer.valueOf(iA), null));
                } else {
                    int i = av.b[hxVarA.ordinal()];
                    if (i == 1) {
                        pair = new Pair(Integer.valueOf(iA), Integer.valueOf(ibVar.c()));
                    } else if (i == 2) {
                        pair = new Pair(Integer.valueOf(iA), Long.valueOf(ibVar.m971a()));
                    } else if (i != 3) {
                        pair = i != 4 ? null : new Pair(Integer.valueOf(iA), Boolean.valueOf(ibVar.g()));
                    } else {
                        pair = new Pair(Integer.valueOf(iA), ibVar.m972a());
                    }
                    arrayList.add(pair);
                }
            }
        }
        return arrayList;
    }

    public static void a(at atVar, in inVar) {
        atVar.a(a(inVar.a(), true));
        atVar.b();
    }

    public static void a(at atVar, io ioVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (hz hzVar : ioVar.a()) {
            arrayList.add(new Pair<>(hzVar.m967a(), Integer.valueOf(hzVar.a())));
            List<Pair<Integer, Object>> listA = a(hzVar.f501a, false);
            if (!com.xiaomi.push.ah.a(listA)) {
                arrayList2.addAll(listA);
            }
        }
        atVar.a(arrayList, arrayList2);
        atVar.b();
    }
}
