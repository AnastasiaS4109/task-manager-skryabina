package skryabina.aa.task.dao.medicine.patient;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import skryabina.aa.task.entity.medicine.patient.Normal;

import java.util.Date;

@Repository
public interface NormalRepository extends JpaRepository<Normal, Integer> {
    @Query(value = "SELECT * FROM taskmanager.normal WHERE snils = :snils", nativeQuery = true)
    public Normal findNormalPatientBySnils(@RequestParam("snils") int snils);
    @Modifying
    @Query(value = "INSERT into normal ( surname, name,middle_name,snils, date_of_birth, address) values (?,?,?,?,?,?)", nativeQuery = true)
    public void saveNormalPatient(String surname, String name, String middleName, int snils, Date dateOfBirth, String address);



}
