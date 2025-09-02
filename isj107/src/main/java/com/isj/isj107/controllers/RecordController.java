package com.isj.isj107.controllers;

import com.isj.isj107.entity.MedicalRecord;
import com.isj.isj107.entity.Patient;
import com.isj.isj107.repository.MedicalRecordRepository;
import com.isj.isj107.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/records")
public class RecordController {
    private final MedicalRecordRepository recordRepo;
    private final PatientRepository patientRepo;

    public RecordController(MedicalRecordRepository recordRepo, PatientRepository patientRepo) {
        this.recordRepo = recordRepo;
        this.patientRepo = patientRepo;
    }

//    @PostMapping("/{patientId}")
//    public MedicalRecord uploadRecord(@PathVariable Long patientId, @RequestParam String filePath) {
//        Patient patient = patientRepo.findById(patientId).orElseThrow();
//
//        // Generate hash from filePath (simplified for now)
//        String fileHash = String.valueOf(filePath.hashCode());
//
//        MedicalRecord record = MedicalRecord.builder()
//                .patient(patient)
//                .filePath(filePath)
//                .fileHash(fileHash)
//                .uploadedAt(LocalDateTime.now())
//                .build();
//
//        return recordRepo.save(record);
//    }

    @GetMapping("/{id}")
    public MedicalRecord getRecord(@PathVariable Long id) {
        return recordRepo.findById(id).orElseThrow();
    }
}
