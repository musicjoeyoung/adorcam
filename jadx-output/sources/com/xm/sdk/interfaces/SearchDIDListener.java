package com.xm.sdk.interfaces;

import com.xm.sdk.bean.DevSearchInfo;

/* JADX INFO: loaded from: classes2.dex */
public interface SearchDIDListener {
    void onSearchNewDevice(DevSearchInfo devSearchInfo);

    void onSearchTimeOut();
}
