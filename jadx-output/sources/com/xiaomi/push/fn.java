package com.xiaomi.push;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
class fn {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fs f358a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private InputStream f359a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f362a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f363a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ByteBuffer f360a = ByteBuffer.allocate(2048);
    private ByteBuffer b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Adler32 f361a = new Adler32();
    private fq a = new fq();

    fn(InputStream inputStream, fs fsVar) {
        this.f359a = new BufferedInputStream(inputStream);
        this.f358a = fsVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00be  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x00cf, please report this as an issue */
    private ByteBuffer a() throws IOException {
        ByteBuffer byteBufferAllocate;
        int i;
        byte[] bArr;
        this.f360a.clear();
        a(this.f360a, 8);
        short s = this.f360a.getShort(0);
        short s2 = this.f360a.getShort(2);
        if (s != -15618 || s2 != 5) {
            throw new IOException("Malformed Input");
        }
        int i2 = this.f360a.getInt(4);
        int iPosition = this.f360a.position();
        if (i2 > 32768) {
            throw new IOException("Blob size too large");
        }
        if (i2 + 4 <= this.f360a.remaining()) {
            if (this.f360a.capacity() > 4096 && i2 < 2048) {
                byteBufferAllocate = ByteBuffer.allocate(2048);
                byteBufferAllocate.put(this.f360a.array(), 0, this.f360a.arrayOffset() + this.f360a.position());
            }
            a(this.f360a, i2);
            this.b.clear();
            a(this.b, 4);
            this.b.position(0);
            i = this.b.getInt();
            this.f361a.reset();
            this.f361a.update(this.f360a.array(), 0, this.f360a.position());
            if (i == ((int) this.f361a.getValue())) {
                bArr = this.f363a;
                if (bArr != null) {
                    com.xiaomi.push.service.bi.a(bArr, this.f360a.array(), true, iPosition, i2);
                }
                return this.f360a;
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("CRC = " + ((int) this.f361a.getValue()) + " and " + i);
            throw new IOException("Corrupted Blob bad CRC");
        }
        byteBufferAllocate = ByteBuffer.allocate(i2 + 2048);
        byteBufferAllocate.put(this.f360a.array(), 0, this.f360a.arrayOffset() + this.f360a.position());
        this.f360a = byteBufferAllocate;
        a(this.f360a, i2);
        this.b.clear();
        a(this.b, 4);
        this.b.position(0);
        i = this.b.getInt();
        this.f361a.reset();
        this.f361a.update(this.f360a.array(), 0, this.f360a.position());
        if (i == ((int) this.f361a.getValue())) {
            bArr = this.f363a;
            if (bArr != null) {
                com.xiaomi.push.service.bi.a(bArr, this.f360a.array(), true, iPosition, i2);
            }
            return this.f360a;
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("CRC = " + ((int) this.f361a.getValue()) + " and " + i);
        throw new IOException("Corrupted Blob bad CRC");
    }

    private void a(ByteBuffer byteBuffer, int i) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i2 = this.f359a.read(byteBuffer.array(), iPosition, i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i -= i2;
            iPosition += i2;
        } while (i > 0);
        byteBuffer.position(iPosition);
    }

    private void c() throws IOException {
        String string;
        StringBuilder sb;
        boolean z = false;
        this.f362a = false;
        fl flVarM849a = m849a();
        if ("CONN".equals(flVarM849a.m841a())) {
            ef.f fVarA = ef.f.a(flVarM849a.m845a());
            if (fVarA.m792a()) {
                this.f358a.a(fVarA.m791a());
                z = true;
            }
            if (fVarA.c()) {
                ef.b bVarM790a = fVarA.m790a();
                fl flVar = new fl();
                flVar.a("SYNC", "CONF");
                flVar.a(bVarM790a.a(), (String) null);
                this.f358a.a(flVar);
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("[Slim] CONN: host = " + fVarA.m793b());
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m538a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f363a = this.f358a.m856a();
        while (!this.f362a) {
            fl flVarM849a2 = m849a();
            this.f358a.c();
            short sM843a = flVarM849a2.m843a();
            if (sM843a != 1) {
                if (sM843a != 2) {
                    if (sM843a != 3) {
                        string = "[Slim] unknow blob type " + ((int) flVarM849a2.m843a());
                        com.xiaomi.channel.commonutils.logger.b.m538a(string);
                    } else {
                        try {
                            this.f358a.b(this.a.a(flVarM849a2.m845a(), this.f358a));
                        } catch (Exception e) {
                            e = e;
                            sb = new StringBuilder("[Slim] Parse packet from Blob chid=");
                            sb.append(flVarM849a2.a());
                            sb.append("; Id=");
                            sb.append(flVarM849a2.e());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            string = sb.toString();
                            com.xiaomi.channel.commonutils.logger.b.m538a(string);
                        }
                    }
                } else if ("SECMSG".equals(flVarM849a2.m841a()) && ((flVarM849a2.a() == 2 || flVarM849a2.a() == 3) && TextUtils.isEmpty(flVarM849a2.m847b()))) {
                    try {
                        this.f358a.b(this.a.a(flVarM849a2.m846a(com.xiaomi.push.service.az.a().a(Integer.valueOf(flVarM849a2.a()).toString(), flVarM849a2.g()).h), this.f358a));
                    } catch (Exception e2) {
                        e = e2;
                        sb = new StringBuilder("[Slim] Parse packet from Blob chid=");
                        sb.append(flVarM849a2.a());
                        sb.append("; Id=");
                        sb.append(flVarM849a2.e());
                        sb.append(" failure:");
                        sb.append(e.getMessage());
                        string = sb.toString();
                        com.xiaomi.channel.commonutils.logger.b.m538a(string);
                    }
                }
            }
            this.f358a.a(flVarM849a2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    fl m849a() throws IOException {
        int iPosition;
        try {
            ByteBuffer byteBufferA = a();
            iPosition = byteBufferA.position();
            try {
                byteBufferA.flip();
                byteBufferA.position(8);
                fl frVar = iPosition == 8 ? new fr() : fl.a(byteBufferA.slice());
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + frVar.m841a() + ";chid=" + frVar.a() + ";len=" + iPosition + "}");
                return frVar;
            } catch (IOException e) {
                e = e;
                if (iPosition == 0) {
                    iPosition = this.f360a.position();
                }
                StringBuilder sb = new StringBuilder("[Slim] read Blob [");
                byte[] bArrArray = this.f360a.array();
                if (iPosition > 128) {
                    iPosition = 128;
                }
                sb.append(aj.a(bArrArray, 0, iPosition));
                sb.append("] Err:");
                sb.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
            iPosition = 0;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m850a() throws IOException {
        try {
            c();
        } catch (IOException e) {
            if (!this.f362a) {
                throw e;
            }
        }
    }

    void b() {
        this.f362a = true;
    }
}
