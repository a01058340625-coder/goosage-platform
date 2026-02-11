package com.goosage.core.state;

public class StudyState {
    private final long userId;
    private final int eventsCount;

    public StudyState(long userId, int eventsCount) {
        this.userId = userId;
        this.eventsCount = eventsCount;
    }

    public long getUserId() { return userId; }
    public int getEventsCount() { return eventsCount; }
}
