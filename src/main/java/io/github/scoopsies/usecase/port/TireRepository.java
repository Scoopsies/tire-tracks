package io.github.scoopsies.usecase.port;

import io.github.scoopsies.entity.Tire;

import java.util.List;
import java.util.UUID;

public interface TireRepository {
    Tire save(Tire tire);
    Tire findById(UUID id);
    List<Tire> findAll();
}
