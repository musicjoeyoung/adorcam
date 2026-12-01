package org.jdesktop.application.session;

/* JADX INFO: loaded from: classes2.dex */
public class SplitPaneState {
    private int a;
    private int b;

    public SplitPaneState() {
        this.a = -1;
        this.b = 1;
    }

    public SplitPaneState(int i, int i2) {
        this.a = -1;
        this.b = 1;
        a(i2);
        if (i < -1) {
            throw new IllegalArgumentException("invalid dividerLocation");
        }
        this.a = i;
        this.b = i2;
    }

    private void a(int i) {
        if (i != 1 && i != 0) {
            throw new IllegalArgumentException("invalid orientation");
        }
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}
