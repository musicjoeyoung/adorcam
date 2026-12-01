package com.xiaomi.push;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class bm {
    private LinkedList<a> a = new LinkedList<>();

    public static class a {
        private static final bm a = new bm();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public int f131a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Object f132a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f133a;

        a(int i, Object obj) {
            this.f131a = i;
            this.f132a = obj;
        }
    }

    public static bm a() {
        return a.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m649a() {
        if (this.a.size() > 100) {
            this.a.removeFirst();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m650a() {
        return this.a.size();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized LinkedList<a> m651a() {
        LinkedList<a> linkedList;
        linkedList = this.a;
        this.a = new LinkedList<>();
        return linkedList;
    }

    public synchronized void a(Object obj) {
        this.a.add(new a(0, obj));
        m649a();
    }
}
