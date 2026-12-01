package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.push.hv;
import com.xiaomi.push.hw;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class at {
    private static volatile at a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected SharedPreferences f903a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashSet<a> f904a = new HashSet<>();
    protected SharedPreferences b;

    public static abstract class a implements Runnable {
        private String mDescription;
        private int mId;

        public a(int i, String str) {
            this.mId = i;
            this.mDescription = str;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.mId == ((a) obj).mId;
        }

        public int hashCode() {
            return this.mId;
        }

        protected abstract void onCallback();

        @Override // java.lang.Runnable
        public final void run() {
            onCallback();
        }
    }

    private at(Context context) {
        this.f903a = context.getSharedPreferences("mipush_oc_normal", 0);
        this.b = context.getSharedPreferences("mipush_oc_custom", 0);
    }

    public static at a(Context context) {
        if (a == null) {
            synchronized (at.class) {
                if (a == null) {
                    a = new at(context);
                }
            }
        }
        return a;
    }

    private String a(int i) {
        return "oc_" + i;
    }

    private String a(hw hwVar) {
        return "oc_version_" + hwVar.a();
    }

    private void a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        if (pair.second instanceof Integer) {
            editor.putInt(str, ((Integer) pair.second).intValue());
            return;
        }
        if (pair.second instanceof Long) {
            editor.putLong(str, ((Long) pair.second).longValue());
            return;
        }
        if (!(pair.second instanceof String)) {
            if (pair.second instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) pair.second).booleanValue());
            }
        } else {
            String strA = (String) pair.second;
            if (str.equals(a(hv.AppIsInstalledList.a()))) {
                strA = com.xiaomi.push.bn.a(strA);
            }
            editor.putString(str, strA);
        }
    }

    public int a(int i, int i2) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getInt(strA, 0);
            }
            return this.f903a.contains(strA) ? this.f903a.getInt(strA, 0) : i2;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a(i + " oc int error " + e);
            return i2;
        }
    }

    public int a(hw hwVar, int i) {
        try {
            return this.f903a.getInt(a(hwVar), i);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a(hwVar + " version error " + e);
            return i;
        }
    }

    public long a(int i, long j) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getLong(strA, 0L);
            }
            return this.f903a.contains(strA) ? this.f903a.getLong(strA, 0L) : j;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a(i + " oc long error " + e);
            return j;
        }
    }

    public String a(int i, String str) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getString(strA, null);
            }
            return this.f903a.contains(strA) ? this.f903a.getString(strA, null) : str;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a(i + " oc string error " + e);
            return str;
        }
    }

    public synchronized void a() {
        this.f904a.clear();
    }

    public synchronized void a(a aVar) {
        if (!this.f904a.contains(aVar)) {
            this.f904a.add(aVar);
        }
    }

    public void a(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.ah.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.b.edit();
        for (Pair<Integer, Object> pair : list) {
            if (pair.first != null) {
                String strA = a(((Integer) pair.first).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strA);
                } else {
                    a(editorEdit, pair, strA);
                }
            }
        }
        editorEdit.apply();
    }

    public void a(List<Pair<hw, Integer>> list, List<Pair<Integer, Object>> list2) {
        if (com.xiaomi.push.ah.a(list) || com.xiaomi.push.ah.a(list2)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("not update oc, because versions or configs are empty");
            return;
        }
        SharedPreferences.Editor editorEdit = this.f903a.edit();
        editorEdit.clear();
        for (Pair<hw, Integer> pair : list) {
            if (pair.first != null && pair.second != null) {
                editorEdit.putInt(a((hw) pair.first), ((Integer) pair.second).intValue());
            }
        }
        for (Pair<Integer, Object> pair2 : list2) {
            if (pair2.first != null && pair2.second != null) {
                a(editorEdit, pair2, a(((Integer) pair2.first).intValue()));
            }
        }
        editorEdit.apply();
    }

    public boolean a(int i, boolean z) {
        try {
            String strA = a(i);
            if (this.b.contains(strA)) {
                return this.b.getBoolean(strA, false);
            }
            return this.f903a.contains(strA) ? this.f903a.getBoolean(strA, false) : z;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a(i + " oc boolean error " + e);
            return z;
        }
    }

    void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet<a> hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f904a);
        }
        for (a aVar : hashSet) {
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }
}
