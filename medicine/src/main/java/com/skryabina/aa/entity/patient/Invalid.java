package com.skryabina.aa.medicine.entity.patient;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;


@Entity
//@Table(name = "invalid")
@Getter
@Setter
@NoArgsConstructor
public class Invalid extends com.skryabina.aa.medicine.entity.patient.Patient {
    public Invalid(int id, String surname, String name, String middleName, int snils, Date dateOfBirth, String address, int disabilityGroup, int medicalSupervisorId) {
        super(id, surname, name, middleName, snils, dateOfBirth, address);
        this.disabilityGroup = disabilityGroup;
        this.medSupervisorId=medicalSupervisorId;
    }
    @Column(name = "disabilityGroup")
    private int disabilityGroup;
    @Column(name = "medSupervisorId")
    private int medSupervisorId;

}
