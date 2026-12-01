package com.xm.adorcam.entity;

/* JADX INFO: loaded from: classes2.dex */
public class BellTypeBean {
    private boolean isPlaying;
    private boolean isSelect;
    private String name;
    private int position;
    private String res;

    public BellTypeBean(int i, String str, String str2) {
        this.position = i;
        this.name = str;
        this.res = str2;
    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    public void setPlaying(boolean z) {
        this.isPlaying = z;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public String getRes() {
        return this.res;
    }

    public void setRes(String str) {
        this.res = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
