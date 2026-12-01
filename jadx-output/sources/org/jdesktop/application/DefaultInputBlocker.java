package org.jdesktop.application;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.swing.InputVerifier;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.RootPaneContainer;
import javax.swing.Timer;
import javax.swing.event.MouseInputAdapter;
import org.jdesktop.application.utils.SwingHelper;

/* JADX INFO: loaded from: classes2.dex */
final class DefaultInputBlocker extends Task.InputBlocker {
    private static final Logger g = Logger.getLogger(DefaultInputBlocker.class.getName());
    private JDialog f;

    /* JADX INFO: renamed from: org.jdesktop.application.DefaultInputBlocker$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Task.BlockingScope.values().length];
            a = iArr;
            try {
                iArr[Task.BlockingScope.ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Task.BlockingScope.COMPONENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Task.BlockingScope.WINDOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Task.BlockingScope.APPLICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class BusyGlassPane extends JPanel {
        BusyGlassPane() {
            super((LayoutManager) null, false);
            setVisible(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(3));
            MouseInputAdapter mouseInputAdapter = new MouseInputAdapter(this) { // from class: org.jdesktop.application.DefaultInputBlocker.BusyGlassPane.1
            };
            addMouseMotionListener(mouseInputAdapter);
            addMouseListener(mouseInputAdapter);
        }
    }

    private List<Component> a(Component component) {
        ArrayList arrayList = new ArrayList();
        a(component, arrayList);
        return arrayList;
    }

    private void a(Component component, List<Component> list) {
        String name = component.getName();
        if (name != null && name.startsWith("BlockingDialog")) {
            list.add(component);
        }
        if (component instanceof Container) {
            for (Component component2 : ((Container) component).getComponents()) {
                a(component2, list);
            }
        }
    }

    private void a(JOptionPane jOptionPane) {
        Object message = jOptionPane.getMessage();
        if (message instanceof String) {
            Font font = jOptionPane.getFont();
            final JTextArea jTextArea = new JTextArea((String) message);
            jTextArea.setFont(font);
            jTextArea.setMargin(new Insets(0, 0, jTextArea.getFontMetrics(font).getHeight(), 24));
            jTextArea.setEditable(false);
            jTextArea.setWrapStyleWord(true);
            jTextArea.setBackground(jOptionPane.getBackground());
            JPanel jPanel = new JPanel(new BorderLayout());
            jPanel.add(jTextArea, "Center");
            final JProgressBar jProgressBar = new JProgressBar();
            jProgressBar.setName("BlockingDialog.progressBar");
            jProgressBar.setIndeterminate(true);
            e().addPropertyChangeListener(new PropertyChangeListener() { // from class: org.jdesktop.application.DefaultInputBlocker.3
                @Override // java.beans.PropertyChangeListener
                public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
                    if ("progress".equals(propertyChangeEvent.getPropertyName())) {
                        jProgressBar.setIndeterminate(false);
                        jProgressBar.setValue(((Integer) propertyChangeEvent.getNewValue()).intValue());
                        DefaultInputBlocker.this.a(jProgressBar);
                    } else if ("message".equals(propertyChangeEvent.getPropertyName())) {
                        jTextArea.setText((String) propertyChangeEvent.getNewValue());
                    }
                }
            });
            jPanel.add(jProgressBar, "South");
            b((Component) jPanel);
            if (jProgressBar.getClientProperty("progressBarStringFormat") == null) {
                jProgressBar.putClientProperty("progressBarStringFormat", jProgressBar.getString());
            }
            jProgressBar.setString("");
            jOptionPane.setMessage(jPanel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JProgressBar jProgressBar) {
        String str;
        if (jProgressBar.isStringPainted()) {
            String str2 = (String) jProgressBar.getClientProperty("progressBarStringFormat");
            if (jProgressBar.getValue() <= 0) {
                str = "";
            } else if (str2 == null) {
                str = null;
            } else {
                double value = ((double) jProgressBar.getValue()) / 100.0d;
                long jA = e().a(TimeUnit.SECONDS);
                long j = jA / 60;
                long j2 = ((long) ((jA / value) + 0.5d)) - jA;
                long j3 = j2 / 60;
                str = String.format(str2, Long.valueOf(j), Long.valueOf(jA - (j * 60)), Long.valueOf(j3), Long.valueOf(j2 - (j3 * 60)));
            }
            jProgressBar.setString(str);
        }
    }

    private void a(boolean z) {
        ((javax.swing.Action) d()).setEnabled(!z);
    }

    private void b(Component component) {
        ResourceMap resourceMapH = e().h();
        if (resourceMapH != null) {
            resourceMapH.c(component);
        }
        ApplicationAction applicationActionB = b();
        if (applicationActionB != null) {
            ResourceMap resourceMapD = applicationActionB.d();
            String strB = applicationActionB.b();
            for (Component component2 : a(component)) {
                component2.setName(strB + "." + component2.getName());
            }
            resourceMapD.c(component);
        }
    }

    private void b(boolean z) {
        ((Component) d()).setEnabled(!z);
    }

    private void c(boolean z) {
        JDialog jDialog = this.f;
        if (!z) {
            if (jDialog == null) {
                g.warning(String.format("unexpected InputBlocker state [%s] %s", Boolean.valueOf(z), this));
                return;
            } else {
                jDialog.dispose();
                this.f = null;
                return;
            }
        }
        if (jDialog != null) {
            g.warning(String.format("unexpected InputBlocker state [%s] %s", Boolean.valueOf(z), this));
            this.f.dispose();
        }
        this.f = h();
        Timer timer = new Timer(g(), new ActionListener(this) { // from class: org.jdesktop.application.DefaultInputBlocker.5
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void d(boolean z) {
        RootPaneContainer rootPaneContainerA = SwingHelper.a((Component) d());
        if (rootPaneContainerA != null) {
            if (!z) {
                JMenuBar jMenuBar = rootPaneContainerA.getRootPane().getJMenuBar();
                if (jMenuBar != null) {
                    boolean zBooleanValue = ((Boolean) jMenuBar.getClientProperty(this)).booleanValue();
                    jMenuBar.putClientProperty(this, (Object) null);
                    jMenuBar.setEnabled(zBooleanValue);
                }
                Component component = (Component) rootPaneContainerA.getRootPane().getClientProperty(this);
                rootPaneContainerA.getRootPane().putClientProperty(this, (Object) null);
                if (!component.isVisible()) {
                    rootPaneContainerA.getGlassPane().setVisible(false);
                }
                rootPaneContainerA.setGlassPane(component);
                return;
            }
            JMenuBar jMenuBar2 = rootPaneContainerA.getRootPane().getJMenuBar();
            if (jMenuBar2 != null) {
                jMenuBar2.putClientProperty(this, Boolean.valueOf(jMenuBar2.isEnabled()));
                jMenuBar2.setEnabled(false);
            }
            BusyGlassPane busyGlassPane = new BusyGlassPane();
            busyGlassPane.setInputVerifier(new InputVerifier(this) { // from class: org.jdesktop.application.DefaultInputBlocker.4
            });
            rootPaneContainerA.getRootPane().putClientProperty(this, rootPaneContainerA.getGlassPane());
            rootPaneContainerA.setGlassPane(busyGlassPane);
            busyGlassPane.setVisible(true);
            busyGlassPane.revalidate();
        }
    }

    private int g() {
        Integer numH;
        ApplicationAction applicationActionB = b();
        if (applicationActionB != null) {
            numH = applicationActionB.d().h(applicationActionB.b() + ".BlockingDialogTimer.delay");
        } else {
            numH = null;
        }
        ResourceMap resourceMapH = e().h();
        if (numH == null && resourceMapH != null) {
            numH = resourceMapH.h("BlockingDialogTimer.delay");
        }
        if (numH == null) {
            return 0;
        }
        return numH.intValue();
    }

    private JDialog h() {
        JOptionPane jOptionPane = new JOptionPane();
        if (e().j()) {
            JButton jButton = new JButton();
            jButton.setName("BlockingDialog.cancelButton");
            jButton.addActionListener(new ActionListener(this) { // from class: org.jdesktop.application.DefaultInputBlocker.1
            });
            jOptionPane.setOptions(new Object[]{jButton});
        } else {
            jOptionPane.setOptions(new Object[0]);
        }
        jOptionPane.getInputMap(2).put(KeyStroke.getKeyStroke(27, 0), "onEscape");
        Component component = (Component) d();
        String strI = e().i();
        if (strI == null) {
            strI = "BlockingDialog";
        }
        JDialog jDialogCreateDialog = jOptionPane.createDialog(SwingHelper.a(component), strI);
        jDialogCreateDialog.setModal(true);
        jDialogCreateDialog.setName("BlockingDialog");
        jDialogCreateDialog.setDefaultCloseOperation(0);
        jDialogCreateDialog.addWindowListener(new WindowAdapter(this, jDialogCreateDialog) { // from class: org.jdesktop.application.DefaultInputBlocker.2
        });
        jOptionPane.setName("BlockingDialog.optionPane");
        b((Component) jDialogCreateDialog);
        a(jOptionPane);
        jDialogCreateDialog.pack();
        return jDialogCreateDialog;
    }

    @Override // org.jdesktop.application.Task.InputBlocker
    protected void a() {
        int i = AnonymousClass6.a[c().ordinal()];
        if (i == 1) {
            a(true);
            return;
        }
        if (i == 2) {
            b(true);
        } else if (i == 3 || i == 4) {
            d(true);
            c(true);
        }
    }

    @Override // org.jdesktop.application.Task.InputBlocker
    protected void f() {
        int i = AnonymousClass6.a[c().ordinal()];
        if (i == 1) {
            a(false);
            return;
        }
        if (i == 2) {
            b(false);
        } else if (i == 3 || i == 4) {
            d(false);
            c(false);
        }
    }
}
