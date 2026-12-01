package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class y {
    private static final Set<String> a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f1004a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RandomAccessFile f1005a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f1006a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private FileLock f1007a;

    private y(Context context) {
        this.f1004a = context;
    }

    public static y a(Context context, File file) throws IOException {
        com.xiaomi.channel.commonutils.logger.b.c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        if (!a.add(str)) {
            throw new IOException("abtain lock failure");
        }
        y yVar = new y(context);
        yVar.f1006a = str;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            yVar.f1005a = randomAccessFile;
            yVar.f1007a = randomAccessFile.getChannel().lock();
            com.xiaomi.channel.commonutils.logger.b.c("Locked: " + str + " :" + yVar.f1007a);
            if (yVar.f1007a == null) {
                RandomAccessFile randomAccessFile2 = yVar.f1005a;
                if (randomAccessFile2 != null) {
                    ac.a(randomAccessFile2);
                }
            }
            return yVar;
        } finally {
            if (yVar.f1007a == null) {
                RandomAccessFile randomAccessFile3 = yVar.f1005a;
                if (randomAccessFile3 != null) {
                    ac.a(randomAccessFile3);
                }
                a.remove(yVar.f1006a);
            }
        }
    }

    public void a() {
        com.xiaomi.channel.commonutils.logger.b.c("unLock: " + this.f1007a);
        FileLock fileLock = this.f1007a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f1007a.release();
            } catch (IOException unused) {
            }
            this.f1007a = null;
        }
        RandomAccessFile randomAccessFile = this.f1005a;
        if (randomAccessFile != null) {
            ac.a(randomAccessFile);
        }
        a.remove(this.f1006a);
    }
}
