package com.yuban.mapper;

import com.yuban.pojo.Clazz;
import com.yuban.pojo.ClazzPage;
import com.yuban.pojo.ClazzPageResult;
import com.yuban.pojo.ClazzSelect;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {
    public List<ClazzPage> selectClazz(ClazzSelect clazzSelect);

    public void deleteClazz(Integer id);

    public void addClazz(Clazz clazz);

    public Clazz selectIdClazz(Integer id);

    public void updateClazz(Clazz clazz);

    public List<Clazz> selectAllClazz();
}
