package com.yuban.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Data
public class ClazzPage {
    private Integer id;
    private String name;          // 班级名称
    private String room;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginDate;  // 开课时间
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
    private Integer masterId;
    private String masterName;
    private String status;        // 状态：未开班、已开班、已结课
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updateTime;
}
