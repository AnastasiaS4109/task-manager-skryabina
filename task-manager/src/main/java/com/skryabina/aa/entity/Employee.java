package skryabina.aa.task.entity;

import jakarta.persistence.*;
import org.springframework.validation.annotation.Validated;

import java.util.Set;

@Validated
@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "middle_name")
    private String middleName;
    @Column(name = "surname")
    private String surname;
    @Column(name = "position")
    private String position;
    @Column(name = "department")
    private String department;

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    @Column(name = "department_id")
    private int departmentId;
    @ManyToMany(cascade = {CascadeType.PERSIST,CascadeType.DETACH, CascadeType.MERGE,CascadeType.REFRESH },fetch=FetchType.EAGER)
    @JoinTable(name = "employee_task", joinColumns = @JoinColumn(name = "employee_id"), inverseJoinColumns = @JoinColumn(name = "task_uuid"))
    private Set<Task> taskSet;




    @OneToOne(cascade=CascadeType.ALL)
    @JoinColumn(name = "empinformation_id")
    private EmpInformation empInformation;

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", middleName='" + middleName + '\'' +
                ", surname='" + surname + '\'' +
                ", position='" + position + '\'' +
                ", department='" + department + '\'' +
                ", departmentId=" + departmentId +
                '}';
    }

    public Employee(String name, String middleName, String surname, String department, int department_id) {
        this.name = name;
        this.middleName = middleName;
        this.surname = surname;
        this.department=department;
        this.departmentId=department_id;
    }
    public Employee() {

    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getMiddleName() {
        return middleName;
    }
    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public void setTaskSet(Set<Task> taskSet) {
        this.taskSet = taskSet;
    }
    public EmpInformation getEmpInformation() {
        return empInformation;
    }
    public Set<Task> getTaskSet() {
        return taskSet;
    }
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setEmpInformation(EmpInformation empInformation) {
        this.empInformation = empInformation;
    }

}
