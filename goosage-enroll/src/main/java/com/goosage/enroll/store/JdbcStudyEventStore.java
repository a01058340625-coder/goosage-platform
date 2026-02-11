package com.goosage.enroll.store;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.goosage.core.event.StudyEvent;
import com.goosage.core.event.StudyEventStore;
import com.goosage.core.event.StudyEventType;

public class JdbcStudyEventStore implements StudyEventStore {

    private final JdbcTemplate jdbcTemplate;

    public JdbcStudyEventStore(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void append(StudyEvent event) {
        String sql = "INSERT INTO study_events (user_id, type, occurred_at) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                event.getUserId(),
                event.getType().name(),
                event.getOccurredAt()
        );
    }

    @Override
    public List<StudyEvent> findByUserId(long userId) {
        String sql = "SELECT user_id, type, occurred_at FROM study_events WHERE user_id = ?";
        return jdbcTemplate.query(sql, new StudyEventRowMapper(), userId);
    }

    private static class StudyEventRowMapper implements RowMapper<StudyEvent> {
        @Override
        public StudyEvent mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new StudyEvent(
                    rs.getLong("user_id"),
                    StudyEventType.valueOf(rs.getString("type")),
                    rs.getTimestamp("occurred_at").toLocalDateTime()
            );
        }
    }
}

