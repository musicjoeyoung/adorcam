package com.googlecode.mp4parser.authoring.tracks;

import com.bumptech.glide.load.Key;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom;
import com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderAtom;
import com.googlecode.mp4parser.boxes.apple.GenericMediaHeaderTextAtom;
import com.googlecode.mp4parser.boxes.apple.QuicktimeTextSampleEntry;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class QuicktimeTextTrackImpl extends AbstractTrack {
    TrackMetaData a = new TrackMetaData();
    List<Line> c = new LinkedList();
    SampleDescriptionBox b = new SampleDescriptionBox();

    public static class Line {
        long a;
        long b;
        String c;
    }

    public QuicktimeTextTrackImpl() {
        QuicktimeTextSampleEntry quicktimeTextSampleEntry = new QuicktimeTextSampleEntry();
        quicktimeTextSampleEntry.a(1);
        this.b.a((Box) quicktimeTextSampleEntry);
        this.a.a(new Date());
        this.a.b(new Date());
        this.a.a(1000L);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> a() {
        LinkedList linkedList = new LinkedList();
        long j = 0;
        for (Line line : this.c) {
            long j2 = line.a - j;
            if (j2 > 0) {
                linkedList.add(new SampleImpl(ByteBuffer.wrap(new byte[2])));
            } else if (j2 < 0) {
                throw new Error("Subtitle display times may not intersect");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(line.c.getBytes(Key.STRING_CHARSET_NAME).length);
                dataOutputStream.write(line.c.getBytes(Key.STRING_CHARSET_NAME));
                dataOutputStream.close();
                linkedList.add(new SampleImpl(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())));
                j = line.b;
            } catch (IOException unused) {
                throw new Error("VM is broken. Does not support UTF-8");
            }
        }
        return linkedList;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] b() {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        for (Line line : this.c) {
            long j2 = line.a - j;
            if (j2 > 0) {
                arrayList.add(Long.valueOf(j2));
            } else if (j2 < 0) {
                throw new Error("Subtitle display times may not intersect");
            }
            arrayList.add(Long.valueOf(line.b - line.a));
            j = line.b;
        }
        long[] jArr = new long[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String c() {
        return "text";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox d() {
        return this.b;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public Box f() {
        GenericMediaHeaderAtom genericMediaHeaderAtom = new GenericMediaHeaderAtom();
        genericMediaHeaderAtom.a(new BaseMediaInfoAtom());
        genericMediaHeaderAtom.a(new GenericMediaHeaderTextAtom());
        return genericMediaHeaderAtom;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> g() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData h() {
        return this.a;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> i() {
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public long[] j() {
        return null;
    }
}
