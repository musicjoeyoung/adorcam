package org.jdesktop.application.session;

import java.awt.Component;
import javax.swing.JTabbedPane;

/* JADX INFO: loaded from: classes2.dex */
public class TabbedPaneProperty implements PropertySupport {
    private void b(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("null component");
        }
        if (!(component instanceof JTabbedPane)) {
            throw new IllegalArgumentException("invalid component");
        }
    }

    @Override // org.jdesktop.application.session.PropertySupport
    public Object a(Component component) {
        b(component);
        JTabbedPane jTabbedPane = (JTabbedPane) component;
        return new TabbedPaneState(jTabbedPane.getSelectedIndex(), jTabbedPane.getTabCount());
    }

    @Override // org.jdesktop.application.session.PropertySupport
    public void a(Component component, Object obj) {
        b(component);
        if (obj == null) {
            return;
        }
        if (!(obj instanceof TabbedPaneState)) {
            throw new IllegalArgumentException("invalid state");
        }
        JTabbedPane jTabbedPane = (JTabbedPane) component;
        TabbedPaneState tabbedPaneState = (TabbedPaneState) obj;
        if (jTabbedPane.getTabCount() == tabbedPaneState.b()) {
            jTabbedPane.setSelectedIndex(tabbedPaneState.a());
        }
    }
}
