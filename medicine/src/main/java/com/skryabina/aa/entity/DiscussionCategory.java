package com.skryabina.aa.medicine.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Embeddable
@Getter
@Setter
@NoArgsConstructor

public class DiscussionCategory  {
    private int percent;
    private String [] details;

    public DiscussionCategory(int percent, String[] details) {
        this.percent = percent;
        this.details = details;
    }
}


