package skryabina.aa.task.entity;
//
//import skryabina.aa.task.validation.CheckTerm;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;

import java.util.*;

@Validated

@Entity
@Table(name = "task")

public class Task {
    public static enum CATEGORIES {MVC, HIBERNATE, POSTGRE_SQL, SPRING_BOOT, NOT_CHOSEN}

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid")
    private UUID uuid;

    @Column(name = "code")
    private String code;
    @NotNull(message = "Поле Имя должно быть заполнено")
    @Size(min = 4, max = 80, message = "Поля Имя должно содержать от 10 до 80 символов")
    private String name;
    @NotNull(message = "Поле Описание должно быть заполнено")
    @Size(min = 20, max = 200, message = "Описание должно содержать от 20 до 200 символов")
    @Column(name = "description")
    private String description;
    @Column(name = "priority")
    private String priority;
    @Column(name = "category")
    private String category = "";
    @Column(name = "status")
    private String status;
    @NotNull(message = "Поле Дата создания должно быть заполнено")
    @Column(name = "creation_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;
    @Column(name = "term")
    @NotNull(message = "Поле Срок выполнения должно быть заполнено")
//    @CheckTerm()
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date term;
    @ManyToMany(cascade = {CascadeType.PERSIST,CascadeType.DETACH, CascadeType.MERGE,CascadeType.REFRESH }, fetch=FetchType.EAGER)
    @JoinTable(name = "employee_task", joinColumns = @JoinColumn(name = "task_uuid"), inverseJoinColumns = @JoinColumn(name = "employee_id"))
    private Set<Employee> empSet;

    @Override
    public String toString() {
        return "Task{" +
                "uuid=" + uuid +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", priority='" + priority + '\'' +
                ", status='" + status + '\'' +
                ", category='" + category + '\'' +
                ", date=" + date +
                ", term=" + term +
                '}';
    }

    public Task(UUID uuid, String code, String name, String status, String priority, Date date, Date term, String description, String category) {
        this.uuid = uuid;
        this.code = code;
        this.name = name;
        this.status = status;
        this.priority = priority;
        this.date = date;
        this.term = term;
        this.description = description;
        this.category = category;
    }
    //public Task(String code, String name, String status, String priority, Date date, Date term, String description, String category) {
//        this.code = code;
//        this.name = name;
//        this.status = status;
//        this.priority = priority;
//        this.date = date;
//        this.term = term;
//        this.description = description;
//        this.category = category;
//    }
//
    public Task() {
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Date getTerm() {
        return term;
    }

    public void setTerm(Date term) {
        this.term = term;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public static ArrayList<String> getPrioritiesForDao() {
        return new ArrayList<>(List.of("Высокий", "Средний", "Низкий"));
    }

    public static ArrayList<String> getStatesForDao() {
        return new ArrayList<>(List.of("Готово", "В работе", "Ожидает"));
    }

    public static ArrayList<String> getCategoriesForDao() {
        return new ArrayList<>(List.of(CATEGORIES.MVC.name(), CATEGORIES.HIBERNATE.name(), CATEGORIES.POSTGRE_SQL.name(), CATEGORIES.SPRING_BOOT.name()));
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
    public Set<Employee> getEmpSet() {
        return empSet;
    }

    public void setEmpSet(Set<Employee> empSet) {
        this.empSet= empSet;
    }


}
