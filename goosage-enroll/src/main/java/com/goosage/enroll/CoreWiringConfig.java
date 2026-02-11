package com.goosage.enroll;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import com.goosage.core.action.NextActionService;
import com.goosage.core.event.StudyEventStore;
import com.goosage.core.state.StudyStateService;
import com.goosage.enroll.store.JdbcStudyEventStore;

@Configuration
public class CoreWiringConfig {

	@Bean
	public StudyEventStore studyEventStore(JdbcTemplate jdbcTemplate) {
	    return new JdbcStudyEventStore(jdbcTemplate);
	}
	
    @Bean
    public StudyStateService studyStateService(StudyEventStore store) {
        return new StudyStateService(store);
    }

    @Bean
    public NextActionService nextActionService() {
        return new NextActionService();
    }
}
