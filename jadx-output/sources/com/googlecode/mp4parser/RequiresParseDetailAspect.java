package com.googlecode.mp4parser;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.NoAspectBoundException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

/* JADX INFO: loaded from: classes3.dex */
@Aspect
public class RequiresParseDetailAspect {
    private static /* synthetic */ Throwable a;
    public static final /* synthetic */ RequiresParseDetailAspect b = null;

    static {
        try {
            a();
        } catch (Throwable th) {
            a = th;
        }
    }

    private static /* synthetic */ void a() {
        b = new RequiresParseDetailAspect();
    }

    public static RequiresParseDetailAspect b() {
        RequiresParseDetailAspect requiresParseDetailAspect = b;
        if (requiresParseDetailAspect != null) {
            return requiresParseDetailAspect;
        }
        throw new NoAspectBoundException("com.googlecode.mp4parser.RequiresParseDetailAspect", a);
    }

    @Before
    public void a(JoinPoint joinPoint) {
        if (joinPoint.a() instanceof AbstractBox) {
            if (((AbstractBox) joinPoint.a()).h()) {
                return;
            }
            ((AbstractBox) joinPoint.a()).j();
        } else {
            throw new RuntimeException("Only methods in subclasses of " + AbstractBox.class.getName() + " can  be annotated with ParseDetail");
        }
    }
}
