package com.xm.adorcam.utils;

import android.app.Activity;
import com.mylhyl.acp.Acp;
import com.mylhyl.acp.AcpListener;
import com.mylhyl.acp.AcpOptions;
import com.xm.adorcam.MyApplication;
import com.xm.adorcam.R;

/* JADX INFO: loaded from: classes2.dex */
public class PermissionsUtils {
    public static void setPermission(Activity activity, AcpListener acpListener, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        Acp.getInstance(activity == null ? MyApplication.getAppContext() : activity).request(new AcpOptions.Builder().setPermissions(strArr).setDeniedMessage(activity.getString(R.string.denied_permission)).setDeniedCloseBtn(activity.getString(R.string.dialog_closed)).setDeniedSettingBtn(activity.getString(R.string.setting_permissions)).setRationalMessage(activity.getString(R.string.app_needs_permission)).setRationalBtn(activity.getString(R.string.dialog_ok)).build(), acpListener);
    }
}
