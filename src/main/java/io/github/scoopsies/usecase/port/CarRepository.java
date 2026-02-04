package io.github.scoopsies.usecase.port;

import io.github.scoopsies.entity.Car;

import java.util.UUID;

public interface CarRepository {
    Car save(Car car);
    Car findById(UUID id);
}
