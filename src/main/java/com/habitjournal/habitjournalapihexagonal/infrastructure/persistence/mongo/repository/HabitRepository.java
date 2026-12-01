package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.document.HabitDocument;

/** HabitRepository */
@Repository
public interface HabitRepository extends MongoRepository<HabitDocument, String> {

    Optional<HabitDocument> findByName(String name);

}
