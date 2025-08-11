package com.healthcare.service;

import com.healthcare.repo.DoctorRepository;

import java.time.LocalDate;

import java.time.LocalDate;

public class AppointmentService {

    private DoctorRepository doctorRepository;

    public void setDoctorRepository(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public String book(String doctorId, String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);

        if (doctorRepository.isAvailable(doctorId, date)) {
            return "Appointment confirmed";
        } else {
            return "Doctor not available";
        }
    }
}
