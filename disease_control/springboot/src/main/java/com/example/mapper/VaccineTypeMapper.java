package com.example.mapper;

import com.example.entity.VaccineType;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface VaccineTypeMapper {

    int insert(VaccineType vaccineType);

    void updateById(VaccineType vaccineType);

    void deleteById(Integer id);

    @Select("select * from `vaccineType` where id = #{id}")
    VaccineType selectById(Integer id);

    List<VaccineType> selectAll(VaccineType vaccineType);

}
