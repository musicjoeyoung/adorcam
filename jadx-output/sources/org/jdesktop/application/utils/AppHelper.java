package org.jdesktop.application.utils;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes2.dex */
public final class AppHelper {
    private static PlatformType a;

    private AppHelper() {
    }

    public static PlatformType a() {
        PlatformType platformType = a;
        if (platformType != null) {
            return platformType;
        }
        a = PlatformType.DEFAULT;
        String str = (String) AccessController.doPrivileged(new PrivilegedAction<String>() { // from class: org.jdesktop.application.utils.AppHelper.1
            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String run() {
                return System.getProperty("os.name");
            }
        });
        if (str != null) {
            String lowerCase = str.toLowerCase();
            for (PlatformType platformType2 : PlatformType.values()) {
                for (String str2 : platformType2.a()) {
                    if (lowerCase.startsWith(str2)) {
                        a = platformType2;
                        return platformType2;
                    }
                }
            }
        }
        PlatformType platformType3 = PlatformType.DEFAULT;
        a = platformType3;
        return platformType3;
    }
}
