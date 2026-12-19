package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patients;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public ResponseEntity<Patients> addPatientInSystem(@RequestBody Patients patients){

        Patients addPatient = patientService.addPatientInSystem(patients);
        return ResponseEntity.status(HttpStatus.CREATED).body(addPatient);
    }

    @GetMapping
    public ResponseEntity<List<Patients>> getAllPatients(Patients patients){
        List<Patients> getAllPatients = patientService.getAllPatients(patients);
        return ResponseEntity.ok(getAllPatients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patients> getPatientById(@PathVariable Long id){
        Patients getPatientById = patientService.getPatientById(id);
        return ResponseEntity.ok(getPatientById);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patients> updatePatientDetails(@PathVariable Long id,@RequestBody Patients patients){
        Patients updatedPatient = patientService.updatePatientDetails(id,patients);
        return ResponseEntity.ok(updatedPatient);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable Long id){
        patientService.deletePaatientById(id);

        return ResponseEntity.noContent().build();
    }

}
