package com.xm.adorcam.entity;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityModeItem {
    private boolean isCheck;
    private int mode;
    private String modeDes;
    private int modeDrawable;
    private String modeMessage;
    private String modeName;
    private int modeSelectDrawable;

    public int getMode() {
        return this.mode;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public String getModeMessage() {
        return this.modeMessage;
    }

    public void setModeMessage(String str) {
        this.modeMessage = str;
    }

    public int getModeSelectDrawable() {
        return this.modeSelectDrawable;
    }

    public void setModeSelectDrawable(int i) {
        this.modeSelectDrawable = i;
    }

    public String getModeName() {
        return this.modeName;
    }

    public void setModeName(String str) {
        this.modeName = str;
    }

    public String getModeDes() {
        return this.modeDes;
    }

    public void setModeDes(String str) {
        this.modeDes = str;
    }

    public int getModeDrawable() {
        return this.modeDrawable;
    }

    public void setModeDrawable(int i) {
        this.modeDrawable = i;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }
}
