package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xm.adorcam.utils.DateUtlis;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
class dl {
    private static String a = "/MiPushLog";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f201a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f204a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f205b;
    private String c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final SimpleDateFormat f202a = new SimpleDateFormat(DateUtlis.FORMAT_24_HOUR);
    private int b = 2097152;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<File> f203a = new ArrayList<>();

    dl() {
    }

    private void a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) throws IOException {
        char[] cArr = new char[4096];
        int i = bufferedReader.read(cArr);
        boolean z = false;
        while (i != -1 && !z) {
            String str = new String(cArr, 0, i);
            Matcher matcher = pattern.matcher(str);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && matcher.find(i2)) {
                int iStart = matcher.start();
                String strSubstring = str.substring(iStart, this.f205b.length() + iStart);
                if (this.f204a) {
                    if (strSubstring.compareTo(this.c) > 0) {
                        i = iStart;
                        z = true;
                        break;
                    }
                } else if (strSubstring.compareTo(this.f205b) >= 0) {
                    this.f204a = true;
                    i3 = iStart;
                }
                int iIndexOf = str.indexOf(10, iStart);
                if (iIndexOf == -1) {
                    iIndexOf = this.f205b.length();
                }
                i2 = iStart + iIndexOf;
            }
            if (this.f204a) {
                int i4 = i - i3;
                this.f201a += i4;
                bufferedWriter.write(cArr, i3, i4);
                if (z || this.f201a > this.b) {
                    return;
                }
            }
            i = bufferedReader.read(cArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.xiaomi.push.dl] */
    private void a(File file) throws Throwable {
        ?? r2;
        ?? r3;
        String str;
        ?? bufferedReader = "model :";
        Pattern patternCompile = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedWriter bufferedWriter = null;
         = 0;
         = 0;
         = 0;
        ?? r4 = 0;
        bufferedWriter = null;
        bufferedWriter = null;
        bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
                try {
                    bufferedWriter2.write("model :" + Build.MODEL + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + com.xiaomi.push.service.bo.m1201a() + "; lng :" + Locale.getDefault().toString() + "; sdk :46; andver :" + Build.VERSION.SDK_INT + "\n");
                    this.f201a = 0;
                    Iterator<File> it = this.f203a.iterator();
                    while (it.hasNext()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it.next())));
                        try {
                            a(bufferedReader, bufferedWriter2, patternCompile);
                            bufferedReader.close();
                            r4 = bufferedReader;
                        } catch (FileNotFoundException e) {
                            e = e;
                            bufferedWriter = bufferedWriter2;
                            r3 = bufferedReader;
                            str = "LOG: filter error = " + e.getMessage();
                            bufferedReader = r3;
                            com.xiaomi.channel.commonutils.logger.b.c(str);
                            ac.a(bufferedWriter);
                            ac.a((Closeable) bufferedReader);
                            return;
                        } catch (IOException e2) {
                            e = e2;
                            bufferedWriter = bufferedWriter2;
                            r2 = bufferedReader;
                            str = "LOG: filter error = " + e.getMessage();
                            bufferedReader = r2;
                            com.xiaomi.channel.commonutils.logger.b.c(str);
                            ac.a(bufferedWriter);
                            ac.a((Closeable) bufferedReader);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bufferedWriter = bufferedWriter2;
                            ac.a(bufferedWriter);
                            ac.a((Closeable) bufferedReader);
                            throw th;
                        }
                    }
                    bufferedWriter2.write(cw.a().c());
                    ac.a(bufferedWriter2);
                    ac.a((Closeable) r4);
                } catch (FileNotFoundException e3) {
                    e = e3;
                    bufferedReader = r4;
                } catch (IOException e4) {
                    e = e4;
                    bufferedReader = r4;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = r4;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            r3 = 0;
        } catch (IOException e6) {
            e = e6;
            r2 = 0;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = 0;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    dl m724a(File file) {
        if (file.exists()) {
            this.f203a.add(file);
        }
        return this;
    }

    dl a(Date date, Date date2) {
        String str;
        if (date.after(date2)) {
            this.f205b = this.f202a.format(date2);
            str = this.f202a.format(date);
        } else {
            this.f205b = this.f202a.format(date);
            str = this.f202a.format(date2);
        }
        this.c = str;
        return this;
    }

    File a(Context context, Date date, Date date2, File file) throws Throwable {
        File file2;
        File file3;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            file2 = new File(context.getExternalFilesDir(null), com.xiaomi.push.service.bd.M);
            if (!file2.exists()) {
                file2 = new File(context.getFilesDir(), com.xiaomi.push.service.bd.M);
            }
            if (!file2.exists()) {
                file2 = context.getFilesDir();
            }
            m724a(new File(file2, "xmsf.log.1"));
            file3 = new File(file2, "xmsf.log");
        } else {
            file2 = new File(context.getExternalFilesDir(null) + a);
            m724a(new File(file2, "log0.txt"));
            file3 = new File(file2, "log1.txt");
        }
        m724a(file3);
        if (!file2.isDirectory()) {
            return null;
        }
        File file4 = new File(file, date.getTime() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + date2.getTime() + ".zip");
        if (file4.exists()) {
            return null;
        }
        a(date, date2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file5 = new File(file, "log.txt");
        a(file5);
        com.xiaomi.channel.commonutils.logger.b.c("LOG: filter cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (file5.exists()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ac.a(file4, file5);
            com.xiaomi.channel.commonutils.logger.b.c("LOG: zip cost = " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            file5.delete();
            if (file4.exists()) {
                return file4;
            }
        }
        return null;
    }

    void a(int i) {
        if (i != 0) {
            this.b = i;
        }
    }
}
