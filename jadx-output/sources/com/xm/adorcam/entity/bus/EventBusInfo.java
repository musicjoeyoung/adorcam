package com.xm.adorcam.entity.bus;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class EventBusInfo implements Serializable {
    private Object body;
    private boolean p2p;
    private boolean signal;

    public boolean isSignal() {
        return this.signal;
    }

    public void setSignal(boolean z) {
        this.signal = z;
    }

    public Object getBody() {
        return this.body;
    }

    public void setBody(Object obj) {
        this.body = obj;
    }

    public boolean isP2p() {
        return this.p2p;
    }

    public void setP2p(boolean z) {
        this.p2p = z;
    }
}
