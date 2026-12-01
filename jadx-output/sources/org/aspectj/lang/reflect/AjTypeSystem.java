package org.aspectj.lang.reflect;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.aspectj.internal.lang.reflect.AjTypeImpl;

/* JADX INFO: loaded from: classes2.dex */
public class AjTypeSystem {
    private static Map<Class, WeakReference<AjType>> a = Collections.synchronizedMap(new WeakHashMap());

    public static <T> AjType<T> a(Class<T> cls) {
        AjTypeImpl ajTypeImpl;
        Map<Class, WeakReference<AjType>> map;
        WeakReference<AjType> weakReference;
        WeakReference<AjType> weakReference2 = a.get(cls);
        if (weakReference2 != null) {
            AjType<T> ajType = weakReference2.get();
            if (ajType != null) {
                return ajType;
            }
            ajTypeImpl = new AjTypeImpl(cls);
            map = a;
            weakReference = new WeakReference<>(ajTypeImpl);
        } else {
            ajTypeImpl = new AjTypeImpl(cls);
            map = a;
            weakReference = new WeakReference<>(ajTypeImpl);
        }
        map.put(cls, weakReference);
        return ajTypeImpl;
    }
}
