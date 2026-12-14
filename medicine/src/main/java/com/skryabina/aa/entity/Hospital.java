package skryabina.aa.task.entity.medicine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name = "hospital")
@Getter
@Setter
@ToString
public class Hospital {
    public Hospital() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "city")
    private String city;
    @Column(name = "rating")
    private int rating;

    public Hospital(int id, String name, String city, int rating) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.rating = rating;
    }
}


