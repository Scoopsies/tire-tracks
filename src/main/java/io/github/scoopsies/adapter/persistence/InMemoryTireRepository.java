package io.github.scoopsies.adapter.persistence;

import io.github.scoopsies.entity.Tire;
import io.github.scoopsies.usecase.port.TireRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class InMemoryTireRepository implements TireRepository {
    private final Map<UUID, Tire> tires = new HashMap<>();

    @Override
    public Tire save(Tire tire) {
        if (tire.getId() == null) {
            UUID id = UUID.randomUUID();
            Tire savedTire = new Tire(id, tire.getCompound(), tire.getSessionsUsed());
            tires.put(id, savedTire);
            return savedTire;
        } else {
            Tire savedTire = new Tire(tire.getId(), tire.getCompound(), tire.getSessionsUsed());
            tires.put(tire.getId(), savedTire);
            return savedTire;
        }
    }

    @Override
    public Tire findById(UUID id) {
        return tires.get(id);
    }

    @Override
    public List<Tire> findAll() {
        return new ArrayList<>(tires.values());
    }
}
