package com.isj.isj107.controllers;

import com.isj.isj107.dto.ActionDTO;
import com.isj.isj107.dto.LoginDTO;
import com.isj.isj107.dto.PatientRegisterDTO;
import com.isj.isj107.entity.AccessRequest;
import com.isj.isj107.entity.MedicalRecord;
import com.isj.isj107.entity.Patient;
import com.isj.isj107.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping("/register")
    public Patient register(@Valid @RequestBody PatientRegisterDTO dto) {
        return patientService.register(dto);
    }

    @PostMapping("/signin")
    public Patient login(@RequestBody LoginDTO request) {
        return patientService.login(request);
    }

    @PutMapping("/access/{requestId}/{action}")
    public AccessRequest handleAccess(@RequestBody ActionDTO action) {
        return patientService.handleAccess(action);
    }

    @GetMapping("/records/{recordId}")
    public MedicalRecord downloadRecord(@PathVariable Long recordId) {
        return patientService.downloadRecord(recordId, getCurrentPatientId());
    }

    private Long getCurrentPatientId() {
        // TODO: integrate with authentication
        return 1L;
    }
}
