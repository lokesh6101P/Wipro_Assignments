package com.healthcare.repo;

import java.time.LocalDate;
import java.util.*;

public class DoctorRepository {

    private final Map<String, List<LocalDate>> doctorSchedules = new HashMap<>();

    
    public void setDoctorSchedules(Map<String, List<String>> rawSchedules) {
        for (Map.Entry<String, List<String>> entry : rawSchedules.entrySet()) {
            List<LocalDate> localDates = new ArrayList<>();
            for (String dateStr : entry.getValue()) {
                localDates.add(LocalDate.parse(dateStr));
            }
            doctorSchedules.put(entry.getKey(), localDates);
        }
    }

    public boolean isAvailable(String doctorId, LocalDate date) {
        List<LocalDate> availableDates = doctorSchedules.get(doctorId);
        return availableDates != null && availableDates.contains(date);
    }
}