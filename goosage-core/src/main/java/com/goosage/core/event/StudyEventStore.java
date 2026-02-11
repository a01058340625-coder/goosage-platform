package com.goosage.core.event;

import java.util.List;

public interface StudyEventStore {
    void append(StudyEvent event);
    List<StudyEvent> findByUserId(long userId);
}
