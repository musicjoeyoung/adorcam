package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gd extends fw {
    protected Exception a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Socket f406a;
    protected XMPushService b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    String f407c;
    private String d;
    protected volatile long e;
    protected volatile long f;
    protected volatile long g;
    private long h;

    public gd(XMPushService xMPushService, fx fxVar) {
        super(xMPushService, fxVar);
        this.a = null;
        this.f407c = null;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.b = xMPushService;
    }

    private void a(fx fxVar) throws Throwable {
        a(fxVar.c(), fxVar.m869a());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x037e  */
    /* JADX WARN: Code duplicated, block: B:80:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x0310  */
    /* JADX WARN: Code duplicated, block: B:87:0x032e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0331  */
    /* JADX WARN: Code duplicated, block: B:93:0x0346  */
    /* JADX WARN: Code duplicated, block: B:95:0x034c  */
    /* JADX WARN: Code duplicated, block: B:97:0x035a  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x02f5, please report this as an issue */
    private void a(String str, int i) throws Throwable {
        long j;
        boolean z;
        int iElapsedRealtime;
        int i2;
        String str2;
        String str3;
        cs csVar;
        String str4;
        String str5;
        String string;
        String str6;
        String str7;
        String str8;
        String str9;
        this.a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        Integer numA = com.xiaomi.channel.commonutils.logger.b.a("get bucket for host : " + str);
        numA.intValue();
        cs csVarA = a(str);
        com.xiaomi.channel.commonutils.logger.b.a(numA);
        if (csVarA != null) {
            arrayList = csVarA.a(true);
        }
        cs csVarD = cw.a().d(str);
        if (csVarD != null) {
            for (String str10 : csVarD.a(true)) {
                if (arrayList.indexOf(str10) == -1) {
                    arrayList.add(str10);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        String str11 = "";
        if (ai.f83a && m.b(this.b)) {
            String strA = v.a("log.tag.debug.xmsf.ip", "");
            if (!TextUtils.isEmpty(strA)) {
                arrayList.clear();
                arrayList.add(strA);
                com.xiaomi.channel.commonutils.logger.b.m538a("[debug] connect ip：" + strA);
            }
        }
        long j2 = 0;
        this.g = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM644a = bk.m644a((Context) this.b);
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = arrayList.iterator();
        String str12 = "|";
        int i3 = 0;
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f385a++;
                i2 = i3 + 1;
                try {
                    try {
                        try {
                            com.xiaomi.channel.commonutils.logger.b.m538a("begin to connect to " + next);
                            this.f406a = a();
                            this.f406a.connect(cu.m699a(next, i), 8000);
                            com.xiaomi.channel.commonutils.logger.b.m538a("tcp connected");
                            this.f406a.setTcpNoDelay(true);
                            this.d = next;
                            mo916a();
                            this.f386a = System.currentTimeMillis() - jCurrentTimeMillis;
                            this.f395b = strM644a;
                            if (csVarA != null) {
                                str2 = str11;
                                str3 = strM644a;
                                z = true;
                                j = 0;
                                csVar = csVarA;
                                try {
                                    csVarA.b(next, this.f386a, 0L);
                                } catch (Exception e) {
                                    e = e;
                                    str11 = str2;
                                    str4 = str3;
                                    try {
                                        this.a = e;
                                        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                        sb.append("SMACK: Could not connect to ");
                                        sb.append(next);
                                        sb.append(" port:");
                                        sb.append(i);
                                        sb.append(" err:");
                                        sb.append(this.a.getClass().getSimpleName());
                                        sb.append("\n");
                                        string = TextUtils.isEmpty(str11) ? next : str11 + str12 + next;
                                        hk.a(next, this.a);
                                        if (csVar != null) {
                                            str6 = str12;
                                            csVar.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                        } else {
                                            str6 = str12;
                                        }
                                        if (TextUtils.equals(str4, bk.m644a((Context) this.b))) {
                                            str11 = string;
                                            strM644a = str4;
                                            i3 = i2;
                                            it = it;
                                            str12 = str6;
                                            j2 = j;
                                            csVarA = csVar;
                                        } else {
                                            str11 = string;
                                            i3 = i2;
                                            z = false;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        str7 = str12;
                                        str8 = str4;
                                        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                        sb.append("SMACK: Could not connect to ");
                                        sb.append(next);
                                        sb.append(" port:");
                                        sb.append(i);
                                        sb.append(" err:");
                                        sb.append(this.a.getClass().getSimpleName());
                                        sb.append("\n");
                                        if (TextUtils.isEmpty(str11)) {
                                            str9 = next;
                                        } else {
                                            str9 = str11 + str7 + next;
                                        }
                                        hk.a(next, this.a);
                                        if (csVar != null) {
                                            csVar.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                        }
                                        if (!TextUtils.equals(str8, bk.m644a((Context) this.b))) {
                                            throw th;
                                        }
                                        str11 = str9;
                                        i3 = i2;
                                        z = false;
                                        cw.a().m709c();
                                        iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                                        if (!z) {
                                            hk.a(0, fh.BATCH_TCP_CONN_SUCCESS.a(), iElapsedRealtime, str11, i3);
                                            return;
                                        }
                                        if (this.h != j) {
                                            this.h = SystemClock.elapsedRealtime();
                                            hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
                                        } else {
                                            this.h = SystemClock.elapsedRealtime();
                                            hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
                                        }
                                        throw new gh(sb.toString());
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        this.a = new Exception("abnormal exception", th);
                                        com.xiaomi.channel.commonutils.logger.b.a(th);
                                        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                        sb.append("SMACK: Could not connect to ");
                                        sb.append(next);
                                        sb.append(" port:");
                                        sb.append(i);
                                        sb.append(" err:");
                                        sb.append(this.a.getClass().getSimpleName());
                                        sb.append("\n");
                                        if (TextUtils.isEmpty(str2)) {
                                            string = next;
                                            str5 = str12;
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(str2);
                                            str5 = str12;
                                            sb2.append(str5);
                                            sb2.append(next);
                                            string = sb2.toString();
                                        }
                                        hk.a(next, this.a);
                                        if (csVar != null) {
                                            csVar.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                        }
                                        String str13 = str3;
                                        if (TextUtils.equals(str13, bk.m644a((Context) this.b))) {
                                            str11 = string;
                                            str6 = str5;
                                            it = it;
                                            str4 = str13;
                                            strM644a = str4;
                                            i3 = i2;
                                            it = it;
                                            str12 = str6;
                                            j2 = j;
                                            csVarA = csVar;
                                        } else {
                                            str11 = string;
                                            i3 = i2;
                                            z = false;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str12 = str12;
                                        str11 = str2;
                                        str4 = str3;
                                        str7 = str12;
                                        str8 = str4;
                                        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + next);
                                        sb.append("SMACK: Could not connect to ");
                                        sb.append(next);
                                        sb.append(" port:");
                                        sb.append(i);
                                        sb.append(" err:");
                                        sb.append(this.a.getClass().getSimpleName());
                                        sb.append("\n");
                                        if (TextUtils.isEmpty(str11)) {
                                            str9 = next;
                                        } else {
                                            str9 = str11 + str7 + next;
                                        }
                                        hk.a(next, this.a);
                                        if (csVar != null) {
                                            csVar.b(next, System.currentTimeMillis() - jCurrentTimeMillis, 0L, this.a);
                                        }
                                        if (!TextUtils.equals(str8, bk.m644a((Context) this.b))) {
                                            throw th;
                                        }
                                        str11 = str9;
                                        i3 = i2;
                                        z = false;
                                        cw.a().m709c();
                                        iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                                        if (!z) {
                                            hk.a(0, fh.BATCH_TCP_CONN_SUCCESS.a(), iElapsedRealtime, str11, i3);
                                            return;
                                        }
                                        if (this.h != j) {
                                            this.h = SystemClock.elapsedRealtime();
                                            hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
                                        } else {
                                            this.h = SystemClock.elapsedRealtime();
                                            hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
                                        }
                                        throw new gh(sb.toString());
                                    }
                                }
                            } else {
                                str2 = str11;
                                str3 = strM644a;
                                csVar = csVarA;
                                z = true;
                                j = 0;
                            }
                            this.g = SystemClock.elapsedRealtime();
                            com.xiaomi.channel.commonutils.logger.b.m538a("connected to " + next + " in " + this.f386a);
                            i3 = i2;
                            str11 = str2;
                        } catch (Exception e2) {
                            e = e2;
                            str3 = strM644a;
                            csVar = csVarA;
                            j = 0;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        csVar = csVarA;
                        str12 = str12;
                        j = 0;
                        str4 = strM644a;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str2 = str11;
                    str3 = strM644a;
                    csVar = csVarA;
                    j = 0;
                }
                cw.a().m709c();
                iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                if (!z) {
                    hk.a(0, fh.BATCH_TCP_CONN_SUCCESS.a(), iElapsedRealtime, str11, i3);
                    return;
                }
                if (this.h != j || SystemClock.elapsedRealtime() - this.h > 480000) {
                    this.h = SystemClock.elapsedRealtime();
                    hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
                }
                throw new gh(sb.toString());
            }
            j = j2;
            z = false;
            cw.a().m709c();
            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
            if (!z) {
                hk.a(0, fh.BATCH_TCP_CONN_SUCCESS.a(), iElapsedRealtime, str11, i3);
                return;
            }
            if (this.h != j) {
                this.h = SystemClock.elapsedRealtime();
                hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
            } else {
                this.h = SystemClock.elapsedRealtime();
                hk.a(0, fh.BATCH_TCP_CONN_FAIL.a(), iElapsedRealtime, str11, bk.c(this.b.getApplicationContext()) ? 1 : 0);
            }
            throw new gh(sb.toString());
            strM644a = str4;
            i3 = i2;
            it = it;
            str12 = str6;
            j2 = j;
            csVarA = csVar;
        }
    }

    cs a(String str) {
        cs csVarA = cw.a().a(str, false);
        if (!csVarA.b()) {
            gz.a(new gg(this, str));
        }
        return csVarA;
    }

    @Override // com.xiaomi.push.fw
    /* JADX INFO: renamed from: a */
    public String mo863a() {
        return this.d;
    }

    public Socket a() {
        return new Socket();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected synchronized void mo916a() {
    }

    protected synchronized void a(int i, Exception exc) {
        if (b() == 2) {
            return;
        }
        a(2, i, exc);
        this.f390a = "";
        try {
            this.f406a.close();
        } catch (Throwable unused) {
        }
        this.e = 0L;
        this.f = 0L;
    }

    protected void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            if (!bk.b(this.b)) {
                return;
            }
            int i = this.c + 1;
            this.c = i;
            if (i < 2) {
                return;
            }
            String strMo863a = mo863a();
            com.xiaomi.channel.commonutils.logger.b.m538a("max short conn time reached, sink down current host:" + strMo863a);
            a(strMo863a, 0L, exc);
        }
        this.c = 0;
    }

    protected void a(String str, long j, Exception exc) {
        cs csVarA = cw.a().a(fx.a(), false);
        if (csVarA != null) {
            csVarA.b(str, j, 0L, exc);
            cw.a().m709c();
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo854a(boolean z);

    @Override // com.xiaomi.push.fw
    public void a(fl[] flVarArr) throws gh {
        throw new gh("Don't support send Blob");
    }

    @Override // com.xiaomi.push.fw
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    @Override // com.xiaomi.push.fw
    public void b(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        mo854a(z);
        com.xiaomi.push.service.i.a(this.b).m1218c();
        if (z) {
            return;
        }
        this.b.a(new ge(this, 13, jElapsedRealtime, jCurrentTimeMillis), 10000L);
    }

    public String c() {
        return this.f390a;
    }

    public void c(int i, Exception exc) {
        this.b.a(new gf(this, 2, i, exc));
    }

    public synchronized void e() {
        try {
            if (!c() && !b()) {
                a(0, 0, (Exception) null);
                a(this.f387a);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new gh(e);
        }
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }
}
