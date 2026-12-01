package com.xmitech.sdk.utlis;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static String a(Context context) {
        String absolutePath;
        if (context == null) {
            return "";
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            absolutePath = context.getExternalFilesDir("/cache").getAbsolutePath();
        } else {
            absolutePath = context.getFilesDir() + File.separator + "/cache";
        }
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return absolutePath;
    }
}
