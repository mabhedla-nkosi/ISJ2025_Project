package com.isj.isj107.repository;

import com.isj.isj107.entity.AccessRequest;
import com.isj.isj107.entity.AccessStatus;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface AccessRequestRepository extends JpaRepository<AccessRequest, Long> {

    Optional<Object> findByMedicalRecord_RecordIdAndStatus(Long recordId, String approved);
    Optional<Object> findByRequestId(String recordId);

    Optional<Object> findByMedicalRecord_RecordIdAndPatient_PatientId(Long recordId, Long currentPatientId);

    boolean existsByDoctorIdAndPatientIdAndStatus(Long doctorId, Long patientId, AccessStatus accessStatus);
}
