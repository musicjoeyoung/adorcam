package com.xm.adorcam.entity.resp;

/* JADX INFO: loaded from: classes2.dex */
public class AnnounceInfo {
    private int announce_type;
    private String announce_url;
    private String message;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public int getAnnounce_type() {
        return this.announce_type;
    }

    public void setAnnounce_type(int i) {
        this.announce_type = i;
    }

    public String getAnnounce_url() {
        return this.announce_url;
    }

    public void setAnnounce_url(String str) {
        this.announce_url = str;
    }
}
