package org.jdesktop.application;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface Action {

    @Target({ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Parameter {
    }

    Task.BlockingScope block() default Task.BlockingScope.NONE;

    String disabledProperty() default "";

    String enabledProperty() default "";

    String name() default "";

    String selectedProperty() default "";

    String taskService() default "default";
}
