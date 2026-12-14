package skryabina.aa.task.dao.medicine;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.Hospital;

import java.util.List;
import java.util.Optional;


@Repository
public interface HospitalRepository extends JpaRepository<skryabina.aa.task.entity.medicine.Hospital, Integer> {

    @Override
    Optional<Hospital> findById(Integer integer);
    @Query(value = "SELECT * FROM hospital WHERE city = 'Москва' ", nativeQuery = true)
    public List<Hospital> getAllHospitalsMoskva();
    @Query(value = "SELECT * FROM hospital WHERE city = 'Санкт-Петербург' ", nativeQuery = true)
    public List<Hospital> getAllHospitalsStPetersburg();
    @Query(value = "SELECT * FROM hospital WHERE city = 'Нижний Новгород' ", nativeQuery = true)
    public List<Hospital> getAllHospitalsNizhnyNovgorod();
    @Query(value = "SELECT * FROM hospital WHERE city = 'Самара' ", nativeQuery = true)
    public List<Hospital> getAllHospitalsSamara();
    @Query(value = "select id from hospital where name =:hospitalName ", nativeQuery = true)
    public int getHospitalIdByHospitalName(String hospitalName);

}
