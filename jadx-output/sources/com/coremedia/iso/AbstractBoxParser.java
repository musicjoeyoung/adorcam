package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBoxParser implements BoxParser {
    private static Logger b = Logger.getLogger(AbstractBoxParser.class.getName());
    ThreadLocal<ByteBuffer> a = new ThreadLocal<ByteBuffer>(this) { // from class: com.coremedia.iso.AbstractBoxParser.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteBuffer initialValue() {
            return ByteBuffer.allocate(32);
        }
    };

    @Override // com.coremedia.iso.BoxParser
    public Box a(DataSource dataSource, Container container) throws EOFException {
        long jL;
        long j;
        this.a.get().rewind().limit(8);
        int i = 0;
        do {
            i += dataSource.read(this.a.get());
            if (i == 8) {
                this.a.get().rewind();
                long j2 = IsoTypeReader.j(this.a.get());
                byte[] bArr = null;
                if (j2 < 8 && j2 > 1) {
                    b.severe("Plausibility check failed: size < 8 (size = " + j2 + "). Stop parsing!");
                    return null;
                }
                String strA = IsoTypeReader.a(this.a.get());
                if (j2 == 1) {
                    this.a.get().limit(16);
                    dataSource.read(this.a.get());
                    this.a.get().position(8);
                    jL = IsoTypeReader.l(this.a.get()) - 16;
                } else {
                    if (j2 == 0) {
                        dataSource.size();
                        dataSource.f();
                        StringBuilder sb = new StringBuilder("'");
                        sb.append(strA);
                        sb.append("' with '");
                        sb.append(container instanceof Box ? ((Box) container).c() : "IsoFile");
                        sb.append("' as parent has length == 0. That's not supported");
                        throw new RuntimeException(sb.toString());
                    }
                    jL = j2 - 8;
                }
                if ("uuid".equals(strA)) {
                    this.a.get().limit(this.a.get().limit() + 16);
                    dataSource.read(this.a.get());
                    byte[] bArr2 = new byte[16];
                    for (int iPosition = this.a.get().position() - 16; iPosition < this.a.get().position(); iPosition++) {
                        bArr2[iPosition - (this.a.get().position() - 16)] = this.a.get().get(iPosition);
                    }
                    j = jL - 16;
                    bArr = bArr2;
                } else {
                    j = jL;
                }
                Box boxA = a(strA, bArr, container instanceof Box ? ((Box) container).c() : "");
                boxA.a(container);
                this.a.get().rewind();
                boxA.a(dataSource, this.a.get(), j, this);
                return boxA;
            }
        } while (i >= 0);
        throw new EOFException();
    }

    public abstract Box a(String str, byte[] bArr, String str2);
}
