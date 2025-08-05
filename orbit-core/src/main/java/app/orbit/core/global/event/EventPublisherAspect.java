package app.orbit.core.global.event;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnExpression(value = "${enableAsyncEvent:true}")
public class EventPublisherAspect implements ApplicationEventPublisherAware {
    private ApplicationEventPublisher eventPublisher;
    private final ThreadLocal<Boolean> eventThreads = new ThreadLocal<>();

    @Around(value = "@annotation(org.springframework.transaction.annotation.Transactional)")
    public Object handle(final ProceedingJoinPoint joinPoint) throws Throwable {
        Boolean appliedValue = eventThreads.get();
        boolean nested;

        if (appliedValue != null && appliedValue) {
            nested = true;
        } else {
            nested = false;
            eventThreads.set(Boolean.TRUE);
        }

        if (!nested) {
            EventPublisher.setPublisher(eventPublisher);
        }

        try {
            return joinPoint.proceed();
        } finally {
            if (!nested) {
                EventPublisher.reset();
                eventThreads.remove();
            }
        }
    }

    @Override
    public void setApplicationEventPublisher(@NonNull ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }
}