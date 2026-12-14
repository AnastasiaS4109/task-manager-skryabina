package skryabina.aa.task.entity.medicine;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;
import org.springframework.format.annotation.DateTimeFormat;
import skryabina.aa.task.supplementary.TimeRange;

import javax.print.attribute.standard.MediaSize;
import java.util.Date;


@Entity
@Table(name = "appointment")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private int id;
    @Column(name = "city")
    private String city;
    @Column(name = "hospital_id")
    private int hospitalId;
    @Column(name = "medical_department_id")
    private int medicalDepartmentId;
    @Column(name = "doctor_id")
    private int doctorId;
    @Column(name = "patient_id")
    private int patientId;
    @Column(name = "appointment_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private java.util.Date appointmentDate;
    @Column(name = "appointment_time")
    private String appointmentTime;

    @Column(name = "discussion_id")
    private Integer discussionId;
    @Column(name = "discussion")
    private  Integer discussion;

    public Appointment(int id, String city, int hospitalId, int medicalDepartmentId, int doctorId, Date appointmentDate, String appointmentTime, Integer discussionId, int discussion) {
        this.id = id;
        this.city = city;
        this.hospitalId = hospitalId;
        this.medicalDepartmentId = medicalDepartmentId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.discussionId = discussionId;
        this.discussion=discussion;
    }
}
