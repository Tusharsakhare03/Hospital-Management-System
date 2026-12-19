package com.HospitalManagementSystem.HospitalManagementSystem.Repository;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patients;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientsRepository extends JpaRepository<Patients,Long> {
}
