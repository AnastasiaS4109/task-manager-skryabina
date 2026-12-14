package skryabina.aa.task.dao.medicine.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import skryabina.aa.task.entity.medicine.patient.Retiree;

@Repository
    interface RetireeRepository extends JpaRepository<Retiree, Integer> {
    }