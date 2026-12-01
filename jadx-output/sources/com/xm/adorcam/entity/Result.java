package com.xm.adorcam.entity;

/* JADX INFO: loaded from: classes2.dex */
public class Result<T> {
    private int code;
    private String msg;
    private T payload;
    private boolean result;

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public boolean isResult() {
        return this.result;
    }

    public void setResult(boolean z) {
        this.result = z;
    }

    public T getPayload() {
        return this.payload;
    }

    public void setPayload(T t) {
        this.payload = t;
    }

    public String toString() {
        return "Result{msg='" + this.msg + "', code=" + this.code + ", result=" + this.result + ", payload=" + this.payload + '}';
    }
}
