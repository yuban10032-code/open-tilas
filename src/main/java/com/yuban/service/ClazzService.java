package com.yuban.service;


import com.yuban.pojo.Clazz;
import com.yuban.pojo.ClazzPage;
import com.yuban.pojo.ClazzPageResult;
import com.yuban.pojo.ClazzSelect;

import java.util.List;

public interface ClazzService {
    ClazzPageResult<ClazzPage> selectClazz(ClazzSelect clazzSelect);

    void deleteClazz(Integer id);

    void addClazz(Clazz clazz);

    Clazz selectIdClazz(Integer id);

    void updateClazz(Clazz clazz);

    List<Clazz> selectAllClazz();
}
