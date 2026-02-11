package com.goosage.core.action;

import com.goosage.core.state.StudyState;

public class NextActionService {

    public NextAction decide(StudyState state) {
        if (state.getEventsCount() == 0) {
            return new NextAction(NextActionType.DO_ENROLL_APPLY, "수강 신청부터 시작하세요.");
        }
        return new NextAction(NextActionType.KEEP_GOING, "좋아요. 다음 학습으로 진행하세요.");
    }
}
