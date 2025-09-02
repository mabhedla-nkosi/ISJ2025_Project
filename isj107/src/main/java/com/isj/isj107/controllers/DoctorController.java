package com.isj.isj107.controllers;


import com.isj.isj107.dto.ActionDTO;
import com.isj.isj107.dto.DoctorRegisterDTO;
import com.isj.isj107.dto.LoginDTO;
import com.isj.isj107.entity.AccessRequest;
import com.isj.isj107.entity.Doctor;
import com.isj.isj107.entity.MedicalRecord;
import com.isj.isj107.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Register a new doctor
    @PostMapping("/register")
    public Doctor register(@Valid @RequestBody DoctorRegisterDTO dto) {
        return doctorService.register(dto);
    }

    // Doctor login
    @PostMapping("/signin")
    public Doctor login(@RequestBody LoginDTO request) {
        return doctorService.login(request);
    }

    // Handle access requests (approve/reject)
    @PutMapping("/access/{requestId}/{action}")
    public AccessRequest handleAccess(@RequestBody ActionDTO action) {
        return doctorService.handleAccess(action);
    }

    // Upload a medical record for a patient
    @PostMapping("/records/upload/{patientId}")
    public MedicalRecord uploadDiagnosis(@PathVariable Long patientId, @Valid @RequestBody MedicalRecord record) {
        return doctorService.uploadDiagnosis(patientId, record);
    }

    // Download a medical record
    @GetMapping("/records/{recordId}")
    public MedicalRecord downloadRecord(@PathVariable Long recordId) {
        return doctorService.downloadRecord(getCurrentDoctorId(), recordId);
    }

    private Long getCurrentDoctorId() {
        // TODO: integrate with authentication
        return 1L;
    }
}
