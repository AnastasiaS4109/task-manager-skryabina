package com.skryabina.aa.medicine.service.med;

import com.skryabina.aa.medicine.entity.Appointment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Set;

public interface AppointmentService {
    public void saveAppointment(Appointment appointment);

    public boolean verifyPartitionExists(String partitionName);

    public ArrayList<?> getTimeIntervals(int hospitalId, int medicalDepartmentId, int doctorId, LocalDate appointmentDate);

    public Set<Appointment> getAllAppointments();
}
