package com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.habitjournal.habitjournalapihexagonal.domain.Habit;
import com.habitjournal.habitjournalapihexagonal.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habitjournalapihexagonal.domain.ports.in.RetrieveHabitsUseCase;
import com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller.dto.HabitDtoMapper;
import com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller.dto.HabitRequestDTO;
import com.habitjournal.habitjournalapihexagonal.infrastructure.web.controller.dto.HabitResponseDTO;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/habits")
@RequiredArgsConstructor
public class HabitController {
    private final CreateHabitUseCase createHabitUseCase;
    private final RetrieveHabitsUseCase retrieveHabitsUseCase;
    private final HabitDtoMapper habitDtoMapper;

    @PostMapping
    public ResponseEntity<HabitResponseDTO> create(@Valid @RequestBody HabitRequestDTO requestDTO) {
        Habit habit = habitDtoMapper.toDomain(requestDTO);
        Habit createdHabit = createHabitUseCase.create(habit);

        return ResponseEntity.status(HttpStatus.CREATED).body(habitDtoMapper.toResponse(createdHabit));
    }

    @GetMapping
    public ResponseEntity<List<HabitResponseDTO>> getAll() {
        List<Habit> habits = retrieveHabitsUseCase.getAll();
        List<HabitResponseDTO> responseDTOs = habits.stream()
                .map(habitDtoMapper::toResponse)
                .toList();
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HabitResponseDTO> getById(@PathVariable String id) {
        Habit habit = retrieveHabitsUseCase.getById(id);
        HabitResponseDTO responseDTO = habitDtoMapper.toResponse(habit);
        return ResponseEntity.ok(responseDTO);
    }
}
