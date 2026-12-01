package com.xmitech.sdk.log;

import android.util.Log;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes2.dex */
public class LogCodec {
    public static boolean DEBUG = false;
    public static final int LOGCAT_AUDIO_INFO = 5;
    public static final int LOGCAT_CONNECT_TIME = 2;
    public static final int LOGCAT_DEV_INFO = 1;
    public static final int LOGCAT_FIRST_VIDEO = 3;
    public static final int LOGCAT_VIDEO_INFO = 4;
    private static int a = 4;

    private static String a(long j, String str) {
        return new SimpleDateFormat(str).format(Long.valueOf(j));
    }

    public static String[] getAutoJumpLogInfos() {
        String[] strArr = {"Panda", ""};
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 5) {
            Log.e("MyLogger", "Stack is too shallow!!!");
            return strArr;
        }
        strArr[0] = stackTrace[4].getClassName().substring(stackTrace[4].getClassName().lastIndexOf(".") + 1);
        strArr[1] = " at " + a(System.currentTimeMillis(), "HH:mm:ss") + "\n (" + stackTrace[4].getClassName() + "|" + stackTrace[4].getMethodName() + "().java:" + stackTrace[4].getLineNumber() + ")";
        return strArr;
    }

    public static int getLogLevel() {
        return a;
    }

    public static void log(int i, String str) {
        String[] autoJumpLogInfos = getAutoJumpLogInfos();
        if (i == 1) {
            if (DEBUG) {
                Log.v(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 2) {
            if (DEBUG) {
                Log.d(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 3) {
            if (DEBUG) {
                Log.i(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 4) {
            if (DEBUG) {
                Log.w(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 5 && DEBUG) {
            Log.e(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
        }
    }

    public static void log(Exception exc) {
        String[] autoJumpLogInfos = getAutoJumpLogInfos();
        if (DEBUG) {
            Log.e(autoJumpLogInfos[0], Log.getStackTraceString(exc) + "\n  " + autoJumpLogInfos[1]);
        }
    }

    public static void log(String str) {
        String str2;
        StringBuilder sb;
        String str3;
        String[] autoJumpLogInfos = getAutoJumpLogInfos();
        if (DEBUG) {
            int i = a;
            if (i == 0) {
                Log.v(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            if (i == 1) {
                str2 = autoJumpLogInfos[0];
                sb = new StringBuilder();
                sb.append(str);
                sb.append("\n  ");
                str3 = autoJumpLogInfos[1];
            } else {
                if (i == 2) {
                    Log.i(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                    return;
                }
                if (i == 3) {
                    Log.w(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                    return;
                }
                if (i == 4) {
                    Log.e(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                    return;
                }
                str2 = autoJumpLogInfos[0];
                sb = new StringBuilder();
                sb.append(str);
                sb.append("\n  ");
                str3 = autoJumpLogInfos[1];
            }
            sb.append(str3);
            Log.d(str2, sb.toString());
        }
    }

    public static void setLogLevel(int i) {
        a = i;
    }
}
