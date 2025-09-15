package com.example.flight_route_app.service;

import com.example.flight_route_app.model.AircraftState;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.*;

@Service
public class OpenSkyService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String API_URL = "https://opensky-network.org/api/states/all";

    public List<AircraftState> getFlightsByCallsign(String callsign) {
        String url = UriComponentsBuilder.fromHttpUrl(API_URL).toUriString();
        Map<?,?> json = restTemplate.getForObject(url, Map.class);

        List<List<Object>> states = (List<List<Object>>) json.get("states");
        List<AircraftState> results = new ArrayList<>();

        if (states == null) return results;

        for (List<Object> s : states) {
            String cs = s.get(1) != null ? s.get(1).toString().trim() : "";
            if (cs.equalsIgnoreCase(callsign)) {
                Double lat = (Double) s.get(6);
                Double lon = (Double) s.get(5);
                Double alt = s.get(7) instanceof Number n ? n.doubleValue() : 0.0;
                Double vel = s.get(9) instanceof Number n2 ? n2.doubleValue() : 0.0;
                Long last = ((Number) s.get(4)).longValue();
                results.add(new AircraftState(s.get(0).toString(), cs, lat, lon, alt, vel, last));
            }
        }
        return results;
    }
}
