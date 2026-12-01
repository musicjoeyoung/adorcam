package org.jdesktop.application.session;

import java.awt.Rectangle;

/* JADX INFO: loaded from: classes2.dex */
public class WindowState {
    private final Rectangle a;
    private Rectangle b;
    private int c;

    public WindowState() {
        this.b = null;
        this.c = 0;
        this.a = new Rectangle();
    }

    public WindowState(Rectangle rectangle, Rectangle rectangle2, int i, int i2) {
        this.b = null;
        this.c = 0;
        if (rectangle == null) {
            throw new IllegalArgumentException("null bounds");
        }
        if (i < 1) {
            throw new IllegalArgumentException("invalid screenCount");
        }
        this.a = rectangle;
        this.b = rectangle2;
        this.c = i2;
    }

    public Rectangle a() {
        return new Rectangle(this.a);
    }

    public int b() {
        return this.c;
    }

    public Rectangle c() {
        if (this.b == null) {
            return null;
        }
        return new Rectangle(this.b);
    }
}
