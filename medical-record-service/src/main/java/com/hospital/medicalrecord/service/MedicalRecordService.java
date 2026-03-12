package com.hospital.medicalrecord.service;

import com.hospital.medicalrecord.dto.AddDiagnosticRequest;
import com.hospital.medicalrecord.dto.DiagnosticResponse;
import com.hospital.medicalrecord.dto.MedicalRecordRequest;
import com.hospital.medicalrecord.dto.MedicalRecordResponse;
import com.hospital.medicalrecord.dto.PatientSummary;
import com.hospital.medicalrecord.entity.DiagnosticEntry;
import com.hospital.medicalrecord.entity.MedicalRecord;
import com.hospital.medicalrecord.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientLookupService patientLookupService;

    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository, PatientLookupService patientLookupService) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.patientLookupService = patientLookupService;
    }

    @Transactional
    public MedicalRecordResponse creerDossier(MedicalRecordRequest request) {
        PatientSummary patient = patientLookupService.recupererPatient(request.patientId());

        MedicalRecord medicalRecord = new MedicalRecord();
        medicalRecord.setPatientId(request.patientId());
        medicalRecord.setPatientVerifie(patient.disponible());
        medicalRecord.setDateCreation(LocalDateTime.now());
        medicalRecord.setNotesInitiales(request.notesInitiales());

        return mapToResponse(medicalRecordRepository.save(medicalRecord), patient);
    }

    @Transactional
    public MedicalRecordResponse ajouterDiagnostic(Long recordId, AddDiagnosticRequest request) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Dossier medical introuvable"));

        DiagnosticEntry diagnostic = new DiagnosticEntry();
        diagnostic.setDescription(request.description());
        diagnostic.setDateDiagnostic(request.dateDiagnostic() == null ? LocalDateTime.now() : request.dateDiagnostic());
        medicalRecord.ajouterDiagnostic(diagnostic);

        PatientSummary patient = patientLookupService.recupererPatient(medicalRecord.getPatientId());
        return mapToResponse(medicalRecordRepository.save(medicalRecord), patient);
    }

    @Transactional(readOnly = true)
    public MedicalRecordResponse recupererDossier(Long recordId) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Dossier medical introuvable"));

        PatientSummary patient = patientLookupService.recupererPatient(medicalRecord.getPatientId());
        return mapToResponse(medicalRecord, patient);
    }

    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> recupererHistoriquePatient(Long patientId) {
        PatientSummary patient = patientLookupService.recupererPatient(patientId);
        return medicalRecordRepository.findByPatientIdOrderByDateCreationDesc(patientId)
                .stream()
                .map(record -> mapToResponse(record, patient))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MedicalRecordResponse> listerDossiers() {
        return medicalRecordRepository.findAll()
                .stream()
                .map(record -> {
                    PatientSummary patient = patientLookupService.recupererPatient(record.getPatientId());
                    return mapToResponse(record, patient);
                })
                .toList();
    }

    private MedicalRecordResponse mapToResponse(MedicalRecord medicalRecord, PatientSummary patient) {
        return new MedicalRecordResponse(
                medicalRecord.getId(),
                medicalRecord.getPatientId(),
                medicalRecord.isPatientVerifie(),
                medicalRecord.getDateCreation(),
                medicalRecord.getNotesInitiales(),
                patient,
                medicalRecord.getDiagnostics().stream()
                        .map(diagnostic -> new DiagnosticResponse(
                                diagnostic.getId(),
                                diagnostic.getDescription(),
                                diagnostic.getDateDiagnostic()
                        ))
                        .toList()
        );
    }
}
