package com.xm.adorcam.entity.resp.share;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RespShareList {
    private List<RespShareInfo> share_list;
    private int total;

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public List<RespShareInfo> getShare_list() {
        return this.share_list;
    }

    public void setShare_list(List<RespShareInfo> list) {
        this.share_list = list;
    }
}
