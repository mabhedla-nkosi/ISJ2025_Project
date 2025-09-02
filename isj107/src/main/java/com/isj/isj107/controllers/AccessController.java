package com.isj.isj107.controllers;

import com.isj.isj107.dto.AccessRequestDTO;
import com.isj.isj107.entity.*;
import com.isj.isj107.repository.AccessRequestRepository;
import com.isj.isj107.repository.DoctorRepository;
import com.isj.isj107.repository.MedicalRecordRepository;
import com.isj.isj107.repository.PatientRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/access")
public class AccessController {

    private final AccessRequestRepository accessRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;
    private final MedicalRecordRepository recordRepo;

    public AccessController(AccessRequestRepository accessRepo, DoctorRepository doctorRepo, PatientRepository patientRepo, MedicalRecordRepository recordRepo) {
        this.accessRepo = accessRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
        this.recordRepo = recordRepo;
    }

    @PostMapping("/request")
    public AccessRequest requestAccess(@Valid @RequestBody AccessRequestDTO dto) {
        Doctor doctor = doctorRepo.findById(dto.getDoctorId()).orElseThrow();
        Patient patient = patientRepo.findById(dto.getPatientId()).orElseThrow();
        MedicalRecord record = recordRepo.findById(dto.getRecordId()).orElseThrow();

        AccessRequest accessRequest = AccessRequest.builder()
                .doctor(doctor)
                .patient(patient)
                .medicalRecord(record)
                .status(AccessStatus.PENDING)
                .requestedAt(LocalDateTime.now())
                .build();

        return accessRepo.save(accessRequest);
    }

    @PutMapping("/approve/{requestId}")
    public AccessRequest approveRequest(@PathVariable Long requestId) {
        AccessRequest request = accessRepo.findById(requestId).orElseThrow();
        request.setStatus(AccessStatus.APPROVED);
        request.setApprovedAt(LocalDateTime.now());
        return accessRepo.save(request);
    }
}
