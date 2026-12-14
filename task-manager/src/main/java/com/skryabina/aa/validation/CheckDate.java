package com.skryabina.aa.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;




@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = com.skryabina.aa.validation.CheckTermValidator.class)
public @interface CheckTerm {
    String message() default "Срок выполнения должен быть позже даты создания";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}