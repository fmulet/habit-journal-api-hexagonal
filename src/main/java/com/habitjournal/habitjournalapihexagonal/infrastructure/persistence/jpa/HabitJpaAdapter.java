package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.entity.HabitEntity;
import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.repository.HabitJpaRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HabitJpaAdapter implements HabitRepositoryPort {
    private final HabitJpaRepository jpaRepository;
    private final HabitJpaMapper mapper;

    @Override
    public Habit save(Habit habit) {

        HabitEntity habitEntity = mapper.toEntity(habit);
        HabitEntity savedEntity = jpaRepository.save(habitEntity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Habit> findByName(String name) {
        return jpaRepository.findByName(name).map(mapper::toDomain);
    }

    @Override
    public List<Habit> findAll() {
        return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Habit> findById(String id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

}
