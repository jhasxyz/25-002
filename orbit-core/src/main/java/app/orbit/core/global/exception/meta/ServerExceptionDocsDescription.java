package app.orbit.core.global.exception.meta;

import java.lang.annotation.*;

@Documented
@Target(value = {ElementType.FIELD})
@Retention(value = RetentionPolicy.RUNTIME)
public @interface ServerExceptionDocsDescription {

    String value() default "";
}