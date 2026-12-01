package com.xm.adorcam.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class MQTTTopic implements Serializable {
    private int qos;
    private String topic;

    public String getTopic() {
        return this.topic;
    }

    public void setTopic(String str) {
        this.topic = str;
    }

    public int getQos() {
        return this.qos;
    }

    public void setQos(int i) {
        this.qos = i;
    }
}
