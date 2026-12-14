package com.skryabina.aa.medicine.service.med;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.skryabina.aa.task.dao.AppointmentRepository;
import com.skryabina.aa.medicine.entity.Appointment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepositoryDao;

    @Override
    public void saveAppointment(Appointment appointment) {
        appointmentRepositoryDao.save(appointment);
    }

    @Override
    public boolean verifyPartitionExists(String partitionName) {
      return appointmentRepositoryDao.verifyTableSqlExists(partitionName);
    }


    @Override
    public ArrayList<?> getTimeIntervals(int hospitalId, int medicalDepartmentId, int doctorId, LocalDate appointmentDate) {
         return appointmentRepositoryDao.getTimeIntervals(hospitalId, medicalDepartmentId, doctorId, appointmentDate);
}

    @Override
    public Set<Appointment> getAllAppointments() {
        return new HashSet<>(appointmentRepositoryDao.findAll());
    }
}
