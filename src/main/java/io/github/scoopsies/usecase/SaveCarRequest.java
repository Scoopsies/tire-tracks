package io.github.scoopsies.usecase;

public record SaveCarRequest(
    String make,
    String model,
    int year
) {}
