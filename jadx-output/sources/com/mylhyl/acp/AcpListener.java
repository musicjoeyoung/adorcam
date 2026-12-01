package com.mylhyl.acp;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface AcpListener {
    void onDenied(List<String> list);

    void onGranted();
}
