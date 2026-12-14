package skryabina.aa.task.entity.medicine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name = "medical_department")
@Getter
@Setter
@ToString
@NoArgsConstructor
public class MedicalDepartment {

    public MedicalDepartment(int id, String name, String service, String[] keyWords) {
        this.id = id;
        this.name = name;
        this.service = service;
        this.keywords = keyWords;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "service")
    private String service;
    @Column(name = "key_words")
    private String[] keywords;
}
