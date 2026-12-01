package com.googlecode.mp4parser.util;

/* JADX INFO: loaded from: classes3.dex */
public class IntHashMap {
    private transient Entry[] a;
    private transient int b;
    private int c;
    private float d;

    private static class Entry {
        int a;
        Object b;
        Entry c;

        protected Entry(int i, int i2, Object obj, Entry entry) {
            this.a = i;
            this.b = obj;
            this.c = entry;
        }
    }

    public IntHashMap() {
        this(20, 0.75f);
    }

    public IntHashMap(int i, float f) {
        if (i < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i);
        }
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Illegal Load: " + f);
        }
        i = i == 0 ? 1 : i;
        this.d = f;
        this.a = new Entry[i];
        this.c = (int) (i * f);
    }

    public Object a(int i) {
        Entry[] entryArr = this.a;
        for (Entry entry = entryArr[(Integer.MAX_VALUE & i) % entryArr.length]; entry != null; entry = entry.c) {
            if (entry.a == i) {
                return entry.b;
            }
        }
        return null;
    }

    public Object a(int i, Object obj) {
        Entry[] entryArr = this.a;
        int i2 = Integer.MAX_VALUE & i;
        int length = i2 % entryArr.length;
        for (Entry entry = entryArr[length]; entry != null; entry = entry.c) {
            if (entry.a == i) {
                Object obj2 = entry.b;
                entry.b = obj;
                return obj2;
            }
        }
        if (this.b >= this.c) {
            a();
            entryArr = this.a;
            length = i2 % entryArr.length;
        }
        entryArr[length] = new Entry(i, i, obj, entryArr[length]);
        this.b++;
        return null;
    }

    protected void a() {
        Entry[] entryArr = this.a;
        int length = entryArr.length;
        int i = (length * 2) + 1;
        Entry[] entryArr2 = new Entry[i];
        this.c = (int) (i * this.d);
        this.a = entryArr2;
        while (true) {
            int i2 = length - 1;
            if (length <= 0) {
                return;
            }
            Entry entry = entryArr[i2];
            while (entry != null) {
                Entry entry2 = entry.c;
                int i3 = (entry.a & Integer.MAX_VALUE) % i;
                entry.c = entryArr2[i3];
                entryArr2[i3] = entry;
                entry = entry2;
            }
            length = i2;
        }
    }
}
