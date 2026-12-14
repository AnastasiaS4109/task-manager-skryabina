package com.skryabina.aa.medicine.model;

import com.skryabina.aa.medicine.supplementary.TimeRange;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.skryabina.aa.medicine.dao.HospitalRepository;
import com.skryabina.aa.medicine.dao.MedicalDepartmentRepository;
import com.skryabina.aa.medicine.dao.medicalStaff.DoctorRepository;
import com.skryabina.aa.medicine.dao.patient.NormalRepository;
import com.skryabina.aa.medicine.entity.Appointment;
import com.skryabina.aa.medicine.entity.medicalStaff.Doctor;
import com.skryabina.aa.medicine.entity.medicalStaff.MedicalSupervisor;
import com.skryabina.aa.medicine.supplementary.TimeRange;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Component
public class DtoEntityConverter {
    @Autowired
    private HospitalRepository hospitalRepositoryDao;
    @Autowired
    private MedicalDepartmentRepository medicalDepartmentRepositoryDao;
    @Autowired
    private DoctorRepository doctorRepositoryDao;
    @Autowired
    private NormalRepository normalRepositoryDao;
    

    public Doctor convert(com.skryabina.aa.medicine.model.DoctorDTO doctorDto) {
        Doctor doctor = new Doctor(); // Создаём экземпляр целевого класса
        doctor.setId(doctorDto.getId());
        System.out.println("D_T_O: " + doctorDto + " " + doctorDto.getRating());
        doctor.setSurname(doctorDto.getSurname());
        doctor.setName(doctorDto.getName());
        doctor.setMiddleName(doctorDto.getMiddleName());
        System.out.println("DOCDTO1");
        doctor.setHospitalId(hospitalRepositoryDao.getHospitalIdByHospitalName(doctorDto.getHospitalName()));

        doctor.setMedicalDepartmentId((medicalDepartmentRepositoryDao.getMedicalDepartmentIdByMedicalDepartmentName(doctorDto.getMedicalDepartmentName())));
        System.out.println("DOCDTO2");
        doctor.setPosition(doctorDto.getPosition());
        doctor.setRating(doctorDto.getRating());

        doctor.setSpecialPosition(doctorDto.getSpecialPosition());

        return doctor;
    }

    public com.skryabina.aa.medicine.model.DoctorDTO convert(Doctor doctor) {

        com.skryabina.aa.medicine.model.DoctorDTO doctorDTO = new com.skryabina.aa.medicine.model.DoctorDTO(); // Создаём экземпляр целевого класса
        doctorDTO.setId(doctor.getId());
        doctorDTO.setSurname(doctor.getSurname());
        doctorDTO.setName(doctor.getName());
        doctorDTO.setMiddleName(doctor.getMiddleName());

        doctorDTO.setHospitalName(hospitalRepositoryDao.findById(doctor.getHospitalId()).get().getName());

        doctorDTO.setMedicalDepartmentName(medicalDepartmentRepositoryDao.findById(doctor.getMedicalDepartmentId()).get().getName());
        doctorDTO.setPosition(doctor.getPosition());
        doctorDTO.setRating(doctor.getRating());
        return doctorDTO;
    }

    public MedicalSupervisor convert(MedicalSupervisorDTO medicalSupervisorDto) {
        MedicalSupervisor medicalSupervisor = new MedicalSupervisor(); // Создаём экземпляр целевого класса
        medicalSupervisor.setId(medicalSupervisorDto.getId());
        System.out.println("MSD_T_O: " + medicalSupervisorDto + " " + medicalSupervisorDto.getRating());
        medicalSupervisor.setSurname(medicalSupervisorDto.getSurname());
        medicalSupervisor.setName(medicalSupervisorDto.getName());
        medicalSupervisor.setMiddleName(medicalSupervisorDto.getMiddleName());
        System.out.println("MS1");
        medicalSupervisor.setHospitalId(hospitalRepositoryDao.getHospitalIdByHospitalName(medicalSupervisorDto.getHospitalName()));

        medicalSupervisor.setMedicalDepartmentId(medicalDepartmentRepositoryDao.getMedicalDepartmentIdByMedicalDepartmentName(medicalSupervisorDto.getMedicalDepartmentName()));
        System.out.println("MS2");
        medicalSupervisor.setPosition(medicalSupervisorDto.getPosition());
        medicalSupervisor.setRating(medicalSupervisorDto.getRating());
        medicalSupervisor.setTelephone(medicalSupervisorDto.getTelephone());
        return medicalSupervisor;
    }

    public MedicalSupervisorDTO convert(MedicalSupervisor medicalSupervisor) {

        MedicalSupervisorDTO medicalSupervisorDTO = new MedicalSupervisorDTO(); // Создаём экземпляр целевого класса
        medicalSupervisorDTO.setId(medicalSupervisor.getId());
        medicalSupervisorDTO.setSurname(medicalSupervisor.getSurname());
        medicalSupervisorDTO.setName(medicalSupervisor.getName());
        medicalSupervisorDTO.setMiddleName(medicalSupervisor.getMiddleName());

        medicalSupervisorDTO.setHospitalName(hospitalRepositoryDao.findById(medicalSupervisor.getHospitalId()).get().getName());

        medicalSupervisorDTO.setMedicalDepartmentName(medicalDepartmentRepositoryDao.findById(medicalSupervisor.getMedicalDepartmentId()).get().getName());
        medicalSupervisorDTO.setPosition(medicalSupervisor.getPosition());
        medicalSupervisorDTO.setRating(medicalSupervisor.getRating());
        return medicalSupervisorDTO;
    }



    public com.skryabina.aa.medicine.model.AppointmentDTO convert(Appointment appointment) {
        com.skryabina.aa.medicine.model.AppointmentDTO appointmentDTO = new com.skryabina.aa.medicine.model.AppointmentDTO(); // Создаём экземпляр целевого класса
        appointmentDTO.setId(appointment.getId());
        appointmentDTO.setCity(appointment.getCity());
        appointmentDTO.setHospital(hospitalRepositoryDao.findById(appointment.getHospitalId()).get().getName());
        appointmentDTO.setMedicalDepartment(medicalDepartmentRepositoryDao.findById(appointment.getMedicalDepartmentId()).get().getName());
        appointmentDTO.setDoctorId(String.valueOf(appointment.getDoctorId()));
        appointmentDTO.setPatientSnils(String.valueOf(normalRepositoryDao.findById(appointment.getPatientId()).get().getSnils()));
        appointmentDTO.setAppointmentDate(appointment.getAppointmentDate().toString());
        appointmentDTO.setAppointmentTime(appointment.getAppointmentTime());
        return appointmentDTO;
    }

    public Appointment convert(com.skryabina.aa.medicine.model.AppointmentDTO appointmentDto) throws ParseException {
        System.out.println("CONVERTER");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Appointment appointment = new Appointment(); // Создаём экземпляр целевого класса
        System.out.println(appointmentDto.getCity());
        appointment.setCity(appointmentDto.getCity());
        System.out.println(appointmentDto.getHospital());
        appointment.setHospitalId(hospitalRepositoryDao.getHospitalIdByHospitalName(appointmentDto.getHospital()));
        System.out.println(appointmentDto.getMedicalDepartment());
        appointment.setMedicalDepartmentId(medicalDepartmentRepositoryDao.getMedicalDepartmentIdByMedicalDepartmentName(appointmentDto.getMedicalDepartment()));
        System.out.println(appointmentDto.getDoctorId());
        appointment.setDoctorId(Integer.parseInt(appointmentDto.getDoctorId()));
        System.out.println(appointmentDto.getPatientSnils());
        appointment.setPatientId(normalRepositoryDao.findNormalPatientBySnils(Integer.parseInt(appointmentDto.getPatientSnils())).getId());
        LocalDate localDate=LocalDate.parse(appointmentDto.getAppointmentDate(), DateTimeFormatter.ISO_DATE);
        System.out.println(appointmentDto.getAppointmentDate());
        appointment.setAppointmentDate(sdf.parse(appointmentDto.getAppointmentDate()));
        System.out.println(appointmentDto.getAppointmentTime());
        appointment.setAppointmentTime(appointmentDto.getAppointmentTime());
        return appointment;
    }

    public TimeRange stringToTimeRange(String appointmentTime){
        String []timeMoments=appointmentTime.split(",");
        String  t1=timeMoments[0].replace("[","");
        String  t2=timeMoments[1].replace("]","");
        LocalTime localtime1=LocalTime.parse(t1);
        System.out.println("LT1:"+localtime1);
        LocalTime localtime2=LocalTime.parse(t2);
        System.out.println("LT2:"+localtime2);
        return new TimeRange(localtime1,localtime2);
    }


}
