package com.example.mapper;

import com.example.entity.DiseaseRisk;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface DiseaseRiskMapper {

    int insert(DiseaseRisk diseaseRisk);

    void updateById(DiseaseRisk diseaseRisk);

    void deleteById(Integer id);

    @Select("select * from `diseaseRisk` where id = #{id}")
    DiseaseRisk selectById(Integer id);

    List<DiseaseRisk> selectAll(DiseaseRisk diseaseRisk);

}
