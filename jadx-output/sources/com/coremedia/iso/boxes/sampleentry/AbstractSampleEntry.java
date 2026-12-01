package com.coremedia.iso.boxes.sampleentry;

import com.googlecode.mp4parser.AbstractContainerBox;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractSampleEntry extends AbstractContainerBox implements SampleEntry {
    protected int n;

    protected AbstractSampleEntry(String str) {
        super(str);
        this.n = 1;
    }

    public void a(int i) {
        this.n = i;
    }
}
