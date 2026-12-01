package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.habitjournal.habitjournalapihexagonal.common.IdGenerator;
import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.document.HabitDocument;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.mongo.repository.HabitRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HabitMongoAdapter implements HabitRepositoryPort {
    private final HabitRepository documentRepository;
    private final HabitMongoMapper mapper;

    @Override
    public Habit save(Habit habit) {

        HabitDocument habitDocument = mapper.toDocument(habit);
        if (habitDocument.getId() == null) {
            habitDocument.setId(IdGenerator.nextId());
        }
        HabitDocument savedDocument = documentRepository.save(habitDocument);
        return mapper.toDomain(savedDocument);
    }

    @Override
    public Optional<Habit> findByName(String name) {
        return documentRepository.findByName(name).map(mapper::toDomain);
    }

    @Override
    public List<Habit> findAll() {
        return documentRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Habit> findById(String id) {
        return documentRepository.findById(id).map(mapper::toDomain);
    }

}
