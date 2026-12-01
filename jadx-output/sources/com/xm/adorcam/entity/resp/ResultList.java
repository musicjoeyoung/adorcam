package com.xm.adorcam.entity.resp;

/* JADX INFO: loaded from: classes2.dex */
public class ResultList<T> {
    private T list;
    private int size;

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public T getList() {
        return this.list;
    }

    public void setList(T t) {
        this.list = t;
    }
}
