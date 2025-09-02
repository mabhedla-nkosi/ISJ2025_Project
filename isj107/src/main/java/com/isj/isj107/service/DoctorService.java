package com.isj.isj107.service;

import com.isj.isj107.dto.ActionDTO;
import com.isj.isj107.dto.DoctorRegisterDTO;
import com.isj.isj107.dto.LoginDTO;
import com.isj.isj107.entity.AccessRequest;
import com.isj.isj107.entity.Doctor;
import com.isj.isj107.entity.MedicalRecord;

public interface DoctorService {

    Doctor register(DoctorRegisterDTO dto);
    Doctor login(LoginDTO dto);
    AccessRequest handleAccess(ActionDTO action);
    MedicalRecord uploadDiagnosis(Long patientId, MedicalRecord record);
    MedicalRecord downloadRecord(Long doctorId, Long recordId);
}
