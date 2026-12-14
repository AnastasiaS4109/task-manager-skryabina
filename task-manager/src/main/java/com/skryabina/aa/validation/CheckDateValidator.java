package com.skryabina.aa.validation;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class CheckTermValidator implements ConstraintValidator<com.skryabina.aa.validation.CheckTerm, Date> {

    private String startDate;

    @Override
    public void initialize(com.skryabina.aa.validation.CheckTerm checkTerm) {
    }

    @Override
    public boolean isValid(Date enteredValue, ConstraintValidatorContext constraintValidatorContext) {
        System.out.println("ENTeRED_VALUE" + enteredValue);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            LocalDate localDate = new java.util.Date().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String formattedDate = localDate.format(formatter);
            System.out.println("AFTER:::::");
            System.out.println("enteredValue:::"+enteredValue);
            System.out.println("today::::"+sdf.parse(formattedDate));
            System.out.println(enteredValue.after(sdf.parse(formattedDate)));
            return enteredValue.after(sdf.parse(formattedDate));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }


    public boolean isValid(String enteredValue, ConstraintValidatorContext constraintValidatorContext) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date enteredDate;
        try {
            enteredDate=sdf.parse(enteredValue);
            return enteredDate.after(sdf.parse(startDate));
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }
}
