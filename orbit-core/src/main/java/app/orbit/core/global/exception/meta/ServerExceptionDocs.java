package app.orbit.core.global.exception.meta;

import java.lang.annotation.*;

@Documented
@Target(value = {ElementType.TYPE})
@Retention(value = RetentionPolicy.RUNTIME)
public @interface ServerExceptionDocs {

    String value() default "";
}