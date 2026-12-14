package skryabina.aa.task.dao.medicine.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.patient.Invalid;

@Repository
public interface InvalidRepository extends JpaRepository<Invalid, Integer> {
}
