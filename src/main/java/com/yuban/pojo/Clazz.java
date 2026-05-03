package com.yuban.pojo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Clazz {
    private Integer id;
    private String name;          // 班级名称
    private String room;          // 班级教室

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate beginDate;  // 开课时间

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;    // 结课时间

    private Integer masterId;     // 班主任ID（员工ID）
    private Integer subject;      // 学科：1-java,2-前端,3-大数据,4-Python,5-Go,6-嵌入式

    // 以下两个字段是列表查询时的关联/派生字段，非数据库直接字段
    private String masterName;    // 班主任姓名
    private String status;        // 状态：未开班、已开班、已结课

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updateTime;

}

