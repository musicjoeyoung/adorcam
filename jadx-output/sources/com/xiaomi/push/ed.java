package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ed extends am.a {
    private Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f233a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.at f234a;

    public ed(Context context) {
        this.a = context;
        this.f233a = context.getSharedPreferences("mipush_extra", 0);
        this.f234a = com.xiaomi.push.service.at.a(context);
    }

    private List<hy> a(File file) {
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream;
        dt dtVarM732a = du.a().m732a();
        String strA = dtVarM732a == null ? "" : dtVarM732a.a();
        FileLock fileLock = null;
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (dx.a) {
            try {
                try {
                    File file2 = new File(this.a.getExternalFilesDir(null), "push_cdata.lock");
                    ac.m608a(file2);
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        FileLock fileLockLock = randomAccessFile.getChannel().lock();
                        try {
                            fileInputStream = new FileInputStream(file);
                            while (fileInputStream.read(bArr) == 4) {
                                try {
                                    int iA = ag.a(bArr);
                                    byte[] bArr2 = new byte[iA];
                                    if (fileInputStream.read(bArr2) != iA) {
                                        break;
                                    }
                                    byte[] bArrA = dw.a(strA, bArr2);
                                    if (bArrA != null && bArrA.length != 0) {
                                        hy hyVar = new hy();
                                        ja.a(hyVar, bArrA);
                                        arrayList.add(hyVar);
                                        a(hyVar);
                                    }
                                } catch (Exception unused) {
                                    fileLock = fileLockLock;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    ac.a(fileInputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    fileLock = fileLockLock;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    ac.a(fileInputStream);
                                    ac.a(randomAccessFile);
                                    throw th;
                                }
                            }
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused4) {
                                }
                            }
                            ac.a(fileInputStream);
                        } catch (Exception unused5) {
                            fileInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                        }
                    } catch (Exception unused6) {
                        fileInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Exception unused7) {
                randomAccessFile = null;
                fileInputStream = null;
            } catch (Throwable th5) {
                th = th5;
                randomAccessFile = null;
                fileInputStream = null;
            }
            ac.a(randomAccessFile);
        }
        return arrayList;
    }

    private void a() {
        SharedPreferences.Editor editorEdit = this.f233a.edit();
        editorEdit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    private void a(hy hyVar) {
        if (hyVar.f494a != hs.AppInstallList || hyVar.f495a.startsWith("same_")) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f233a.edit();
        editorEdit.putLong("dc_job_result_time_4", hyVar.f493a);
        editorEdit.putString("dc_job_result_4", bq.a(hyVar.f495a));
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m739a() {
        if (bk.e(this.a)) {
            return false;
        }
        if ((bk.g(this.a) || bk.f(this.a)) && !c()) {
            return true;
        }
        return (bk.h(this.a) && !b()) || bk.i(this.a);
    }

    private boolean b() {
        if (!this.f234a.a(hv.Upload3GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f233a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f234a.a(hv.Upload3GFrequency.a(), 432000)));
    }

    private boolean c() {
        if (!this.f234a.a(hv.Upload4GSwitch.a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f233a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f234a.a(hv.Upload4GFrequency.a(), 259200)));
    }

    @Override // com.xiaomi.push.am.a
    /* JADX INFO: renamed from: a */
    public String mo657a() {
        return "1";
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.a.getExternalFilesDir(null), "push_cdata.data");
        if (!bk.d(this.a)) {
            if (file.length() > 1863680) {
                file.delete();
                return;
            }
            return;
        }
        if (!m739a() && file.exists()) {
            List<hy> listA = a(file);
            if (!ah.a(listA)) {
                int size = listA.size();
                if (size > 4000) {
                    listA = listA.subList(size - 4000, size);
                }
                ij ijVar = new ij();
                ijVar.a(listA);
                byte[] bArrA = ac.a(ja.a(ijVar));
                ip ipVar = new ip("-1", false);
                ipVar.c(ia.DataCollection.f503a);
                ipVar.a(bArrA);
                dt dtVarM732a = du.a().m732a();
                if (dtVarM732a != null) {
                    dtVarM732a.a(ipVar, hq.Notification, null);
                }
                a();
            }
            file.delete();
        }
    }
}
