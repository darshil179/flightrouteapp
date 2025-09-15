package com.example.flight_route_app.model;

public record AircraftState(
        String icao24,
        String callsign,
        double latitude,
        double longitude,
        double baroAltitude,
        double velocity,
        long lastContact
) {}
