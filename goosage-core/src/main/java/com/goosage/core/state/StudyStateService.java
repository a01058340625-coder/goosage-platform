package com.goosage.core.state;

import com.goosage.core.event.StudyEventStore;

public class StudyStateService {

    private final StudyEventStore store;

    public StudyStateService(StudyEventStore store) {
        this.store = store;
    }

    public StudyState getState(long userId) {
        int count = store.findByUserId(userId).size();
        return new StudyState(userId, count);
    }
}
