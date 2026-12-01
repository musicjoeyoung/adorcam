package com.googlecode.mp4parser.util;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidLogger extends Logger {
    String a;

    public AndroidLogger(String str) {
        this.a = str;
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void a(String str) {
        Log.d("isoparser", String.valueOf(this.a) + Constants.COLON_SEPARATOR + str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void b(String str) {
        Log.e("isoparser", String.valueOf(this.a) + Constants.COLON_SEPARATOR + str);
    }
}
