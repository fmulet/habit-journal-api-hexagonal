package com.habitjournal.habitjournalapihexagonal.domain;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * LogEntryDocument
 */
@Data
public class LogEntry {
    private LocalDateTime entryDate;

}
