package io.github.scoopsies.usecase;

import io.github.scoopsies.entity.Tire;
import io.github.scoopsies.usecase.port.TireRepository;

public class SaveTire {
    private final TireRepository tireRepository;

    public SaveTire(TireRepository tireRepository) {
        this.tireRepository = tireRepository;
    }

    public Tire execute(SaveTireRequest request) {
        Tire tire = new Tire(request.compound());
        return tireRepository.save(tire);
    }
}
