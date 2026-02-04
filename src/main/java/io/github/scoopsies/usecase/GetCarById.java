package io.github.scoopsies.usecase;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.usecase.port.CarRepository;

import java.util.UUID;

public class GetCarById {
    private final CarRepository repo;

    GetCarById(CarRepository repo) {
        this.repo = repo;
    }

    public Car execute(UUID id) {
        return repo.findById(id);
    }
}
