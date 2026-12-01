package com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller.dto;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.LogEntry;

@Component
public class HabitDtoMapper {
    public Habit toDomain(HabitRequestDTO dto) {

        Habit habit = new Habit();

        habit.setName(dto.getName());
        if (dto.getLogs() != null) {
            List<LogEntry> logEntries = dto.getLogs().stream()
                    .map(date -> {
                        LogEntry log = new LogEntry();
                        log.setEntryDate(date);
                        return log;
                    })
                    .toList();
            habit.setLogEntries(logEntries);
        }
        return habit;
    }

    public HabitResponseDTO toResponse(Habit habit) {
        List<LocalDateTime> logDates = habit.getLogEntries() == null
                ? List.of()
                : habit.getLogEntries().stream()
                        .map(LogEntry::getEntryDate)
                        .toList();
        return new HabitResponseDTO(habit.getId(), habit.getName(), logDates);
    }

}
