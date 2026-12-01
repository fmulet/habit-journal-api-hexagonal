package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.LogEntry;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.entity.HabitEntity;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.entity.LogEntryEntity;

@Component
public class HabitJpaMapper {
    public HabitEntity toEntity(Habit domain) {
        HabitEntity entity = new HabitEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        if (domain.getLogEntries() != null) {
            List<LogEntryEntity> logs = domain.getLogEntries().stream()
                    .map(log -> {
                        LogEntryEntity logEntry = new LogEntryEntity();
                        logEntry.setEntryDate(log.getEntryDate());
                        logEntry.setHabit(entity);
                        return logEntry;
                    })
                    .collect(Collectors.toList());
            entity.setLogEntries(logs);
        }
        return entity;
    }

    public Habit toDomain(HabitEntity entity) {
        Habit domain = new Habit();
        domain.setId(entity.getId());
        domain.setName(entity.getName());
        if (entity.getLogEntries() != null) {
            List<LogEntry> logs = entity.getLogEntries().stream()
                    .map(log -> {
                        LogEntry logEntry = new LogEntry();
                        logEntry.setEntryDate(log.getEntryDate());
                        return logEntry;
                    })
                    .collect(Collectors.toList());
            domain.setLogEntries(logs);
        }
        return domain;
    }
}
