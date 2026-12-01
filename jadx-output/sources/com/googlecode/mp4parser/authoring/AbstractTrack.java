package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractTrack implements Track {
    @Override // com.googlecode.mp4parser.authoring.Track
    public long e() {
        long j = 0;
        for (long j2 : b()) {
            j += j2;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return null;
    }
}
