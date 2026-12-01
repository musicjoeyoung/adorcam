package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class eb extends am.a {
    protected int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Context f232a;

    public eb(Context context, int i) {
        this.a = i;
        this.f232a = context;
    }

    public static void a(Context context, hy hyVar) {
        dt dtVarM732a = du.a().m732a();
        String strA = dtVarM732a == null ? "" : dtVarM732a.a();
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(hyVar.a())) {
            return;
        }
        a(context, hyVar, strA);
    }

    private static void a(Context context, hy hyVar, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] bArrB = dw.b(str, ja.a(hyVar));
        if (bArrB == null || bArrB.length == 0) {
            return;
        }
        synchronized (dx.a) {
            FileLock fileLock = null;
            try {
                try {
                    File file = new File(context.getExternalFilesDir(null), "push_cdata.lock");
                    ac.m608a(file);
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        FileLock fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            File file2 = new File(context.getExternalFilesDir(null), "push_cdata.data");
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2, true));
                            try {
                                bufferedOutputStream.write(ag.a(bArrB.length));
                                bufferedOutputStream.write(bArrB);
                                bufferedOutputStream.flush();
                                file2.setLastModified(0L);
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException unused) {
                                    }
                                }
                                ac.a(bufferedOutputStream);
                            } catch (IOException e) {
                                e = e;
                                fileLock = fileLockLock;
                                try {
                                    e.printStackTrace();
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    ac.a(bufferedOutputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    ac.a(bufferedOutputStream);
                                    ac.a(randomAccessFile);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileLock = fileLockLock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                ac.a(bufferedOutputStream);
                                ac.a(randomAccessFile);
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = null;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        bufferedOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedOutputStream = null;
                randomAccessFile = null;
            }
            ac.a(randomAccessFile);
        }
    }

    private String c() {
        return "dc_job_result_time_" + mo736a();
    }

    private String d() {
        return "dc_job_result_" + mo736a();
    }

    /* JADX INFO: renamed from: a */
    public abstract hs mo736a();

    protected boolean a() {
        return dw.a(this.f232a, String.valueOf(mo736a()), this.a);
    }

    public abstract String b();

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected boolean m737b() {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    protected boolean m738c() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        if (a()) {
            com.xiaomi.channel.commonutils.logger.b.m538a("DC run job mutual: " + mo736a());
            return;
        }
        dt dtVarM732a = du.a().m732a();
        String strA = dtVarM732a == null ? "" : dtVarM732a.a();
        if (!TextUtils.isEmpty(strA) && m737b()) {
            if (m738c()) {
                SharedPreferences sharedPreferences = this.f232a.getSharedPreferences("mipush_extra", 0);
                if (bq.a(strB).equals(sharedPreferences.getString(d(), null))) {
                    long j = sharedPreferences.getLong(c(), 0L);
                    int iA = com.xiaomi.push.service.at.a(this.f232a).a(hv.DCJobUploadRepeatedInterval.a(), 604800);
                    if ((System.currentTimeMillis() - j) / 1000 < this.a) {
                        return;
                    }
                    if ((System.currentTimeMillis() - j) / 1000 < iA) {
                        strB = "same_" + j;
                    }
                }
            }
            hy hyVar = new hy();
            hyVar.a(strB);
            hyVar.a(System.currentTimeMillis());
            hyVar.a(mo736a());
            a(this.f232a, hyVar, strA);
        }
    }
}
