package org.jdesktop.application.utils;

import java.awt.Component;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Window;
import javax.swing.JFrame;
import javax.swing.JPopupMenu;
import javax.swing.RootPaneContainer;

/* JADX INFO: loaded from: classes2.dex */
public final class SwingHelper {
    private SwingHelper() {
    }

    public static Point a(Window window) {
        GraphicsConfiguration graphicsConfiguration = window.getGraphicsConfiguration();
        Rectangle bounds = graphicsConfiguration.getBounds();
        Insets screenInsets = window.getToolkit().getScreenInsets(graphicsConfiguration);
        return new Point(bounds.x + screenInsets.left, bounds.y + screenInsets.top);
    }

    public static Rectangle a() {
        Rectangle rectangle = new Rectangle();
        for (GraphicsDevice graphicsDevice : GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices()) {
            rectangle = rectangle.union(graphicsDevice.getDefaultConfiguration().getBounds());
        }
        return rectangle;
    }

    public static RootPaneContainer a(Component component) {
        while (component != null) {
            if (component instanceof RootPaneContainer) {
                return (RootPaneContainer) component;
            }
            component = ((component instanceof JPopupMenu) && component.getParent() == null) ? ((JPopupMenu) component).getInvoker() : component.getParent();
        }
        return null;
    }

    public static void a(Window window, Rectangle rectangle) {
        if (window instanceof JFrame) {
            ((JFrame) window).getRootPane().putClientProperty("WindowState.normalBounds", rectangle);
        }
    }

    public static Rectangle b(Window window) {
        if (!(window instanceof JFrame)) {
            return null;
        }
        Object clientProperty = ((JFrame) window).getRootPane().getClientProperty("WindowState.normalBounds");
        if (clientProperty instanceof Rectangle) {
            return (Rectangle) clientProperty;
        }
        return null;
    }

    public static boolean c(Window window) {
        if (window instanceof Frame) {
            return ((Frame) window).isResizable();
        }
        if (window instanceof Dialog) {
            return ((Dialog) window).isResizable();
        }
        return true;
    }
}
