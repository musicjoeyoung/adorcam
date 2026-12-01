package com.googlecode.mp4parser.util;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class LazyList<E> extends AbstractList<E> {
    private static final Logger c = Logger.a(LazyList.class);
    List<E> a;
    Iterator<E> b;

    public LazyList(List<E> list, Iterator<E> it) {
        this.a = list;
        this.b = it;
    }

    private void a() {
        c.a("blowup running");
        while (this.b.hasNext()) {
            this.a.add(this.b.next());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        if (this.a.size() > i) {
            return this.a.get(i);
        }
        if (!this.b.hasNext()) {
            throw new NoSuchElementException();
        }
        this.a.add(this.b.next());
        return get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new Iterator<E>() { // from class: com.googlecode.mp4parser.util.LazyList.1
            int a = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a < LazyList.this.a.size() || LazyList.this.b.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.a >= LazyList.this.a.size()) {
                    LazyList lazyList = LazyList.this;
                    lazyList.a.add(lazyList.b.next());
                    return (E) next();
                }
                List<E> list = LazyList.this.a;
                int i = this.a;
                this.a = i + 1;
                return list.get(i);
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        c.a("potentially expensive size() call");
        a();
        return this.a.size();
    }
}
