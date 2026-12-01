package com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.habitjournal.habitjournalapihexagonal.infrastructure.persistence.jpa.entity.HabitEntity;

public interface HabitJpaRepository extends JpaRepository<HabitEntity, String> {
    Optional<HabitEntity> findByName(String name);
}
