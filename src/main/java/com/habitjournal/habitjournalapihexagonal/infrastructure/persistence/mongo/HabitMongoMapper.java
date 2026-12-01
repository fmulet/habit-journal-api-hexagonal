package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.LogEntry;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.document.HabitDocument;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.document.LogEntryDocument;

@Component
public class HabitMongoMapper {
    public HabitDocument toDocument(Habit domain) {
        HabitDocument doc = new HabitDocument();
        doc.setId(domain.getId());
        doc.setName(domain.getName());
        if (domain.getLogEntries() != null) {
            List<LogEntryDocument> logs = domain.getLogEntries().stream()
                    .map(log -> {
                        LogEntryDocument logDoc = new LogEntryDocument();
                        logDoc.setEntryDate(log.getEntryDate());
                        return logDoc;
                    })
                    .collect(Collectors.toList());
            doc.setLogEntries(logs);
        }
        return doc;
    }

    public Habit toDomain(HabitDocument doc) {
        Habit domain = new Habit();
        domain.setId(doc.getId());
        domain.setName(doc.getName());
        if (doc.getLogEntries() != null) {
            domain.setLogEntries(doc.getLogEntries().stream()
                    .map(log -> {
                        LogEntry logEntry = new LogEntry();
                        logEntry.setEntryDate(log.getEntryDate());
                        return logEntry;
                    })
                    .collect(Collectors.toList()));
        } else {
            domain.setLogEntries(new ArrayList<>());
        }
        return domain;
    }
}
