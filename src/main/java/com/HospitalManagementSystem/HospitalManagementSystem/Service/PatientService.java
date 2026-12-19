package com.HospitalManagementSystem.HospitalManagementSystem.Service;

import com.HospitalManagementSystem.HospitalManagementSystem.Exception.DuplicateResourceException;
import com.HospitalManagementSystem.HospitalManagementSystem.Exception.ResourceNotFoundException;
import com.HospitalManagementSystem.HospitalManagementSystem.Model.Patients;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.PatientsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private PatientsRepository patientsRepository;

    public PatientService(PatientsRepository patientsRepository) {this.patientsRepository = patientsRepository;}

    public Patients addPatientInSystem(Patients patients){
        if (idExists(patients)){
            throw new DuplicateResourceException("This id: "+ patients.getId()+ " is used already to this person "+ patients.getPatientName()+".");
        }
        Patients addPatient = patientsRepository.save(patients);
        return addPatient;
    }

    public List<Patients> getAllPatients(Patients patients) {
        List<Patients> patientsList = patientsRepository.findAll();
        if (patientsList.isEmpty()){
                throw new ResourceNotFoundException("Patient with id "+ patients.getId() + " not found");
        }
        return patientsList;
    }

    public Patients getPatientById(Long id) {
        Patients getPatient = patientsRepository.findById(id)
                .orElseThrow( ()->
                        new ResourceNotFoundException("Patient with id "+ id + " not found"));
        return  getPatient;
    }

    public Patients updatePatientDetails(Long id, Patients patients) {
        Patients PatientRes = patientsRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with id "+ id + " not found"));

        PatientRes.setPatientName(patients.getPatientName());
        PatientRes.setPatientEmail(patients.getPatientEmail());
        PatientRes.setPatientGen(patients.getPatientGen());
        PatientRes.setPatientNumber(patients.getPatientNumber());
        PatientRes.setAge(patients.getAge());
        PatientRes.setAddress(patients.getAddress());

        return patientsRepository.save(PatientRes);
    }

    public void deletePaatientById(Long id) {
        Patients deletePatient = patientsRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient with id "+ id + " not found"));
        patientsRepository.delete(deletePatient);
    }

    private boolean idExists(Patients patients){
        return patientsRepository.existsById(patients.getId());
    }
}
