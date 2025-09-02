package com.isj.isj107.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccessRequestDTO {

    @NotNull
    private Long doctorId;

    @NotNull
    private Long patientId;

    @NotNull
    private Long recordId;

    public AccessRequestDTO() {
    }

    public AccessRequestDTO(Long doctorId, Long patientId, Long recordId) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.recordId = recordId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }
}
