package app.orbit.core.global.event;

import org.springframework.context.ApplicationEventPublisher;

public class EventPublisher {
    private static final ThreadLocal<ApplicationEventPublisher> threadLocal = new ThreadLocal<>();

    public static void set(Event event) {
        if (event == null) return;

        if (threadLocal.get() != null) {
            threadLocal.get().publishEvent(event);
        }
    }

    public static void setPublisher(ApplicationEventPublisher publisher) {
        threadLocal.set(publisher);
    }

    public static void reset() {
        threadLocal.remove();
    }
}