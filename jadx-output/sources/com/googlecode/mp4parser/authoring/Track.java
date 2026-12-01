package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface Track {
    List<Sample> a();

    long[] b();

    String c();

    SampleDescriptionBox d();

    long e();

    Box f();

    List<CompositionTimeToSample.Entry> g();

    TrackMetaData h();

    List<SampleDependencyTypeBox.Entry> i();

    long[] j();
}
