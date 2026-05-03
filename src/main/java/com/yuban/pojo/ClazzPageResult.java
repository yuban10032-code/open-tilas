package com.yuban.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClazzPageResult<Y> {
    private Long total;
    private List<Y> rows;
}
