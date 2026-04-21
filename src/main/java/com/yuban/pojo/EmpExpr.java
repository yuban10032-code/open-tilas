package com.yuban.pojo;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EmpExpr {
    private Integer id;
    private LocalDate beginDate;
    private LocalDate endDate;
    private String company;
    private String job;
    private Integer empId;
}

