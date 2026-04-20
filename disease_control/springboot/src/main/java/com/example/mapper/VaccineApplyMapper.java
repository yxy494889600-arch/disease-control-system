package com.example.mapper;

import com.example.entity.VaccineApply;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface VaccineApplyMapper {

    int insert(VaccineApply vaccineApply);

    void updateById(VaccineApply vaccineApply);

    void deleteById(Integer id);

    @Select("select * from `vaccineApply` where id = #{id}")
    VaccineApply selectById(Integer id);

    List<VaccineApply> selectAll(VaccineApply vaccineApply);

    @Select("select * from vaccine_apply where user_id = #{userId} and vaccine_id = #{vaccineId} and status != '已拒绝'")
    List<VaccineApply> selectByUserIdAndVaccineIdAndStatus(@Param("userId") Integer userId, @Param("vaccineId") Integer vaccineId);
}
