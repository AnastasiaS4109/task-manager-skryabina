package skryabina.aa.task.entity.medicine.patient;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "patient")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Getter
@Setter
@NoArgsConstructor
@SequenceGenerator(name = "patientSeq", sequenceName = "patient_id_seq", allocationSize = 1)
@ToString
public class Patient {


    public Patient(int id, String surname, String name, String middleName, int snils, Date dateOfBirth, String address) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.snils = snils;
        this.dateOfBirth = dateOfBirth;
        this.address=address;

    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private int id;
    @Column(name = "surname")
    private String surname;
    @Column(name = "name")
    private String name;
    @Column(name = "middle_name")
    private String middleName;
    @Column(name = "snils")
    private int snils;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "date_of_birth")
    private Date dateOfBirth;
    @Column(name = "address")
    private String address;

//    @Column(name = "dtype",insertable=false, updatable=false)
//    private String dtype;


}
