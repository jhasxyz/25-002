package app.orbit.core.global.db.redisson.meta;

public @interface RedissonLock {
    String name();

    String identifier();

    Class<?> parameterType() default Object.class;

    boolean needSameTransaction() default false;
}