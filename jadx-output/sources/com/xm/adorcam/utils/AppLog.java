package com.xm.adorcam.utils;

import android.os.Environment;
import android.util.Log;
import com.lzy.okgo.OkGo;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AppLog {
    public static boolean DEBUG = false;
    public static final int LOGCAT_AUDIO_INFO = 5;
    public static final int LOGCAT_CONNECT_TIME = 2;
    public static final int LOGCAT_DEV_INFO = 1;
    public static final int LOGCAT_FIRST_VIDEO = 3;
    public static final int LOGCAT_VIDEO_INFO = 4;
    private static final int LOG_LEVEL_DEBUG = 1;
    private static final int LOG_LEVEL_ERROR = 4;
    private static final int LOG_LEVEL_INFO = 2;
    private static final int LOG_LEVEL_VERBOSE = 0;
    private static final int LOG_LEVEL_WARN = 3;
    public static String LogcatFileName = null;
    public static String LogcatFilePath = null;
    private static final String TAG = "XM_SDK";
    public static FileOutputStream fos = null;
    public static long loginStartTime = 0;
    public static String loginType = "";
    private static int mLogLevel = 4;
    public static ArrayList<String> logDescription = new ArrayList<>();
    public static ArrayList<String> logGrade = new ArrayList<>();
    public static ArrayList<String> logHead = new ArrayList<>();
    public static boolean readDebug = false;
    static long createFileTime = 0;
    private static String Folder_Path = "/xmitech";
    private static String Folder_Logcat = "/logcat";

    public static int getLogLevel() {
        return mLogLevel;
    }

    public static void setLogLevel(int i) {
        mLogLevel = i;
    }

    public static void log(Exception exc) {
        if (DEBUG) {
            String[] autoJumpLogInfos = getAutoJumpLogInfos();
            if (DEBUG) {
                Log.e(autoJumpLogInfos[0], "xm->catch \n " + Log.getStackTraceString(exc) + "\n  " + autoJumpLogInfos[1]);
            }
            if (readDebug) {
                wirteDebug("Error", autoJumpLogInfos[0], Log.getStackTraceString(exc) + "\n  " + autoJumpLogInfos[1]);
            }
        }
    }

    public static void log(String str, String str2) {
        if (DEBUG) {
            int i = mLogLevel;
            if (i == 0) {
                Log.v(str, str2);
                return;
            }
            if (i == 1) {
                Log.d(str, str2);
                return;
            }
            if (i == 2) {
                Log.i(str, str2);
                return;
            }
            if (i == 3) {
                Log.w(str, str2);
            } else if (i == 4) {
                Log.e(str, str2);
            } else {
                Log.d(str, str2);
            }
        }
    }

    public static synchronized void wirteDebug(String str, String str2, String str3) {
        logGrade.add(str);
        logHead.add(str2);
        logDescription.add(str3);
        if (logGrade.size() > 1000) {
            logGrade.remove(0);
            logHead.remove(0);
            logDescription.remove(0);
        }
        try {
            if (fos == null) {
                initWriteFile();
            } else if (System.currentTimeMillis() - createFileTime > OkGo.DEFAULT_MILLISECONDS) {
                FileOutputStream fileOutputStream = fos;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                initWriteFile();
            }
            fos.write((str + "|" + str2).getBytes());
            String property = System.getProperty("line.separator");
            fos.write(property.getBytes());
            fos.write(str3.getBytes());
            fos.write(property.getBytes());
            fos.flush();
        } catch (Exception e) {
            e.printStackTrace();
            fos = null;
        }
    }

    public static void initWriteFile() throws FileNotFoundException {
        createFileTime = System.currentTimeMillis();
        LogcatFileName = longToString(createFileTime, "yyyy年MM月dd日HH小时mm分ss秒") + ".txt";
        LogcatFilePath = getLogcatPath("/" + longToString(createFileTime, "yyyy年MM月dd日")) + "/" + LogcatFileName;
        fos = new FileOutputStream(new File(LogcatFilePath));
    }

    public static String[] getAutoJumpLogInfos() {
        String[] strArr = {"Panda", ""};
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 5) {
            Log.e("MyLogger", "Stack is too shallow!!!");
            return strArr;
        }
        strArr[0] = stackTrace[4].getClassName().substring(stackTrace[4].getClassName().lastIndexOf(".") + 1);
        strArr[1] = " at " + longToString(System.currentTimeMillis(), "HH:mm:ss") + "\n (" + stackTrace[4].getClassName() + "|" + stackTrace[4].getMethodName() + "().java:" + stackTrace[4].getLineNumber() + ")";
        return strArr;
    }

    public static void log(String str) {
        String[] autoJumpLogInfos = getAutoJumpLogInfos();
        if (DEBUG) {
            Log.e(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
        }
        if (readDebug) {
            wirteDebug("Debug", autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
        }
    }

    public static void log(int i, String str) {
        String[] autoJumpLogInfos = getAutoJumpLogInfos();
        if (i == 1) {
            if (DEBUG) {
                Log.v(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
            }
            if (readDebug) {
                wirteDebug("Verbose", autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 2) {
            if (DEBUG) {
                Log.d(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
            }
            if (readDebug) {
                wirteDebug("Debug", autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 3) {
            if (DEBUG) {
                Log.i(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
            }
            if (readDebug) {
                wirteDebug("Info", autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i == 4) {
            if (DEBUG) {
                Log.w(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
            }
            if (readDebug) {
                wirteDebug("Warn", autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
                return;
            }
            return;
        }
        if (i != 5) {
            return;
        }
        if (DEBUG) {
            Log.e(autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
        }
        if (readDebug) {
            wirteDebug("Error", autoJumpLogInfos[0], str + "\n  " + autoJumpLogInfos[1]);
        }
    }

    private static String longToString(long j, String str) {
        return new SimpleDateFormat(str).format(Long.valueOf(j));
    }

    public static String getLogcatPath() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            String str = Environment.getExternalStorageDirectory().toString() + Folder_Path + Folder_Logcat;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            return str;
        }
        return "";
    }

    private static String getLogcatPath(String str) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            String str2 = Environment.getExternalStorageDirectory().toString() + Folder_Path + Folder_Logcat + str;
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            return str2;
        }
        return "";
    }

    public static boolean deleteLogcatDir(File file) {
        if (file.isDirectory()) {
            for (String str : file.list()) {
                if (!deleteLogcatDir(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }
}
