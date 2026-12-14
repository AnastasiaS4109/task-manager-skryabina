package com.skryabina.aa.task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.repository.Repository;
import com.skryabina.aa.medicine.dao.HospitalRepository;
import com.skryabina.aa.medicine.dao.patient.NormalRepository;
import com.skryabina.aa.medicine.dao.patient.PatientRepository;
import com.skryabina.aa.medicine.entity.Hospital;
import com.skryabina.aa.medicine.entity.patient.Normal;
import com.skryabina.aa.medicine.entity.patient.Patient;

import java.util.List;

@SpringBootApplication
@EnableAspectJAutoProxy
@EntityScan(basePackages = "com.skryabina.aa.task")
public class SpringDataRestApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringDataRestApplication.class, args);
//        ApplicationContext context = SpringApplication.run(SpringDataRestApplication.class, args);
//        PatientRepository repo = context.getBean(PatientRepository.class); // Получаем бин
//        List<Patient> users = repo.findAll(); // Вызываем метод
//       users.forEach(n-> System.out.println(n));


    }
}
