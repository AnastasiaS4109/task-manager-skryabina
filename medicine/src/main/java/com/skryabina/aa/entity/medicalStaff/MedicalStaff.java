package skryabina.aa.task.entity.medicine.medicalStaff;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medical_staff")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Getter
@Setter
@NoArgsConstructor
public class MedicalStaff {

    public MedicalStaff(int id, int hospitalId, String surname, String name, String  middleName, int medicalDepartmentId, String position, int rating) {
        this.id = id;
        this.hospitalId = hospitalId;
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.medicalDepartmentId = medicalDepartmentId;
        this.position = position;
        this.rating = rating;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "medstaff_gen")
    @SequenceGenerator(name = "medstaff_gen", sequenceName = "medstaff_seq",allocationSize = 1)
    @Column(name = "id", nullable = false)
    private int id;
    @Column(name = "hospital_id")
    private int hospitalId;
    @Column(name = "surname")
    private String surname;
    @Column(name = "name")
    private String name;
    @Column(name = "middle_name")
    private String middleName;
    @Column(name = "medical_department_id")
    private int medicalDepartmentId;
    @Column(name = "position")
    private String position;
    @Column(name = "rating")
    private int rating;



}
