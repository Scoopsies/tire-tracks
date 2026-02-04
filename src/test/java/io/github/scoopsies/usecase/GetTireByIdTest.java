package io.github.scoopsies.usecase;

import io.github.scoopsies.adapter.persistence.InMemoryTireRepository;
import io.github.scoopsies.entity.Tire;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class GetTireByIdTest {
    @Test
    public void returnsNullIfNoMatchingUUID() {
        InMemoryTireRepository repo = new InMemoryTireRepository();
        GetTireById useCase = new GetTireById(repo);
        UUID uuid = UUID.randomUUID();
        assertNull(useCase.execute(uuid));
    }

    @Test
    void returnsTireIfPresent() {
        SaveTireRequest tireRequest = new SaveTireRequest("Hoosier R7");
        InMemoryTireRepository repo = new InMemoryTireRepository();
        SaveTire saveTire = new SaveTire(repo);
        GetTireById useCase = new GetTireById(repo);
        Tire expectedTire = saveTire.execute(tireRequest);
        Tire returnedTire = useCase.execute(expectedTire.getId());
        assertNotNull(returnedTire);
        assertEquals(expectedTire.getId(), returnedTire.getId());
    }
}
