package org.aspectj.internal.lang.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class StringToType {

    /* JADX INFO: renamed from: org.aspectj.internal.lang.reflect.StringToType$1, reason: invalid class name */
    final class AnonymousClass1 implements ParameterizedType {
        final /* synthetic */ Type[] a;
        final /* synthetic */ Class b;

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.b.getEnclosingClass();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.b;
        }
    }
}
