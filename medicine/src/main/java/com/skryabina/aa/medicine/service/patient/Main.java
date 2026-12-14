package com.skryabina.aa.medicine.service.med.medicalStaff.patient;

import com.skryabina.aa.medicine.dao.patient.PatientRepository;
import com.skryabina.aa.medicine.entity.Hospital;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Service;
import com.skryabina.aa.medicine.dao.HospitalRepository;
import  com.skryabina.aa.medicine.dao.patient.PatientRepository;
import  com.skryabina.aa.medicine.entity.Hospital;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

@Service
public class Main {
    @Autowired
    PatientRepository patientRepository;
    public static void main(String[] args) {
//        String a="hjkh  ,   hjkhh".replaceAll(",","|");
//        String b=a.replaceAll("\\s+","&");
//        System.out.println(b);
//        LocalDate date = LocalDate.of(2026, 10, 4); // Пример даты
//        LocalDate firstDayOfWeek = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
//        LocalDate lastDayOfWeek = date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
//        System.out.println("Начало недели: " + firstDayOfWeek);
//        System.out.println("Конец недели: " + lastDayOfWeek);
        List<Hospital> set = new HospitalRepository() {
            @Override
            public List<Hospital> findAll(Sort sort) {
                return List.of();
            }

            @Override
            public Page<Hospital> findAll(Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Hospital> S save(S entity) {
                return null;
            }

            @Override
            public <S extends Hospital> List<S> saveAll(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public List<Hospital> findAll() {
                return List.of();
            }

            @Override
            public List<Hospital> findAllById(Iterable<Integer> integers) {
                return List.of();
            }

            @Override
            public long count() {
                return 0;
            }

            @Override
            public void deleteById(Integer integer) {

            }

            @Override
            public void delete(Hospital entity) {

            }

            @Override
            public void deleteAllById(Iterable<? extends Integer> integers) {

            }

            @Override
            public void deleteAll(Iterable<? extends Hospital> entities) {

            }

            @Override
            public void deleteAll() {

            }

            @Override
            public void flush() {

            }

            @Override
            public <S extends Hospital> S saveAndFlush(S entity) {
                return null;
            }

            @Override
            public <S extends Hospital> List<S> saveAllAndFlush(Iterable<S> entities) {
                return List.of();
            }

            @Override
            public void deleteAllInBatch(Iterable<Hospital> entities) {

            }

            @Override
            public void deleteAllByIdInBatch(Iterable<Integer> integers) {

            }

            @Override
            public void deleteAllInBatch() {

            }

            @Override
            public Hospital getOne(Integer integer) {
                return null;
            }

            @Override
            public Hospital getById(Integer integer) {
                return null;
            }

            @Override
            public Hospital getReferenceById(Integer integer) {
                return null;
            }

            @Override
            public <S extends Hospital> Optional<S> findOne(Example<S> example) {
                return Optional.empty();
            }

            @Override
            public <S extends Hospital> List<S> findAll(Example<S> example) {
                return List.of();
            }

            @Override
            public <S extends Hospital> List<S> findAll(Example<S> example, Sort sort) {
                return List.of();
            }

            @Override
            public <S extends Hospital> Page<S> findAll(Example<S> example, Pageable pageable) {
                return null;
            }

            @Override
            public <S extends Hospital> long count(Example<S> example) {
                return 0;
            }

            @Override
            public <S extends Hospital> boolean exists(Example<S> example) {
                return false;
            }

            @Override
            public <S extends Hospital, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
                return null;
            }

            @Override
            public Optional<Hospital> findById(Integer integer) {
                return Optional.empty();
            }

            @Override
            public boolean existsById(Integer integer) {
                return false;
            }

            @Override
            public List<Hospital> getAllHospitalsMoskva() {
                return List.of();
            }

            @Override
            public List<Hospital> getAllHospitalsStPetersburg() {
                return List.of();
            }

            @Override
            public List<Hospital> getAllHospitalsNizhnyNovgorod() {
                return List.of();
            }

            @Override
            public List<Hospital> getAllHospitalsSamara() {
                return List.of();
            }

            @Override
            public int getHospitalIdByHospitalName(String hospitalName) {
                return 0;
            }
        }.findAll();
        System.out.println(set);
    }
}

