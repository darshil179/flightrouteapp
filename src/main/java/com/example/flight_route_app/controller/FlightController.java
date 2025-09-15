package com.example.flight_route_app.controller;

import com.example.flight_route_app.model.AircraftState;
import com.example.flight_route_app.service.OpenSkyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FlightController {

    private final OpenSkyService openSkyService;

    public FlightController(OpenSkyService openSkyService) {
        this.openSkyService = openSkyService;
    }

    @GetMapping("/flight/{callsign}")
    public List<AircraftState> getFlight(@PathVariable String callsign) {
        return openSkyService.getFlightsByCallsign(callsign);
    }
}
