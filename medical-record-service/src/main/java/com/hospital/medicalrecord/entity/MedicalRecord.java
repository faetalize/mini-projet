package com.hospital.medicalrecord.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medical_records")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false)
    private boolean patientVerifie;

    @Column(nullable = false)
    private LocalDateTime dateCreation;

    @Column(nullable = false)
    private String notesInitiales;

    @OneToMany(mappedBy = "dossierMedical", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<DiagnosticEntry> diagnostics = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public boolean isPatientVerifie() {
        return patientVerifie;
    }

    public void setPatientVerifie(boolean patientVerifie) {
        this.patientVerifie = patientVerifie;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getNotesInitiales() {
        return notesInitiales;
    }

    public void setNotesInitiales(String notesInitiales) {
        this.notesInitiales = notesInitiales;
    }

    public List<DiagnosticEntry> getDiagnostics() {
        return diagnostics;
    }

    public void ajouterDiagnostic(DiagnosticEntry diagnostic) {
        diagnostics.add(diagnostic);
        diagnostic.setDossierMedical(this);
    }
}
