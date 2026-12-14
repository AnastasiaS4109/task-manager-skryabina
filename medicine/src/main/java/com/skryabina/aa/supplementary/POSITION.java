package com.skryabina.aa.medicine.supplementary;

import org.springframework.beans.factory.annotation.Autowired;

public enum POSITION {
    DOCTOR("Врач"), MEDICAL_SUPERVISOR("Куратор");
    private final String value;

    @Autowired
   POSITION(String value) {
        this.value = value;
    }
    public String getValue() {
        return value;
    }


}
