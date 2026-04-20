package com.example.mapper;

import com.example.entity.HealthPromotion;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface HealthPromotionMapper {

    int insert(HealthPromotion healthPromotion);

    void updateById(HealthPromotion healthPromotion);

    void deleteById(Integer id);

    @Select("select * from `health_promotion` where id = #{id}")
    HealthPromotion selectById(Integer id);

    List<HealthPromotion> selectAll(HealthPromotion healthPromotion);

}
