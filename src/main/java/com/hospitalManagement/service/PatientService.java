package com.hospitalManagement.service;

import com.hospitalManagement.entity.Patient;
import com.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private static PatientRepository patientRepository;

    @Transactional
    public Patient findById(Long id){
        Patient patient = patientRepository
                .findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Patient not found for id : " + id));
        //dirty checking
        Patient p2 = patientRepository.findById(id).orElseThrow();
        return patient;
    }
}
