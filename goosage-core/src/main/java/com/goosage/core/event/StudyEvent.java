package com.goosage.core.event;

import java.time.LocalDateTime;

public class StudyEvent {

    private final long userId;
    private final StudyEventType type;
    private final LocalDateTime occurredAt;

    public StudyEvent(long userId, StudyEventType type, LocalDateTime occurredAt) {
        this.userId = userId;
        this.type = type;
        this.occurredAt = occurredAt;
    }

    public long getUserId() { return userId; }
    public StudyEventType getType() { return type; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
