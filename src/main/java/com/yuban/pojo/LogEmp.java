package com.yuban.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogEmp {
    private Integer id;
    private String username;
    private String token;
    private String password;
}
