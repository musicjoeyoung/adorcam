package com.coremedia.iso.gui.hex;

import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import javax.swing.JComponent;

/* JADX INFO: loaded from: classes.dex */
public class JHexEditorASCII extends JComponent implements MouseListener, KeyListener {
    public JHexEditorASCII(JHexEditor jHexEditor) {
        addMouseListener(this);
        addKeyListener(this);
        addFocusListener(jHexEditor);
    }
}
