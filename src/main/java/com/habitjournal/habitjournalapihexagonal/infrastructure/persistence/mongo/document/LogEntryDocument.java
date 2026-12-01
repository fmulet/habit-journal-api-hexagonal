package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.document;

import java.time.LocalDateTime;

import lombok.Data;

/** LogEntryDocument */
@Data
public class LogEntryDocument {

    private LocalDateTime entryDate;

}
