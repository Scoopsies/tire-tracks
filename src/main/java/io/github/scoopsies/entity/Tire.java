package io.github.scoopsies.entity;

import java.util.UUID;

public class Tire {
    private final UUID id;
    private final String compound;
    private int sessionsUsed;

    public Tire(String compound) {
        this(null, compound, 0);
    }

    public Tire(UUID id, String compound, int sessionsUsed) {
        this.id = id;
        this.compound = compound;
        this.sessionsUsed = sessionsUsed;
    }

    public UUID getId() {
        return id;
    }

    public String getCompound() {
        return compound;
    }

    public int getSessionsUsed() {
        return sessionsUsed;
    }

    public void addSession() {
        sessionsUsed++;
    }
}
