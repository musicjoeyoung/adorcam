package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MovieBox extends AbstractContainerBox {
    public MovieBox() {
        super("moov");
    }

    public long[] l() {
        List listA = a(TrackBox.class);
        long[] jArr = new long[listA.size()];
        for (int i = 0; i < listA.size(); i++) {
            jArr[i] = ((TrackBox) listA.get(i)).n().t();
        }
        return jArr;
    }
}
