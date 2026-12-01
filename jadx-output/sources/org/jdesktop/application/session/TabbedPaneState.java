package org.jdesktop.application.session;

/* JADX INFO: loaded from: classes2.dex */
public class TabbedPaneState {
    private int a;
    private int b;

    public TabbedPaneState() {
        this.a = -1;
        this.b = 0;
    }

    public TabbedPaneState(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("invalid tabCount");
        }
        if (i < -1 || i > i2) {
            throw new IllegalArgumentException("invalid selectedIndex");
        }
        this.a = i;
        this.b = i2;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}
