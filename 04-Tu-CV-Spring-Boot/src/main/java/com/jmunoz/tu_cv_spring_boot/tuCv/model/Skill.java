package com.jmunoz.tu_cv_spring_boot.tuCv.model;

import lombok.Data;

@Data
public class Skill {
    private String name;
    private String level;   // Optional: could be "Basic", "intermediate", "Advanced" or a percentage
}
