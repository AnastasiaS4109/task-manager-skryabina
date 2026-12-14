package com.skryabina.aa.medicine.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
public class DoctorDTO {

    private int id;
    private String hospitalName;
    private String surname;
    private String name;
    private String middleName;
    private String medicalDepartmentName;
    private String position;
    private int rating;
    private String specialPosition;

    public DoctorDTO(int id, String hospitalName, String surname, String name, String middleName, String medicalDepartmentName, String position, int rating, String specialPosition) {
        this.id = id;
        this.hospitalName = hospitalName;
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.medicalDepartmentName = medicalDepartmentName;
        this.position = position;
        this.rating = rating;
        this.specialPosition = specialPosition;
    }

    public DoctorDTO(){}
}
