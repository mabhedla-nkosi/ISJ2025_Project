package com.isj.isj107.service;

import com.isj.isj107.dto.ActionDTO;
import com.isj.isj107.dto.LoginDTO;
import com.isj.isj107.dto.PatientRegisterDTO;
import com.isj.isj107.entity.AccessRequest;
import com.isj.isj107.entity.MedicalRecord;
import com.isj.isj107.entity.Patient;

public interface PatientService {

    Patient register(PatientRegisterDTO dto);
    Patient login(LoginDTO request);
    AccessRequest handleAccess(ActionDTO action);
    MedicalRecord downloadRecord(Long recordId, Long patientId);
}
