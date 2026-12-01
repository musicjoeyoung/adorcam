package org.jdesktop.application;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Window;
import java.awt.event.ComponentListener;
import java.awt.event.HierarchyListener;
import java.awt.event.WindowAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JRootPane;
import javax.swing.JWindow;
import javax.swing.RootPaneContainer;
import org.jdesktop.application.utils.SwingHelper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SingleFrameApplication extends Application {
    private static final Logger h = Logger.getLogger(SingleFrameApplication.class.getName());
    private FrameView g = null;

    private static class FrameBoundsListener implements ComponentListener {
        private FrameBoundsListener() {
        }
    }

    private class MainFrameListener extends WindowAdapter {
        private MainFrameListener(SingleFrameApplication singleFrameApplication) {
        }
    }

    private class SecondaryWindowListener implements HierarchyListener {
        private SecondaryWindowListener(SingleFrameApplication singleFrameApplication) {
        }
    }

    private void a(RootPaneContainer rootPaneContainer) {
        JRootPane rootPane = rootPaneContainer.getRootPane();
        if (rootPane.getClientProperty("SingleFrameApplication.initRootPaneContainer") != null) {
            return;
        }
        rootPane.putClientProperty("SingleFrameApplication.initRootPaneContainer", Boolean.TRUE);
        Component parent = rootPane.getParent();
        boolean z = parent instanceof Window;
        if (z) {
            a((Window) parent);
        }
        Component componentL = l();
        if (rootPaneContainer == componentL) {
            componentL.addWindowListener(new MainFrameListener());
            componentL.setDefaultCloseOperation(0);
        } else if (z) {
            ((Window) parent).addHierarchyListener(new SecondaryWindowListener());
        }
        if (parent instanceof JFrame) {
            parent.addComponentListener(new FrameBoundsListener());
        }
        if (z) {
            Component component = (Window) parent;
            if (!parent.isValid() || parent.getWidth() == 0 || parent.getHeight() == 0) {
                component.pack();
            }
            String strD = d(component);
            if (strD != null) {
                try {
                    e().i().b(parent, strD);
                } catch (Exception e) {
                    h.log(Level.WARNING, String.format("couldn't restore session [%s]", strD), (Throwable) e);
                }
            }
            Point pointA = SwingHelper.a((Window) component);
            if (!component.isLocationByPlatform() && parent.getX() == pointA.getX() && parent.getY() == pointA.getY()) {
                Dimension screenSize = component.getToolkit().getScreenSize();
                Dimension size = component.getSize();
                if (screenSize.getWidth() / size.getWidth() <= 1.25d || screenSize.getHeight() / size.getHeight() <= 1.25d) {
                    return;
                }
                Component owner = component.getOwner();
                if (owner != null) {
                    componentL = owner;
                } else if (component == componentL) {
                    componentL = null;
                }
                component.setLocationRelativeTo(componentL);
            }
        }
    }

    private boolean b(Window window) {
        return window.isVisible() && ((window instanceof JFrame) || (window instanceof JDialog) || (window instanceof JWindow));
    }

    private void c(Window window) throws Throwable {
        String strD = d(window);
        if (strD != null) {
            try {
                e().i().c(window, strD);
            } catch (IOException e) {
                h.log(Level.WARNING, "couldn't save session", (Throwable) e);
            }
        }
    }

    private String d(Window window) {
        String name;
        if (window == null || (name = window.getName()) == null) {
            return null;
        }
        return name + ".session.xml";
    }

    private List<Window> n() {
        ArrayList arrayList = new ArrayList();
        for (Window window : Window.getWindows()) {
            if (b(window)) {
                arrayList.add(window);
            }
        }
        return arrayList;
    }

    protected void a(Window window) {
        e().h().c((Component) window);
    }

    protected void a(JComponent jComponent) {
        if (jComponent == null) {
            throw new IllegalArgumentException("null JComponent");
        }
        JFrame jFrameL = l();
        jFrameL.getContentPane().add(jComponent, "Center");
        a((RootPaneContainer) jFrameL);
        jFrameL.setVisible(true);
    }

    @Override // org.jdesktop.application.Application
    protected void c() {
        JFrame jFrameL = l();
        if (jFrameL != null || jFrameL.isDisplayable()) {
            jFrameL.setVisible(false);
            jFrameL.dispose();
        }
        super.c();
    }

    @Override // org.jdesktop.application.Application
    protected void i() throws Throwable {
        if (g()) {
            Iterator<Window> it = n().iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }
    }

    public final JFrame l() {
        return m().c();
    }

    public FrameView m() {
        if (this.g == null) {
            this.g = new FrameView(this);
        }
        return this.g;
    }
}
