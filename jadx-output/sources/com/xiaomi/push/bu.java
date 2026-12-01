package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class bu {
    public static String a() {
        return Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL;
    }

    public static String a(Context context) {
        String strA = bx.a(context).a("sp_client_report_status", "sp_client_report_key", "");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = bq.a(20);
        bx.a(context).m662a("sp_client_report_status", "sp_client_report_key", strA2);
        return strA2;
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.xmsf.push.XMSF_UPLOAD_ACTIVE");
        intent.putExtra("pkgname", context.getPackageName());
        intent.putExtra("category", "category_client_report_data");
        intent.putExtra("name", "quality_support");
        intent.putExtra("data", str);
        context.sendBroadcast(intent, "com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x011e  */
    public static void a(Context context, String str, String str2) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        Exception e;
        File externalFilesDir = context.getExternalFilesDir(str2);
        if (externalFilesDir != null) {
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
            File externalFilesDir2 = context.getExternalFilesDir(str);
            if (externalFilesDir2 != null) {
                if (!externalFilesDir2.exists()) {
                    externalFilesDir2.mkdirs();
                    return;
                }
                File[] fileArrListFiles = externalFilesDir2.listFiles(new bv());
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                FileLock fileLockLock = null;
                RandomAccessFile randomAccessFile2 = null;
                File file2 = null;
                for (File file3 : fileArrListFiles) {
                    if (file3 != null) {
                        try {
                            if (TextUtils.isEmpty(file3.getAbsolutePath())) {
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    }
                                }
                                ac.a(randomAccessFile2);
                                if (file2 != null) {
                                    file2.delete();
                                }
                            } else {
                                file = new File(file3.getAbsolutePath() + ".lock");
                                try {
                                    ac.m608a(file);
                                    randomAccessFile = new RandomAccessFile(file, "rw");
                                    try {
                                        try {
                                            fileLockLock = randomAccessFile.getChannel().lock();
                                            File file4 = new File(externalFilesDir.getAbsolutePath() + File.separator + file3.getName() + jCurrentTimeMillis);
                                            try {
                                                ac.b(file3, file4);
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                                file3.delete();
                                                file4.delete();
                                            }
                                            file3.delete();
                                            if (fileLockLock != null && fileLockLock.isValid()) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (IOException e4) {
                                                    com.xiaomi.channel.commonutils.logger.b.a(e4);
                                                }
                                            }
                                            ac.a(randomAccessFile);
                                        } catch (Exception e5) {
                                            e = e5;
                                            com.xiaomi.channel.commonutils.logger.b.a(e);
                                            if (fileLockLock != null) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (IOException e6) {
                                                    com.xiaomi.channel.commonutils.logger.b.a(e6);
                                                }
                                            }
                                            ac.a(randomAccessFile);
                                            if (file != null) {
                                            }
                                            randomAccessFile2 = randomAccessFile;
                                            file2 = file;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        randomAccessFile2 = randomAccessFile;
                                        file2 = file;
                                        if (fileLockLock != null && fileLockLock.isValid()) {
                                            try {
                                                fileLockLock.release();
                                            } catch (IOException e7) {
                                                com.xiaomi.channel.commonutils.logger.b.a(e7);
                                            }
                                        }
                                        ac.a(randomAccessFile2);
                                        if (file2 == null) {
                                            throw th;
                                        }
                                        file2.delete();
                                        throw th;
                                    }
                                } catch (Exception e8) {
                                    randomAccessFile = randomAccessFile2;
                                    e = e8;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                file.delete();
                                randomAccessFile2 = randomAccessFile;
                                file2 = file;
                            }
                        } catch (Exception e9) {
                            file = file2;
                            randomAccessFile = randomAccessFile2;
                            e = e9;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            fileLockLock.release();
                        }
                        ac.a(randomAccessFile);
                        if (file != null) {
                            file.delete();
                        }
                        randomAccessFile2 = randomAccessFile;
                        file2 = file;
                    } else {
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        ac.a(randomAccessFile2);
                        if (file2 != null) {
                            file2.delete();
                        }
                    }
                }
            }
        }
    }

    public static void a(Context context, List<String> list) {
        if (list == null || list.size() <= 0 || !m658a(context)) {
            return;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                a(context, str);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m658a(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode >= 108;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m659a(Context context, String str) {
        File file = new File(str);
        long maxFileLength = com.xiaomi.clientreport.manager.a.a(context).m543a().getMaxFileLength();
        if (!file.exists()) {
            ac.m608a(file);
            return true;
        }
        try {
            return file.length() <= maxFileLength;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public static byte[] a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(bn.m652a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static File[] m660a(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir != null) {
            return externalFilesDir.listFiles(new bw());
        }
        return null;
    }
}
