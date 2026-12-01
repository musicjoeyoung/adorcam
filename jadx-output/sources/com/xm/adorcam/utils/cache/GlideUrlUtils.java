package com.xm.adorcam.utils.cache;

import com.bumptech.glide.load.model.GlideUrl;

/* JADX INFO: loaded from: classes2.dex */
public class GlideUrlUtils extends GlideUrl {
    private String mUrl;

    public GlideUrlUtils(String str) {
        super(str);
        this.mUrl = str;
    }

    @Override // com.bumptech.glide.load.model.GlideUrl
    public String getCacheKey() {
        return deleteToken();
    }

    private String deleteToken() {
        int iIndexOf = this.mUrl.indexOf(".jpg");
        if (iIndexOf == -1) {
            return "";
        }
        return this.mUrl.substring(0, iIndexOf + 4);
    }
}
