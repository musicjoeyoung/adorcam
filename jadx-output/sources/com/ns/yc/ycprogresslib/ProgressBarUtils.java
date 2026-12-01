package com.ns.yc.ycprogresslib;

import android.content.Context;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressBarUtils {

    @Retention(RetentionPolicy.SOURCE)
    public @interface NumberTextVisibility {
        public static final int Invisible = 1;
        public static final int Visible = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressType {
        public static final int COUNT = 1;
        public static final int COUNT_BACK = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RingShowMode {
        public static final int SHOW_MODE_NULL = 0;
        public static final int SHOW_MODE_PERCENT = 1;
    }

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float sp2px(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
