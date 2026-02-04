package io.github.scoopsies.adapter.persistence;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.usecase.port.CarRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InMemoryCarRepository implements CarRepository {
    private final Map<UUID, Car> cars = new HashMap<>();

    @Override
    public Car save(Car car) {
        UUID id = UUID.randomUUID();
        Car savedCar = new Car(id, car.getMake(), car.getModel(), car.getYear());
        cars.put(id, savedCar);
        return savedCar;
    }

    @Override
    public Car findById(UUID id) {
        return cars.get(id);
    }
}
