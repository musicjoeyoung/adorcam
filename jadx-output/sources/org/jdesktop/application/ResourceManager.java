package org.jdesktop.application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceManager extends AbstractBean {
    private static final Logger g = Logger.getLogger(ResourceManager.class.getName());
    private final Map<String, ResourceMap> b;
    private final ApplicationContext c;
    private List<String> d = null;
    private ResourceMap e = null;
    private String f = "resources";

    protected ResourceManager(ApplicationContext applicationContext) {
        if (applicationContext == null) {
            throw new IllegalArgumentException("null context");
        }
        this.c = applicationContext;
        this.b = new ConcurrentHashMap();
    }

    private String a(Class cls) {
        String name = cls.getName();
        boolean zStartsWith = name.startsWith("org.jdesktop.application");
        if (!zStartsWith && (d() == null || d().isEmpty())) {
            return name;
        }
        StringBuilder sb = new StringBuilder();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            sb.append(name.substring(0, iLastIndexOf));
            sb.append(".");
        }
        sb.append(zStartsWith ? "resources" : d());
        sb.append(".");
        sb.append(cls.getSimpleName());
        return sb.toString();
    }

    private String a(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf == -1 ? "" : str.substring(0, iLastIndexOf);
    }

    private List<String> a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        Class superclass = cls2.getSuperclass();
        while (cls != superclass) {
            arrayList.addAll(b(cls));
            cls = cls.getSuperclass();
        }
        return Collections.unmodifiableList(arrayList);
    }

    private ResourceMap a(ClassLoader classLoader, ResourceMap resourceMap, ListIterator<String> listIterator) {
        if (!listIterator.hasNext()) {
            return resourceMap;
        }
        String next = listIterator.next();
        String strA = a(next);
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(next);
            if (listIterator.hasNext()) {
                next = listIterator.next();
            }
            return a(classLoader, a(classLoader, resourceMap, listIterator), arrayList);
        } while (strA.equals(a(next)));
        listIterator.previous();
        return a(classLoader, a(classLoader, resourceMap, listIterator), arrayList);
    }

    private ResourceMap b() {
        if (this.e == null) {
            List<String> listA = a();
            Class<Application> clsC = c().c();
            if (clsC == null) {
                g.warning("getApplicationResourceMap(): no Application class");
                clsC = Application.class;
            }
            this.e = a(clsC.getClassLoader(), (ResourceMap) null, listA.listIterator());
        }
        return this.e;
    }

    private ResourceMap b(Class cls, Class cls2) {
        String str = cls.getName() + cls2.getName();
        ResourceMap resourceMap = this.b.get(str);
        if (resourceMap != null) {
            return resourceMap;
        }
        ResourceMap resourceMapA = a(cls.getClassLoader(), e(), a(cls, cls2).listIterator());
        this.b.put(str, resourceMapA);
        return resourceMapA;
    }

    public List<String> a() {
        if (this.d == null) {
            Class clsC = c().c();
            if (clsC == null) {
                return a(Application.class, Application.class);
            }
            this.d = a(clsC, Application.class);
        }
        return this.d;
    }

    protected ResourceMap a(ClassLoader classLoader, ResourceMap resourceMap, List<String> list) {
        return new ResourceMap(resourceMap, classLoader, list);
    }

    protected List<String> b(Class cls) {
        return Collections.singletonList(a(cls));
    }

    protected final ApplicationContext c() {
        return this.c;
    }

    public ResourceMap c(Class cls, Class cls2) {
        if (cls == null) {
            throw new IllegalArgumentException("null startClass");
        }
        if (cls2 == null) {
            throw new IllegalArgumentException("null stopClass");
        }
        if (cls2.isAssignableFrom(cls)) {
            return b(cls, cls2);
        }
        throw new IllegalArgumentException("startClass is not a subclass, or the same as, stopClass");
    }

    public String d() {
        return this.f;
    }

    public ResourceMap e() {
        return b();
    }
}
