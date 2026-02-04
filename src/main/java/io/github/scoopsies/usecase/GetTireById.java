package io.github.scoopsies.usecase;


import io.github.scoopsies.entity.Tire;
import io.github.scoopsies.usecase.port.TireRepository;

import java.util.UUID;

public class GetTireById {
    private final TireRepository repository;

    public GetTireById(TireRepository repository) {
        this.repository = repository;
    }

    public Tire execute(UUID id) {
        return repository.findById(id);
    }

}
