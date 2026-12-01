package org.jdesktop.application;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
import javax.swing.JComponent;

/* JADX INFO: loaded from: classes2.dex */
public class ApplicationContext extends AbstractBean {
    private final List<TaskService> b;
    private Application g = null;
    private Class h = null;
    private JComponent i = null;
    private Clipboard j = null;
    private ResourceManager c = new ResourceManager(this);
    private ActionManager d = new ActionManager(this);
    private LocalStorage e = new LocalStorage(this);
    private SessionStorage f = new SessionStorage(this);

    static {
        Logger.getLogger(ApplicationContext.class.getName());
    }

    protected ApplicationContext() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.b = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new TaskService("default"));
        Collections.unmodifiableList(copyOnWriteArrayList);
    }

    public final ActionManager a() {
        return this.d;
    }

    public final ApplicationActionMap a(Class cls, Object obj) {
        return a().a(cls, obj);
    }

    public final ApplicationActionMap a(Object obj) {
        if (obj != null) {
            return a().a(obj.getClass(), obj);
        }
        throw new IllegalArgumentException("null actionsObject");
    }

    public final ResourceMap a(Class cls, Class cls2) {
        return g().c(cls, cls2);
    }

    public final synchronized void a(Class cls) {
        if (this.g != null) {
            throw new IllegalStateException("application has been launched");
        }
        this.h = cls;
    }

    void a(JComponent jComponent) {
        JComponent jComponent2 = this.i;
        this.i = jComponent;
        a("focusOwner", jComponent2, jComponent);
    }

    synchronized void a(Application application) {
        if (this.g != null) {
            throw new IllegalStateException("application has already been launched");
        }
        this.g = application;
    }

    public final synchronized Application b() {
        return this.g;
    }

    public final synchronized Class c() {
        return this.h;
    }

    public Clipboard d() {
        if (this.j == null) {
            try {
                this.j = Toolkit.getDefaultToolkit().getSystemClipboard();
            } catch (SecurityException unused) {
                this.j = new Clipboard("sandbox");
            }
        }
        return this.j;
    }

    public JComponent e() {
        return this.i;
    }

    public final LocalStorage f() {
        return this.e;
    }

    public final ResourceManager g() {
        return this.c;
    }

    public final ResourceMap h() {
        return g().e();
    }

    public final SessionStorage i() {
        return this.f;
    }
}
