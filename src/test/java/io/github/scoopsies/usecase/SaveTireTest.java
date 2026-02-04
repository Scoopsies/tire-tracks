package io.github.scoopsies.usecase;

import io.github.scoopsies.adapter.persistence.InMemoryTireRepository;
import io.github.scoopsies.entity.Tire;
import io.github.scoopsies.usecase.port.TireRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SaveTireTest {

    @Test
    void savesTire() {
        TireRepository repo = new InMemoryTireRepository();
        SaveTire useCase = new SaveTire(repo);

        Tire saved = useCase.execute(new SaveTireRequest("Hoosier R7"));

        assertNotNull(saved.getId());
        assertEquals("Hoosier R7", saved.getCompound());
        assertEquals(0, saved.getSessionsUsed());
    }
}
