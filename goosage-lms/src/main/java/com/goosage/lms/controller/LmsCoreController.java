package com.goosage.lms.controller;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.goosage.core.action.NextAction;
import com.goosage.core.action.NextActionService;
import com.goosage.core.event.StudyEvent;
import com.goosage.core.event.StudyEventStore;
import com.goosage.core.state.StudyState;
import com.goosage.core.state.StudyStateService;

@RestController
@RequestMapping("/lms")
public class LmsCoreController {

    private final StudyEventStore eventStore;
    private final StudyStateService stateService;
    private final NextActionService nextActionService;

    public LmsCoreController(
            StudyEventStore eventStore,
            StudyStateService stateService,
            NextActionService nextActionService
    ) {
        this.eventStore = eventStore;
        this.stateService = stateService;
        this.nextActionService = nextActionService;
    }

    @PostMapping("/events")
    public Map<String, Object> postEvent(@RequestBody LmsEventRequest req) {
        StudyEvent e = new StudyEvent(req.getUserId(), req.getType(), LocalDateTime.now());
        eventStore.append(e);

        return Map.of(
                "success", true,
                "message", "event saved",
                "data", Map.of(
                        "userId", req.getUserId(),
                        "type", String.valueOf(req.getType())
                )
        );
    }

    @GetMapping("/next-action")
    public Map<String, Object> nextAction(@RequestParam("userId") long userId) {
        StudyState state = stateService.getState(userId);
        NextAction na = nextActionService.decide(state);

        return Map.of(
                "success", true,
                "message", "OK",
                "data", na
        );
    }
}
