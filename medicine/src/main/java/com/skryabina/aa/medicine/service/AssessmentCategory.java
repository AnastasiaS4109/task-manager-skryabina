package com.skryabina.aa.medicine.service.med;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Embeddable
@Getter
@Setter
@NoArgsConstructor

public class AssessmentCategory {
    private int percent;
    private String [] details;

    public AssessmentCategory(int percent, String[] details) {
        this.percent = percent;
        this.details = details;
    }
}


