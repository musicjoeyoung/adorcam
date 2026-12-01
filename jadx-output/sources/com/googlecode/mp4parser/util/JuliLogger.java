package com.googlecode.mp4parser.util;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public class JuliLogger extends Logger {
    java.util.logging.Logger a;

    public JuliLogger(String str) {
        this.a = java.util.logging.Logger.getLogger(str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void a(String str) {
        this.a.log(Level.FINE, str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void b(String str) {
        this.a.log(Level.SEVERE, str);
    }
}
