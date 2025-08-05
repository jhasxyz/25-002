package app.orbit.core.global.event;

import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class Event {
    private final LocalDateTime createDateTime;

    public Event() {
        this.createDateTime = LocalDateTime.now();
    }
}