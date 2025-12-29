package com.fitmind.dto;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class FitnessPlanDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String planName;
    private String planContent;
    private Date startDate;
    private Date endDate;
}