package com.isj.isj107.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class MedicalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    @NotNull(message = "Patient must be specified")
    private Patient patient;

    @NotBlank(message = "File path is required")
    private String filePath;   // or store as byte[] if small

    @NotBlank(message = "File hash is required")
    private String fileHash;   // blockchain verification

    private LocalDateTime uploadedAt;

    public MedicalRecord() {
    }

    public MedicalRecord(Long recordId, Patient patient, String filePath, String fileHash, LocalDateTime uploadedAt) {
        this.recordId = recordId;
        this.patient = patient;
        this.filePath = filePath;
        this.fileHash = fileHash;
        this.uploadedAt = uploadedAt;
    }

//    public static Object builder() {
//    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileHash() {
        return fileHash;
    }

    public void setFileHash(String fileHash) {
        this.fileHash = fileHash;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}
