package io.github.scoopsies.usecase;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.usecase.port.CarRepository;

public class SaveCar {
    private final CarRepository carRepository;

    public SaveCar(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public Car execute(SaveCarRequest request) {
        Car car = new Car(request.make(), request.model(), request.year());
        return carRepository.save(car);
    }
}
