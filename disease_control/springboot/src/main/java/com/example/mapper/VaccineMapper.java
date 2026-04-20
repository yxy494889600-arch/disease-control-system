package com.example.mapper;

import com.example.entity.Vaccine;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface VaccineMapper {

    int insert(Vaccine vaccine);

    void updateById(Vaccine vaccine);

    void deleteById(Integer id);

    @Select("select * from `vaccine` where id = #{id}")
    Vaccine selectById(Integer id);

    List<Vaccine> selectAll(Vaccine vaccine);

}
