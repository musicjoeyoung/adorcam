package org.jdesktop.application;

import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.FlavorListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.JComponent;
import javax.swing.event.CaretListener;
import javax.swing.text.Caret;
import javax.swing.text.JTextComponent;

/* JADX INFO: loaded from: classes2.dex */
class TextActions extends AbstractBean {
    private final ApplicationContext b;
    private final CaretListener c;
    private final PropertyChangeListener d;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;
    private boolean j = false;
    private final javax.swing.Action e = new AbstractAction(this) { // from class: org.jdesktop.application.TextActions.1
    };

    private final class ClipboardListener implements FlavorListener {
        private ClipboardListener(TextActions textActions) {
        }
    }

    private final class TextComponentCaretListener implements CaretListener {
        private TextComponentCaretListener(TextActions textActions) {
        }
    }

    private final class TextComponentPCL implements PropertyChangeListener {
        private TextComponentPCL() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            String propertyName = propertyChangeEvent.getPropertyName();
            if (propertyName == null || "editable".equals(propertyName)) {
                TextActions.this.b((JTextComponent) propertyChangeEvent.getSource());
            }
        }
    }

    public TextActions(ApplicationContext applicationContext) {
        this.b = applicationContext;
        this.c = new TextComponentCaretListener();
        this.d = new TextComponentPCL();
        a().addFlavorListener(new ClipboardListener());
    }

    private Clipboard a() {
        return b().d();
    }

    private void a(JTextComponent jTextComponent) {
        ActionMap actionMap = jTextComponent.getActionMap();
        if (actionMap.get("TextActions.markerAction") == null) {
            actionMap.put("TextActions.markerAction", this.e);
            ApplicationActionMap applicationActionMapA = b().a(getClass(), this);
            for (Object obj : applicationActionMapA.keys()) {
                actionMap.put(obj, applicationActionMapA.get(obj));
            }
        }
    }

    private ApplicationContext b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JTextComponent jTextComponent) {
        Caret caret = jTextComponent.getCaret();
        int dot = caret.getDot();
        int mark = caret.getMark();
        boolean z = true;
        boolean z2 = dot != mark;
        boolean zIsEditable = jTextComponent.isEditable();
        a(z2);
        b(zIsEditable && z2);
        c(zIsEditable && z2);
        e(zIsEditable && Math.abs(mark - dot) != jTextComponent.getDocument().getLength());
        try {
            boolean zIsDataFlavorAvailable = a().isDataFlavorAvailable(DataFlavor.stringFlavor);
            if (!zIsEditable || !zIsDataFlavorAvailable) {
                z = false;
            }
            d(z);
        } catch (IllegalStateException unused) {
            d(zIsEditable);
        }
    }

    void a(JComponent jComponent, JComponent jComponent2) {
        if (jComponent instanceof JTextComponent) {
            JTextComponent jTextComponent = (JTextComponent) jComponent;
            jTextComponent.removeCaretListener(this.c);
            jTextComponent.removePropertyChangeListener(this.d);
        }
        if (jComponent2 instanceof JTextComponent) {
            JTextComponent jTextComponent2 = (JTextComponent) jComponent2;
            a(jTextComponent2);
            b(jTextComponent2);
            jTextComponent2.addCaretListener(this.c);
            jTextComponent2.addPropertyChangeListener(this.d);
            return;
        }
        if (jComponent2 == null) {
            a(false);
            b(false);
            d(false);
            c(false);
            e(false);
        }
    }

    public void a(boolean z) {
        boolean z2 = this.f;
        this.f = z;
        a("copyEnabled", Boolean.valueOf(z2), Boolean.valueOf(this.f));
    }

    public void b(boolean z) {
        boolean z2 = this.g;
        this.g = z;
        a("cutEnabled", Boolean.valueOf(z2), Boolean.valueOf(this.g));
    }

    public void c(boolean z) {
        boolean z2 = this.i;
        this.i = z;
        a("deleteEnabled", Boolean.valueOf(z2), Boolean.valueOf(this.i));
    }

    public void d(boolean z) {
        boolean z2 = this.h;
        this.h = z;
        a("pasteEnabled", Boolean.valueOf(z2), Boolean.valueOf(this.h));
    }

    public void e(boolean z) {
        boolean z2 = this.j;
        this.j = z;
        a("selectAllEnabled", Boolean.valueOf(z2), Boolean.valueOf(this.j));
    }
}
