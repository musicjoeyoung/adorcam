package com.coremedia.iso.gui;

import com.googlecode.mp4parser.authoring.Sample;
import javax.swing.AbstractListModel;

/* JADX INFO: loaded from: classes.dex */
public class SampleListModel extends AbstractListModel {

    public static class Entry {
        Sample a;

        public String toString() {
            return "Entry{sample=" + this.a + '}';
        }
    }
}
