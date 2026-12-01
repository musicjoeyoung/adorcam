package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public class gh extends Exception {
    private gq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gr f411a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Throwable f412a;

    public gh() {
        this.a = null;
        this.f411a = null;
        this.f412a = null;
    }

    public gh(gq gqVar) {
        this.f411a = null;
        this.f412a = null;
        this.a = gqVar;
    }

    public gh(String str) {
        super(str);
        this.a = null;
        this.f411a = null;
        this.f412a = null;
    }

    public gh(String str, Throwable th) {
        super(str);
        this.a = null;
        this.f411a = null;
        this.f412a = th;
    }

    public gh(Throwable th) {
        this.a = null;
        this.f411a = null;
        this.f412a = th;
    }

    public Throwable a() {
        return this.f412a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        gq gqVar;
        gr grVar;
        String message = super.getMessage();
        if (message != null || (grVar = this.f411a) == null) {
            return (message != null || (gqVar = this.a) == null) ? message : gqVar.toString();
        }
        return grVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f412a != null) {
            printStream.println("Nested Exception: ");
            this.f412a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f412a != null) {
            printWriter.println("Nested Exception: ");
            this.f412a.printStackTrace(printWriter);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        gr grVar = this.f411a;
        if (grVar != null) {
            sb.append(grVar);
        }
        gq gqVar = this.a;
        if (gqVar != null) {
            sb.append(gqVar);
        }
        if (this.f412a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f412a);
        }
        return sb.toString();
    }
}
