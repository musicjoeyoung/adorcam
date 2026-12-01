package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.util.LazyList;
import com.googlecode.mp4parser.util.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class BasicContainer implements Container, Iterator<Box> {
    private static Logger h = Logger.a(AbstractContainerBox.class);
    private static final Box i = new AbstractBox("eof ") { // from class: com.googlecode.mp4parser.BasicContainer.1
        @Override // com.googlecode.mp4parser.AbstractBox
        protected void a(ByteBuffer byteBuffer) {
        }

        @Override // com.googlecode.mp4parser.AbstractBox
        protected void b(ByteBuffer byteBuffer) {
        }

        @Override // com.googlecode.mp4parser.AbstractBox
        protected long f() {
            return 0L;
        }
    };
    protected BoxParser b;
    protected DataSource c;
    private List<Box> a = new ArrayList();
    Box d = null;
    long e = 0;
    long f = 0;
    long g = 0;

    @Override // com.coremedia.iso.boxes.Container
    public ByteBuffer a(long j, long j2) {
        ByteBuffer byteBufferB;
        synchronized (this.c) {
            byteBufferB = this.c.b(this.f + j, j2);
        }
        return byteBufferB;
    }

    @Override // com.coremedia.iso.boxes.Container
    public <T extends Box> List<T> a(Class<T> cls) {
        return a((Class) cls, false);
    }

    @Override // com.coremedia.iso.boxes.Container
    public <T extends Box> List<T> a(Class<T> cls, boolean z) {
        ArrayList arrayList = new ArrayList(2);
        for (Box box : g()) {
            if (cls.isInstance(box)) {
                arrayList.add(box);
            }
            if (z && (box instanceof Container)) {
                arrayList.addAll(((Container) box).a(cls, z));
            }
        }
        return arrayList;
    }

    public void a(Box box) {
        this.a = new ArrayList(g());
        box.a(this);
        this.a.add(box);
    }

    public void a(DataSource dataSource, long j, BoxParser boxParser) {
        this.c = dataSource;
        long jF = dataSource.f();
        this.f = jF;
        this.e = jF;
        dataSource.a(dataSource.f() + j);
        this.g = dataSource.f();
        this.b = boxParser;
    }

    @Override // com.coremedia.iso.boxes.Container
    public final void b(WritableByteChannel writableByteChannel) {
        Iterator<Box> it = g().iterator();
        while (it.hasNext()) {
            it.next().a(writableByteChannel);
        }
    }

    @Override // com.coremedia.iso.boxes.Container
    public List<Box> g() {
        return (this.c == null || this.d == i) ? this.a : new LazyList(this.a, this);
    }

    protected long h() {
        long jA = 0;
        for (int i2 = 0; i2 < g().size(); i2++) {
            jA += this.a.get(i2).a();
        }
        return jA;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Box box = this.d;
        if (box == i) {
            return false;
        }
        if (box != null) {
            return true;
        }
        try {
            this.d = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.d = i;
            return false;
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Box next() {
        Box boxA;
        Box box = this.d;
        if (box != null && box != i) {
            this.d = null;
            return box;
        }
        h.a("Parsing next() box");
        DataSource dataSource = this.c;
        if (dataSource == null || this.e >= this.g) {
            this.d = i;
            throw new NoSuchElementException();
        }
        try {
            synchronized (dataSource) {
                this.c.a(this.e);
                boxA = this.b.a(this.c, this);
                this.e = this.c.f();
            }
            return boxA;
        } catch (EOFException unused) {
            throw new NoSuchElementException();
        } catch (IOException unused2) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            if (i2 > 0) {
                sb.append(";");
            }
            sb.append(this.a.get(i2).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
