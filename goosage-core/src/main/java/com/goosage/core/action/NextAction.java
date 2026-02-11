package com.goosage.core.action;

public class NextAction {
    private final NextActionType type;
    private final String message;

    public NextAction(NextActionType type, String message) {
        this.type = type;
        this.message = message;
    }

    public NextActionType getType() { return type; }
    public String getMessage() { return message; }
}
