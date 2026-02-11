package com.goosage.lms.controller;

import java.util.Map;

import com.goosage.core.event.StudyEventType;

public class LmsEventRequest {
    private long userId;
    private StudyEventType type;
    private Map<String, Object> meta;

    public LmsEventRequest() {}

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public StudyEventType getType() { return type; }
    public void setType(StudyEventType type) { this.type = type; }

    public Map<String, Object> getMeta() { return meta; }
    public void setMeta(Map<String, Object> meta) { this.meta = meta; }
}

