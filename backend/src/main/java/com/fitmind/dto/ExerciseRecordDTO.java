package com.fitmind.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class ExerciseRecordDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String exerciseType;
    private Integer duration;
    private Integer calories;
    private Double distance;
    private Integer steps;
    private Double weight;
    private String note;
}