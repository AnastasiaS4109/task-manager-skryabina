package skryabina.aa.task.service.med;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import skryabina.aa.task.dao.LlmObjRepository;
import skryabina.aa.task.dao.medicine.HospitalRepository;
import skryabina.aa.task.dao.medicine.MedicalDepartmentRepository;
import skryabina.aa.task.dao.medicine.medicalStaff.DoctorRepository;
import skryabina.aa.task.entity.medicine.MedicalDepartment;

import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

@Service
public class MedicalDepartmentServiceImpl implements MedicalDepartmentService {
    @Autowired
    private MedicalDepartmentRepository medicalDepartmentRepositoryDao;

    @Autowired
    private HospitalRepository hospitalRepositoryDao;

    @Autowired
    private DoctorRepository doctorRepositoryDao;

    @Autowired
    private LlmObjRepository llmObjRepositoryDao;

    public Optional<MedicalDepartment> getMedicalDepartment(int id) {
        return medicalDepartmentRepositoryDao.findById(id);
    }

    public void deleteMedicalDepartment(int id){
        medicalDepartmentRepositoryDao.deleteById(id);
    }

    public Set<MedicalDepartment> getAllMedicalDepartments(){
        TreeSet<MedicalDepartment> setOfMedicalDepartments = new TreeSet<>(Comparator.comparing(MedicalDepartment::getId));
        setOfMedicalDepartments.addAll(medicalDepartmentRepositoryDao.findAll());
        System.out.println(setOfMedicalDepartments);
        return setOfMedicalDepartments;
    }
    public MedicalDepartment getMedicalDepartmentById(int id){
        return medicalDepartmentRepositoryDao.findById(id).get();
    }

    public void save(MedicalDepartment medicalDepartment) {
        medicalDepartmentRepositoryDao.save(medicalDepartment);
    }

    @Override
    public boolean checkMatching(String valueFromView, String wordsForQuery) {
        return llmObjRepositoryDao.checkMatchingOfEnteredSymptomsToKeywords(valueFromView, wordsForQuery);
    }

    @Override
    public int getMedicalDepartmentIdByMedicalDepartmentName(String medicalDepartmentName) {
        return medicalDepartmentRepositoryDao.getMedicalDepartmentIdByMedicalDepartmentName(medicalDepartmentName);
    }


}
