package com.sahu.dto;

import java.time.OffsetDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeDTO {

    private Long empNo;
    private Double commission;
    private Integer deptNo;
    private String empName;
    private OffsetDateTime hireDate;
    private String job;
    private Long mgrId;
    private Double salary;
    private String status;
}
