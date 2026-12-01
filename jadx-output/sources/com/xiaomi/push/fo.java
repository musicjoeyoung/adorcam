package com.xiaomi.push;

import android.os.Build;
import com.blankj.utilcode.constant.TimeConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
public class fo {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fs f364a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private OutputStream f365a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f368a;
    private int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    ByteBuffer f366a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ByteBuffer f369b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f367a = new Adler32();

    fo(OutputStream outputStream, fs fsVar) {
        this.f365a = new BufferedOutputStream(outputStream);
        this.f364a = fsVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.a = timeZone.getRawOffset() / TimeConstants.HOUR;
        this.b = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(fl flVar) {
        int iC = flVar.c();
        if (iC > 32768) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Blob size=" + iC + " should be less than 32768 Drop blob chid=" + flVar.a() + " id=" + flVar.e());
            return 0;
        }
        this.f366a.clear();
        int i = iC + 12;
        if (i > this.f366a.capacity() || this.f366a.capacity() > 4096) {
            this.f366a = ByteBuffer.allocate(i);
        }
        this.f366a.putShort((short) -15618);
        this.f366a.putShort((short) 5);
        this.f366a.putInt(iC);
        int iPosition = this.f366a.position();
        this.f366a = flVar.mo842a(this.f366a);
        if (!"CONN".equals(flVar.m841a())) {
            if (this.f368a == null) {
                this.f368a = this.f364a.m856a();
            }
            com.xiaomi.push.service.bi.a(this.f368a, this.f366a.array(), true, iPosition, iC);
        }
        this.f367a.reset();
        this.f367a.update(this.f366a.array(), 0, this.f366a.position());
        this.f369b.putInt(0, (int) this.f367a.getValue());
        this.f365a.write(this.f366a.array(), 0, this.f366a.position());
        this.f365a.write(this.f369b.array(), 0, 4);
        this.f365a.flush();
        int iPosition2 = this.f366a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + flVar.m841a() + ";chid=" + flVar.a() + ";len=" + iPosition2 + "}");
        return iPosition2;
    }

    public void a() {
        ef.e eVar = new ef.e();
        eVar.a(106);
        eVar.a(Build.MODEL);
        eVar.b(w.m1238a());
        eVar.c(com.xiaomi.push.service.bo.m1201a());
        eVar.b(46);
        eVar.d(this.f364a.b());
        eVar.e(this.f364a.mo916a());
        eVar.f(Locale.getDefault().toString());
        eVar.c(Build.VERSION.SDK_INT);
        byte[] bArrMo871a = this.f364a.mo916a().mo871a();
        if (bArrMo871a != null) {
            eVar.a(ef.b.a(bArrMo871a));
        }
        fl flVar = new fl();
        flVar.a(0);
        flVar.a("CONN", (String) null);
        flVar.a(0L, "xiaomi.com", null);
        flVar.a(eVar.a(), (String) null);
        a(flVar);
        com.xiaomi.channel.commonutils.logger.b.m538a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=46 tz=" + this.a + Constants.COLON_SEPARATOR + this.b + " Model=" + Build.MODEL + " os=" + Build.VERSION.INCREMENTAL);
    }

    public void b() throws IOException {
        fl flVar = new fl();
        flVar.a("CLOSE", (String) null);
        a(flVar);
        this.f365a.close();
    }
}
