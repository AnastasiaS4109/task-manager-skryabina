package com.skryabina.aa.medicine.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AppointmentDTO {

    private int id;
    private String city;
    private String hospital;
    private String medicalDepartment;
    private String doctorId;
    private String patientSnils;
    private String appointmentDate;
    private String appointmentTime;
    private int discussion_id;
    private String discussion;

    public AppointmentDTO(int id, String city, String medicalDepartment, String hospital, String doctorId, String patientSnils, String appointmentDate, String appointmentTime, int discussion_id, String discussion) {
        this.id = id;
        this.city = city;
        this.medicalDepartment = medicalDepartment;
        this.hospital = hospital;
        this.doctorId = doctorId;
        this.patientSnils = patientSnils;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.discussion_id = discussion_id;
        this.discussion= discussion;
    }
    public AppointmentDTO( String city, String medicalDepartment, String hospital, String doctorId, String patientSnils, String appointmentDate, String appointmentTime) {
        this.id = id;
        this.city = city;
        this.medicalDepartment = medicalDepartment;
        this.hospital = hospital;
        this.doctorId = doctorId;
        this.patientSnils = patientSnils;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.discussion_id = discussion_id;
        this.discussion= discussion;
    }

    public AppointmentDTO(){}
}
