package io.github.scoopsies.usecase;

import io.github.scoopsies.adapter.persistence.InMemoryCarRepository;
import io.github.scoopsies.entity.Car;
import io.github.scoopsies.usecase.port.CarRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SaveCarConfigurationTest {

    @Test
    void savesCarConfiguration() {
        CarRepository repo = new InMemoryCarRepository();
        SaveCarConfiguration useCase = new SaveCarConfiguration(repo);

        Car saved = useCase.execute(new SaveCarRequest("Mazda", "Miata", 2003));

        assertNotNull(saved.getId());
        assertEquals("Mazda", saved.getMake());
        assertEquals("Miata", saved.getModel());
        assertEquals(2003, saved.getYear());
    }
}
