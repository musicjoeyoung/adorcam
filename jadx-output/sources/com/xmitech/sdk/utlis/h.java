package com.xmitech.sdk.utlis;

import com.lzy.okgo.OkGo;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static long a;

    public static void a(String str) {
        if (System.currentTimeMillis() - a > OkGo.DEFAULT_MILLISECONDS) {
            a = System.currentTimeMillis();
            File[] fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            int i = 0;
            while (i < fileArrListFiles.length) {
                if (fileArrListFiles[i].isFile()) {
                    String absolutePath = fileArrListFiles[i].getAbsolutePath();
                    if (absolutePath.endsWith("cache.xma") || absolutePath.endsWith("cache.xmv") || absolutePath.endsWith("cache.mp4")) {
                        File file = fileArrListFiles[i];
                        file.delete();
                    }
                }
                i++;
            }
        }
    }
}
