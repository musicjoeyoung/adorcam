package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;

/* JADX INFO: loaded from: classes.dex */
public class TrackBox extends AbstractContainerBox {
    private SampleTableBox n;

    public TrackBox() {
        super("trak");
    }

    public MediaBox l() {
        for (Box box : g()) {
            if (box instanceof MediaBox) {
                return (MediaBox) box;
            }
        }
        return null;
    }

    public SampleTableBox m() {
        MediaInformationBox mediaInformationBoxN;
        SampleTableBox sampleTableBox = this.n;
        if (sampleTableBox != null) {
            return sampleTableBox;
        }
        MediaBox mediaBoxL = l();
        if (mediaBoxL == null || (mediaInformationBoxN = mediaBoxL.n()) == null) {
            return null;
        }
        SampleTableBox sampleTableBoxM = mediaInformationBoxN.m();
        this.n = sampleTableBoxM;
        return sampleTableBoxM;
    }

    public TrackHeaderBox n() {
        for (Box box : g()) {
            if (box instanceof TrackHeaderBox) {
                return (TrackHeaderBox) box;
            }
        }
        return null;
    }
}
