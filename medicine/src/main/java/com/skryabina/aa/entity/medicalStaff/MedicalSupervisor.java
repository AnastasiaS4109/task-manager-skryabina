package com.skryabina.aa.medicine.entity.medicalStaff;

import com.skryabina.aa.medicine.entity.medicalStaff.MedicalStaff;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "medical_supervisor")
public class MedicalSupervisor extends MedicalStaff {
    @Column(name = "telephone")
    private String telephone;
}
