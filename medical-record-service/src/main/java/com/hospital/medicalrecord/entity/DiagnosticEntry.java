package com.hospital.medicalrecord.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "diagnostic_entries")
public class DiagnosticEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private LocalDateTime dateDiagnostic;

    @ManyToOne(optional = false)
    @JoinColumn(name = "medical_record_id")
    private MedicalRecord dossierMedical;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDateDiagnostic() {
        return dateDiagnostic;
    }

    public void setDateDiagnostic(LocalDateTime dateDiagnostic) {
        this.dateDiagnostic = dateDiagnostic;
    }

    public MedicalRecord getDossierMedical() {
        return dossierMedical;
    }

    public void setDossierMedical(MedicalRecord dossierMedical) {
        this.dossierMedical = dossierMedical;
    }
}
