package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class ck {
    private static volatile ck a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f151a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cj f152a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final HashMap<String, ci> f154a = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ThreadPoolExecutor f155a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<a> f153a = new ArrayList<>();

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f157a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f158a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private WeakReference<Context> f159a;
        protected String b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected ci f156a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Random f160a = new Random();
        private int a = 0;

        public a(String str) {
            this.f158a = str;
        }

        public SQLiteDatabase a() {
            return this.f156a.getWritableDatabase();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public Object mo688a() {
            return null;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m689a() {
            return this.f158a;
        }

        void a(Context context) {
            a aVar = this.f157a;
            if (aVar != null) {
                aVar.a(context, mo688a());
            }
            b(context);
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void a(Context context, Object obj) {
            ck.a(context).a(this);
        }

        void a(ci ciVar, Context context) {
            this.f156a = ciVar;
            this.b = ciVar.a();
            this.f159a = new WeakReference<>(context);
        }

        public void a(a aVar) {
            this.f157a = aVar;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m690a() {
            return this.f156a == null || TextUtils.isEmpty(this.b) || this.f159a == null;
        }

        public void b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f159a;
            if (weakReference == null || (context = weakReference.get()) == null || context.getFilesDir() == null || this.f156a == null || TextUtils.isEmpty(this.f158a)) {
                return;
            }
            File file = new File(this.f158a);
            z.a(context, new File(file.getParentFile(), bp.b(file.getAbsolutePath())), new cm(this, context));
        }
    }

    public static abstract class b<T> extends a {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f161a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f162a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String[] f163a;
        private List<T> b;
        private String c;
        private String d;
        private String e;

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.b = new ArrayList();
            this.f162a = list;
            this.f161a = str2;
            this.f163a = strArr;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.a = i;
        }

        @Override // com.xiaomi.push.ck.a
        public SQLiteDatabase a() {
            return this.f156a.getReadableDatabase();
        }

        public abstract T a(Context context, Cursor cursor);

        @Override // com.xiaomi.push.ck.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.b.clear();
            List<String> list = this.f162a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f162a.size()];
                this.f162a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.a;
            Cursor cursorQuery = sQLiteDatabase.query(this.b, strArr, this.f161a, this.f163a, this.c, this.d, this.e, i > 0 ? String.valueOf(i) : null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    T tA = a(context, cursorQuery);
                    if (tA != null) {
                        this.b.add(tA);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            a(context, (List) this.b);
        }

        public abstract void a(Context context, List<T> list);
    }

    public static class c extends a {
        private ArrayList<a> a;

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            ArrayList<a> arrayList2 = new ArrayList<>();
            this.a = arrayList2;
            arrayList2.addAll(arrayList);
        }

        @Override // com.xiaomi.push.ck.a
        public final void a(Context context) {
            super.a(context);
            for (a aVar : this.a) {
                if (aVar != null) {
                    aVar.a(context);
                }
            }
        }

        @Override // com.xiaomi.push.ck.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            for (a aVar : this.a) {
                if (aVar != null) {
                    aVar.a(context, sQLiteDatabase);
                }
            }
        }
    }

    public static class d extends a {
        private String a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected String[] f164a;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.a = str2;
            this.f164a = strArr;
        }

        @Override // com.xiaomi.push.ck.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.b, this.a, this.f164a);
        }
    }

    public static class e extends a {
        private ContentValues a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.a = contentValues;
        }

        @Override // com.xiaomi.push.ck.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.b, null, this.a);
        }
    }

    private ck(Context context) {
        this.f151a = context;
    }

    private ci a(String str) {
        ci ciVarA = this.f154a.get(str);
        if (ciVarA == null) {
            synchronized (this.f154a) {
                if (ciVarA == null) {
                    ciVarA = this.f152a.a(this.f151a, str);
                    this.f154a.put(str, ciVarA);
                }
            }
        }
        return ciVarA;
    }

    public static ck a(Context context) {
        if (a == null) {
            synchronized (ck.class) {
                if (a == null) {
                    a = new ck(context);
                }
            }
        }
        return a;
    }

    private void a() {
        am.a(this.f151a).b(new cl(this), com.xiaomi.push.service.at.a(this.f151a).a(hv.StatDataProcessFrequency.a(), 5));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m687a(String str) {
        return a(str).a();
    }

    public void a(a aVar) {
        ci ciVarA;
        if (aVar == null) {
            return;
        }
        if (this.f152a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM689a = aVar.m689a();
        synchronized (this.f154a) {
            ciVarA = this.f154a.get(strM689a);
            if (ciVarA == null) {
                ciVarA = this.f152a.a(this.f151a, strM689a);
                this.f154a.put(strM689a, ciVarA);
            }
        }
        if (this.f155a.isShutdown()) {
            return;
        }
        aVar.a(ciVarA, this.f151a);
        synchronized (this.f153a) {
            this.f153a.add(aVar);
            a();
        }
    }

    public void a(Runnable runnable) {
        if (this.f155a.isShutdown()) {
            return;
        }
        this.f155a.execute(runnable);
    }

    public void a(ArrayList<a> arrayList) {
        if (this.f152a == null) {
            throw new IllegalStateException("should exec setDbHelperFactory method first!");
        }
        HashMap map = new HashMap();
        if (this.f155a.isShutdown()) {
            return;
        }
        for (a aVar : arrayList) {
            if (aVar.m690a()) {
                aVar.a(a(aVar.m689a()), this.f151a);
            }
            ArrayList arrayList2 = (ArrayList) map.get(aVar.m689a());
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(aVar.m689a(), arrayList2);
            }
            arrayList2.add(aVar);
        }
        for (String str : map.keySet()) {
            ArrayList arrayList3 = (ArrayList) map.get(str);
            if (arrayList3 != null && arrayList3.size() > 0) {
                c cVar = new c(str, arrayList3);
                cVar.a(((a) arrayList3.get(0)).f156a, this.f151a);
                this.f155a.execute(cVar);
            }
        }
    }

    public void b(a aVar) {
        ci ciVarA;
        if (aVar == null) {
            return;
        }
        if (this.f152a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM689a = aVar.m689a();
        synchronized (this.f154a) {
            ciVarA = this.f154a.get(strM689a);
            if (ciVarA == null) {
                ciVarA = this.f152a.a(this.f151a, strM689a);
                this.f154a.put(strM689a, ciVarA);
            }
        }
        if (this.f155a.isShutdown()) {
            return;
        }
        aVar.a(ciVarA, this.f151a);
        a((Runnable) aVar);
    }
}
