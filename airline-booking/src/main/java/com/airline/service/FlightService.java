package com.airline.service;

import com.airline.model.Flight;

import java.util.HashMap;
import java.util.Map;

public class FlightService {
    private Map<String, Flight> flightData = new HashMap<>();

    public FlightService() {
        flightData.put("FL123", new Flight("FL123", 2));
        flightData.put("FL456", new Flight("FL456", 0));
    }

    public boolean isSeatAvailable(String flightNumber) {
        Flight flight = flightData.get(flightNumber);
        return flight != null && flight.getAvailableSeats() > 0;
    }

    public void bookSeat(String flightNumber) {
        Flight flight = flightData.get(flightNumber);
        if (flight != null && flight.getAvailableSeats() > 0) {
            flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        }
    }
}
