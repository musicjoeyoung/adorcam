package com.coremedia.iso.gui.hex;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.AdjustmentListener;
import java.awt.event.FocusListener;
import java.awt.event.MouseWheelListener;
import java.nio.ByteBuffer;
import javax.swing.JPanel;
import javax.swing.JScrollBar;

/* JADX INFO: loaded from: classes.dex */
public class JHexEditor extends JPanel implements FocusListener, AdjustmentListener, MouseWheelListener {
    protected static Font d = new Font("Monospaced", 0, 12);
    private JScrollBar b;
    public boolean a = false;
    private int c = 10;

    private class Caja extends JPanel {
        private Caja(JHexEditor jHexEditor) {
        }
    }

    private class Columnas extends JPanel {
        public Columnas(JHexEditor jHexEditor) {
            setLayout(new BorderLayout(1, 1));
        }
    }

    private class Filas extends JPanel {
        public Filas(JHexEditor jHexEditor) {
            setLayout(new BorderLayout(1, 1));
        }
    }

    public JHexEditor(ByteBuffer byteBuffer) {
        addMouseWheelListener(this);
        JScrollBar jScrollBar = new JScrollBar(1);
        this.b = jScrollBar;
        jScrollBar.addAdjustmentListener(this);
        this.b.setMinimum(0);
        this.b.setMaximum(byteBuffer.limit() / a());
        JPanel jPanel = new JPanel(new BorderLayout(1, 1));
        jPanel.add(new JHexEditorHEX(this), "Center");
        jPanel.add(new Columnas(this), "North");
        JPanel jPanel2 = new JPanel(new BorderLayout(1, 1));
        jPanel2.add(new Filas(this), "Center");
        jPanel2.add(new Caja(), "North");
        JPanel jPanel3 = new JPanel(new BorderLayout(1, 1));
        jPanel3.add(this.b, "East");
        jPanel3.add(new JHexEditorASCII(this), "Center");
        jPanel3.add(new Caja(), "North");
        JPanel jPanel4 = new JPanel();
        jPanel4.setLayout(new BorderLayout(1, 1));
        jPanel4.add(jPanel, "Center");
        jPanel4.add(jPanel2, "West");
        jPanel4.add(jPanel3, "East");
        setLayout(new BorderLayout(1, 1));
        add(jPanel4, "Center");
    }

    protected int a() {
        if (this.a) {
            System.err.println("numberOfVisibleLines: " + this.c);
        }
        return this.c;
    }
}
