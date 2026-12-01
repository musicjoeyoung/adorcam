package com.mylhyl.acp;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class Acp {
    private static Acp mInstance;
    private AcpManager mAcpManager;

    public static Acp getInstance(Context context) {
        if (mInstance == null) {
            synchronized (Acp.class) {
                if (mInstance == null) {
                    mInstance = new Acp(context);
                }
            }
        }
        return mInstance;
    }

    private Acp(Context context) {
        this.mAcpManager = new AcpManager(context.getApplicationContext());
    }

    public void request(AcpOptions acpOptions, AcpListener acpListener) {
        this.mAcpManager.request(acpOptions, acpListener);
    }

    AcpManager getAcpManager() {
        return this.mAcpManager;
    }
}
