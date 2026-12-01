package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class fl {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f353a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ef.a f354a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f355a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f356a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private byte[] f357b;
    private static String b = gy.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    private static long a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final byte[] f352a = new byte[0];

    public fl() {
        this.f356a = (short) 2;
        this.f357b = f352a;
        this.f355a = null;
        this.f354a = new ef.a();
        this.f353a = 1;
    }

    fl(ef.a aVar, short s, byte[] bArr) {
        this.f355a = null;
        this.f354a = aVar;
        this.f356a = s;
        this.f357b = bArr;
        this.f353a = 2;
    }

    @Deprecated
    public static fl a(gn gnVar, String str) {
        int i;
        fl flVar = new fl();
        try {
            i = Integer.parseInt(gnVar.k());
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        flVar.a(i);
        flVar.a(gnVar.j());
        flVar.c(gnVar.m());
        flVar.b(gnVar.n());
        flVar.a("XMLMSG", (String) null);
        try {
            flVar.a(gnVar.mo922a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                flVar.a((short) 3);
            } else {
                flVar.a((short) 2);
                flVar.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Blob setPayload err： " + e2.getMessage());
        }
        return flVar;
    }

    static fl a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s = byteBufferSlice.getShort(0);
            short s2 = byteBufferSlice.getShort(2);
            int i = byteBufferSlice.getInt(4);
            ef.a aVar = new ef.a();
            aVar.a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            byteBufferSlice.position(s2 + 8);
            byteBufferSlice.get(bArr, 0, i);
            return new fl(aVar, s, bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    public static synchronized String d() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(b);
        long j = a;
        a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public int a() {
        return this.f354a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m841a() {
        return this.f354a.m752c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    ByteBuffer mo842a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f356a);
        byteBuffer.putShort((short) this.f354a.a());
        byteBuffer.putInt(this.f357b.length);
        int iPosition = byteBuffer.position();
        this.f354a.a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f354a.a());
        byteBuffer.position(iPosition + this.f354a.a());
        byteBuffer.put(this.f357b);
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public short m843a() {
        return this.f356a;
    }

    public void a(int i) {
        this.f354a.a(i);
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f354a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f354a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f354a.b(str2);
    }

    public void a(String str) {
        this.f354a.e(str);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f354a.c(str);
        this.f354a.m747a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f354a.d(str2);
    }

    public void a(short s) {
        this.f356a = s;
    }

    public void a(byte[] bArr, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f354a.c(0);
            this.f357b = bArr;
        } else {
            this.f354a.c(1);
            this.f357b = com.xiaomi.push.service.bi.a(com.xiaomi.push.service.bi.a(str, e()), bArr);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m844a() {
        return this.f354a.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m845a() {
        return fm.a(this, this.f357b);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m846a(String str) {
        if (this.f354a.e() == 1) {
            return fm.a(this, com.xiaomi.push.service.bi.a(com.xiaomi.push.service.bi.a(str, e()), this.f357b));
        }
        if (this.f354a.e() == 0) {
            return fm.a(this, this.f357b);
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("unknow cipher = " + this.f354a.e());
        return fm.a(this, this.f357b);
    }

    public int b() {
        return this.f354a.f();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m847b() {
        return this.f354a.m754d();
    }

    public void b(String str) {
        this.f355a = str;
    }

    public int c() {
        return this.f354a.b() + 8 + this.f357b.length;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m848c() {
        return this.f354a.m758f();
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.indexOf("@");
        try {
            long j = Long.parseLong(str.substring(0, iIndexOf));
            int iIndexOf2 = str.indexOf("/", iIndexOf);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            String strSubstring2 = str.substring(iIndexOf2 + 1);
            this.f354a.a(j);
            this.f354a.a(strSubstring);
            this.f354a.b(strSubstring2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Blob parse user err " + e.getMessage());
        }
    }

    public String e() {
        String strM756e = this.f354a.m756e();
        if ("ID_NOT_AVAILABLE".equals(strM756e)) {
            return null;
        }
        if (this.f354a.g()) {
            return strM756e;
        }
        String strD = d();
        this.f354a.e(strD);
        return strD;
    }

    public String f() {
        return this.f355a;
    }

    public String g() {
        if (!this.f354a.m751b()) {
            return null;
        }
        return Long.toString(this.f354a.m746a()) + "@" + this.f354a.m748a() + "/" + this.f354a.m750b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + e() + "; cmd=" + m841a() + "; type=" + ((int) m843a()) + "; from=" + g() + " ]";
    }
}
