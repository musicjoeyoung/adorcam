package com.xm.adorcam.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class NavgationbarUtils {
    public static boolean hasNavigationBar(Context context) {
        return deviceHasNavigationBar() && !checjNavigation(context);
    }

    public static boolean checjNavigation(Context context) {
        int i;
        if (!Build.BRAND.equalsIgnoreCase(RomUtil.ROM_VIVO) && !Build.BRAND.equalsIgnoreCase(RomUtil.ROM_OPPO)) {
            i = Settings.Global.getInt(context.getContentResolver(), getDeviceInfo(), 0);
        } else {
            i = Settings.Secure.getInt(context.getContentResolver(), getDeviceInfo(), 0);
        }
        return i != 0;
    }

    private static boolean navigationGestureEnabled(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), getDeviceInfo(), 0) != 0;
    }

    private static String getDeviceInfo() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return "navigationbar_is_min";
        }
        if (str.equalsIgnoreCase("HUAWEI") || "HONOR".equals(str)) {
            AppLog.log("机型----->HUAWEI");
            return "navigationbar_is_min";
        }
        if (str.equalsIgnoreCase("XIAOMI")) {
            return "force_fsg_nav_bar";
        }
        if (str.equalsIgnoreCase(RomUtil.ROM_VIVO) || str.equalsIgnoreCase(RomUtil.ROM_OPPO)) {
            return "navigation_gesture_on";
        }
        return str.equalsIgnoreCase("samsung") ? "navigationbar_hide_bar_enabled" : "navigationbar_is_min";
    }

    public static boolean deviceHasNavigationBar() {
        try {
            Method declaredMethod = Class.forName("android.view.WindowManagerGlobal").getDeclaredMethod("getWindowManagerService", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Method declaredMethod2 = objInvoke.getClass().getDeclaredMethod("hasNavigationBar", null);
            declaredMethod2.setAccessible(true);
            return ((Boolean) declaredMethod2.invoke(objInvoke, null)).booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
