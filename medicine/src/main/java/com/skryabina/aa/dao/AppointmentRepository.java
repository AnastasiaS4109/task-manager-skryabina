package skryabina.aa.task.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import skryabina.aa.task.entity.medicine.Appointment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Set;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    @Query(value = "SELECT  hospital.id from taskmanager.hospital where hospital.name= :hospitalName", nativeQuery = true)
    public int getHospitalIdByHospitalName(@RequestParam("hospitalName") int hospitalName);

    @Query(value = "SELECT EXISTS ( SELECT 1   FROM information_schema.tables  WHERE table_schema = 'taskmanager' AND table_name " +
            "=:partitionName) AS table_exists;", nativeQuery = true)
    public boolean verifyTableSqlExists(@RequestParam("partitionName") String partitionName);


//    @Query(value = "SELECT appointment_time from taskmanager.appointment where appointment_date=:appointmentDate" , nativeQuery = true)
//    public ArrayList<?> getTimeIntervals(@RequestParam("appointmentDate") LocalDate appointmentDate);
@Query(value="SELECT appointment_time  from taskmanager.appointment where hospital_id=:hospitalId and medical_department_id=:medicalDepartmentId and doctor_id=:doctorId and appointment_date=:appointmentDate", nativeQuery = true)
public ArrayList<?> getTimeIntervals(@RequestParam("hospitalId") int hospitalId,@RequestParam("medicalDepartmentId") int medicalDepartmentId,@RequestParam( "doctorId")int  doctorId,@RequestParam("appointmentDate") LocalDate appointmentDate);
    @Query(value = "SELECT * FROM taskmanager.appointment", nativeQuery = true)
    public Set<Appointment> getAllAppointments();

@Query(value="SELECT format(appointment_time, 'HH24:MI') AS formatted_time from taskmanager.appointment where hospital_id=:hospitalI and medical_department_id=:medicalDepartmentId and doctor_id=:doctorId and appointment_date=:appointmentDate", nativeQuery = true)
public ArrayList<?> getTimeIntervals1(@RequestParam("hospitalId") String hospitalId,@RequestParam("medicalDepartmentId") String medicalDepartmentId,@RequestParam( "doctorId") String doctorId,@RequestParam("appointmentDate") LocalDate appointmentDate);

    @Query(value = "SELECT  medical_department.id from taskmanager.medical_department where medical_department.name= :medicalDepartmentName", nativeQuery = true)
    public int getMedicalDepartmentIdByMedicalDepartmentName(@RequestParam("medicalDepartmentName") int medicalDepartmentName);



}
