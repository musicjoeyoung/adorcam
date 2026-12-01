package com.coremedia.iso.gui;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.swing.AbstractListModel;

/* JADX INFO: loaded from: classes.dex */
public class TrackListModel extends AbstractListModel {
    MovieBox a;
    List<TrackFragmentBox> b;
    Set<Long> c = new HashSet();

    public TrackListModel(IsoFile isoFile) {
        List listA = isoFile.a(MovieBox.class);
        if (listA.isEmpty()) {
            List<TrackFragmentBox> listA2 = isoFile.a(TrackFragmentBox.class, true);
            this.b = listA2;
            if (listA2 != null) {
                Iterator<TrackFragmentBox> it = listA2.iterator();
                while (it.hasNext()) {
                    this.c.add(Long.valueOf(it.next().l().r()));
                }
                return;
            }
            return;
        }
        MovieBox movieBox = (MovieBox) listA.get(0);
        this.a = movieBox;
        for (long j : movieBox.l()) {
            this.c.add(Long.valueOf(j));
        }
    }
}
