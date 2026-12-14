package skryabina.aa.task.entity.medicine.medicalStaff;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@Table(name = "doctor")
public class Doctor extends MedicalStaff{
;
    @Column(name = "special_position",nullable = false)
    private String specialPosition;

    public Doctor(int id, int hospitalId, String surname, String name, String middleName, int medicalDepartmentId, String position, int rating, String specialPosition) {
        super( id, hospitalId, surname, name, middleName, medicalDepartmentId, position, rating);
        this.specialPosition = specialPosition;
    }

    public Doctor( int id, int hospitalId, String surname, String name, String middleName, int medicalDepartmentId, String position, int rating) {
        super( id, hospitalId, surname, name, middleName, medicalDepartmentId, position, rating);
    }

}
