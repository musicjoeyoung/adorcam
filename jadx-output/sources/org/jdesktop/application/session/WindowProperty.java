package org.jdesktop.application.session;

import java.awt.Component;
import java.awt.Frame;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Window;
import javax.swing.JFrame;
import org.jdesktop.application.utils.SwingHelper;

/* JADX INFO: loaded from: classes2.dex */
public class WindowProperty implements PropertySupport {
    private int a() {
        return GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices().length;
    }

    private void b(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("null component");
        }
        if (!(component instanceof Window)) {
            throw new IllegalArgumentException("invalid component");
        }
    }

    @Override // org.jdesktop.application.session.PropertySupport
    public Object a(Component component) {
        b(component);
        int extendedState = component instanceof Frame ? ((Frame) component).getExtendedState() : 0;
        GraphicsConfiguration graphicsConfiguration = component.getGraphicsConfiguration();
        Rectangle bounds = graphicsConfiguration == null ? null : graphicsConfiguration.getBounds();
        Rectangle bounds2 = component.getBounds();
        if ((component instanceof JFrame) && (extendedState & 6) != 0) {
            bounds2 = SwingHelper.b((JFrame) component);
        }
        if (bounds2.isEmpty()) {
            return null;
        }
        return new WindowState(bounds2, bounds, a(), extendedState);
    }

    @Override // org.jdesktop.application.session.PropertySupport
    public void a(Component component, Object obj) {
        b(component);
        if (obj != null && !(obj instanceof WindowState)) {
            throw new IllegalArgumentException("invalid state");
        }
        Frame frame = (Window) component;
        WindowState windowState = (WindowState) obj;
        SwingHelper.a(frame, windowState.a());
        if (frame.isLocationByPlatform() || obj == null) {
            return;
        }
        Rectangle rectangleC = windowState.c();
        if (rectangleC != null && SwingHelper.c(frame)) {
            if (SwingHelper.a().contains(rectangleC.getLocation())) {
                frame.setBounds(windowState.a());
            } else {
                frame.setSize(windowState.a().getSize());
            }
        }
        if (frame instanceof Frame) {
            frame.setExtendedState(windowState.b());
        }
    }
}
