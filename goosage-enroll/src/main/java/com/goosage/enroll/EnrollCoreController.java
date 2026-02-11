package com.goosage.enroll;

import com.goosage.core.action.NextAction;
import com.goosage.core.action.NextActionService;
import com.goosage.core.event.StudyEvent;
import com.goosage.core.event.StudyEventStore;
import com.goosage.core.event.StudyEventType;
import com.goosage.core.state.StudyState;
import com.goosage.core.state.StudyStateService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class EnrollCoreController {

    private final StudyEventStore store;
    private final StudyStateService stateService;
    private final NextActionService nextActionService;

    public EnrollCoreController(StudyEventStore store,
                                StudyStateService stateService,
                                NextActionService nextActionService) {
        this.store = store;
        this.stateService = stateService;
        this.nextActionService = nextActionService;
    }

    // 이벤트 발행 (시연용)
    @PostMapping("/enroll/events/apply")
    public Map<String, Object> apply(@RequestParam("userId") long userId) {
        store.append(new StudyEvent(userId, StudyEventType.ENROLL_APPLY, LocalDateTime.now()));
        StudyState state = stateService.getState(userId);
        NextAction next = nextActionService.decide(state);
        return Map.of(
                "userId", userId,
                "eventsCount", state.getEventsCount(),
                "nextAction", next.getType().name(),
                "message", next.getMessage()
        );
    }

    // 상태 조회
    @GetMapping("/enroll/state")
    public Map<String, Object> state(@RequestParam("userId") long userId) {
        StudyState state = stateService.getState(userId);
        NextAction next = nextActionService.decide(state);
        return Map.of(
                "userId", userId,
                "eventsCount", state.getEventsCount(),
                "nextAction", next.getType().name(),
                "message", next.getMessage()
        );
    }
}
