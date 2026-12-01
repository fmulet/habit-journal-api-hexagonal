package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.document;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

/** HabitDocument */
@Data
@Document(collection = "habits")
public class HabitDocument {

    @Id
    private String id;

    private String name;

    List<LogEntryDocument> logEntries = new ArrayList<>();
}
