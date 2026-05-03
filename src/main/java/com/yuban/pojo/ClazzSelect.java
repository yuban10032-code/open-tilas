package com.yuban.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class ClazzSelect {
    private String name;
    private Date begin;
    private Date end;
    private Integer page = 1;
    private Integer pageSize = 10;
}
