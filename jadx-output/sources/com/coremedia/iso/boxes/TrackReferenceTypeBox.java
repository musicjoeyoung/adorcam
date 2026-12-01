package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.reflect.Factory;

/* JADX INFO: loaded from: classes.dex */
public class TrackReferenceTypeBox extends AbstractBox {
    private static final /* synthetic */ JoinPoint.StaticPart n = null;
    private static final /* synthetic */ JoinPoint.StaticPart o = null;
    private long[] m;

    static {
        l();
    }

    private static /* synthetic */ void l() {
        Factory factory = new Factory("TrackReferenceTypeBox.java", TrackReferenceTypeBox.class);
        n = factory.a("method-execution", factory.a("1", "getTrackIds", "com.coremedia.iso.boxes.TrackReferenceTypeBox", "", "", "", "[J"), 40);
        o = factory.a("method-execution", factory.a("1", "toString", "com.coremedia.iso.boxes.TrackReferenceTypeBox", "", "", "", "java.lang.String"), 65);
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void a(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining() / 4;
        this.m = new long[iRemaining];
        for (int i = 0; i < iRemaining; i++) {
            this.m[i] = IsoTypeReader.j(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected void b(ByteBuffer byteBuffer) {
        for (long j : this.m) {
            IsoTypeWriter.a(byteBuffer, j);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    protected long f() {
        return this.m.length * 4;
    }

    public String toString() {
        RequiresParseDetailAspect.b().a(Factory.a(o, this, this));
        StringBuilder sb = new StringBuilder("TrackReferenceTypeBox[type=");
        sb.append(c());
        for (int i = 0; i < this.m.length; i++) {
            sb.append(";trackId");
            sb.append(i);
            sb.append("=");
            sb.append(this.m[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}
