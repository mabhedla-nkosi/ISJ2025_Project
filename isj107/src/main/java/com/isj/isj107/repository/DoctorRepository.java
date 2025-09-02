package com.isj.isj107.repository;

import com.isj.isj107.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Object> findByEmail(String email);
}
