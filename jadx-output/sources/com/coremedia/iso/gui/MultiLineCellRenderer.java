package com.coremedia.iso.gui;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.ListCellRenderer;

/* JADX INFO: loaded from: classes.dex */
public class MultiLineCellRenderer implements ListCellRenderer {
    private JPanel a;
    private JTextArea b;

    public MultiLineCellRenderer() {
        JPanel jPanel = new JPanel();
        this.a = jPanel;
        jPanel.setLayout(new BorderLayout());
        JTextArea jTextArea = new JTextArea();
        this.b = jTextArea;
        jTextArea.setLineWrap(false);
        this.b.setWrapStyleWord(true);
        this.a.add(this.b, "Center");
    }
}
