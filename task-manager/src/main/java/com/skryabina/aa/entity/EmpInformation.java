package skryabina.aa.task.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;

import java.sql.Date;

@Validated
@Entity
@Table(name = "empinformation")
public class EmpInformation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "date_of_birth")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOfBirth;
    @Column(name = "citizenship")
    private String citizenship;
    @Column(name = "address")
    private String address;
    @Column(name = "salary")
    private int salary;


    @OneToOne(cascade= CascadeType.ALL, mappedBy="empInformation")
    private Employee employee;

    @Override
    public String toString() {
        return "EmpInformation{" +
                "id=" + id +
                ", dateOfBirth=" + dateOfBirth +
                ", citizenship='" + citizenship + '\'' +
                ", address='" + address + '\'' +
                ", salary=" + salary +
                ", employee=" + employee +
                '}';
    }

    public EmpInformation(){}
    public EmpInformation(int id, Date dateOfBirth, String citizenship, String address, int salary) {
        this.id = id;
        this.dateOfBirth = dateOfBirth;
        this.citizenship = citizenship;
        this.address = address;
        this.salary = salary;
    }

    public EmpInformation(Date dateOfBirth, String citizenship, String address) {
        this.dateOfBirth = dateOfBirth;
        this.citizenship = citizenship;
        this.address = address;
    }

    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public Date getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    public String getCitizenship() {
        return citizenship;
    }
    public void setCitizenship(String citizenship) {
        this.citizenship = citizenship;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

}
