package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z implements Runnable {
    private Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private File f1008a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Runnable f1009a;

    private z(Context context, File file) {
        this.a = context;
        this.f1008a = file;
    }

    /* synthetic */ z(Context context, File file, aa aaVar) {
        this(context, file);
    }

    public static void a(Context context, File file, Runnable runnable) {
        new aa(context, file, runnable).run();
    }

    protected abstract void a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        y yVarA = null;
        try {
            if (this.f1008a == null) {
                this.f1008a = new File(this.a.getFilesDir(), "default_locker");
            }
            yVarA = y.a(this.a, this.f1008a);
            Runnable runnable = this.f1009a;
            if (runnable != null) {
                runnable.run();
            }
            a(this.a);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (yVarA != null) {
                yVarA.a();
            }
        }
    }
}
