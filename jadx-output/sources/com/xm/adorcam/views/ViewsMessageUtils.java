package com.xm.adorcam.views;

import android.graphics.Color;
import android.widget.EditText;
import com.xm.adorcam.utils.Format;

/* JADX INFO: loaded from: classes2.dex */
public class ViewsMessageUtils {
    public static boolean checkErrEmail(EditText editText, String str, String str2) {
        if (!Format.isEmail(editText.getText().toString())) {
            editText.setTextColor(Color.parseColor(str2));
            return false;
        }
        editText.setTextColor(Color.parseColor(str));
        return true;
    }
}
