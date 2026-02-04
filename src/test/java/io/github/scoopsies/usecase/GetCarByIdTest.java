package io.github.scoopsies.usecase;

import io.github.scoopsies.adapter.persistence.InMemoryCarRepository;
import io.github.scoopsies.entity.Car;
import io.github.scoopsies.usecase.port.CarRepository;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class GetCarByIdTest {
    @Test
    public void returnsNullIfNoMatchingUUID() {
        CarRepository repo = new InMemoryCarRepository();
        GetCarById useCase = new GetCarById(repo);
        UUID uuid = UUID.randomUUID();
        assertNull(useCase.execute(uuid));
    }

    @Test
    public void returnsSavedCar() {
        SaveCarRequest saveCarRequest = new SaveCarRequest("Mazda", "Miata", 2003);
        CarRepository repo = new InMemoryCarRepository();
        SaveCar saveCar = new SaveCar(repo);
        GetCarById getCarById = new GetCarById(repo);

        Car expectedCar = saveCar.execute(saveCarRequest);
        UUID carId = expectedCar.getId();
        Car car = getCarById.execute(carId);
        assertNotNull(car);
        assertEquals(expectedCar.getId(), car.getId());
    }
}
