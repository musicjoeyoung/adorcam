package com.xm.adorcam.entity;

/* JADX INFO: loaded from: classes2.dex */
public class MqttResult<T> {
    private int cmdId;
    private int cmd_id;
    private int code;
    private String msg;
    private T payload;
    private boolean result;

    public int getCmd_id() {
        return this.cmd_id;
    }

    public void setCmd_id(int i) {
        this.cmd_id = i;
    }

    public int getCmdId() {
        return this.cmdId;
    }

    public void setCmdId(int i) {
        this.cmdId = i;
    }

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
        return "MqttResult{msg='" + this.msg + "', code=" + this.code + ", result=" + this.result + ", payload=" + this.payload + ", cmdId=" + this.cmdId + '}';
    }
}
