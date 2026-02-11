package com.goosage.core.event;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class InMemoryStudyEventStore implements StudyEventStore {

    private final List<StudyEvent> events = new CopyOnWriteArrayList<>();

    @Override
    public void append(StudyEvent event) {
        events.add(event);
    }

    @Override
    public List<StudyEvent> findByUserId(long userId) {
        List<StudyEvent> result = new ArrayList<>();
        for (StudyEvent e : events) {
            if (e.getUserId() == userId) result.add(e);
        }
        return result;
    }
}
