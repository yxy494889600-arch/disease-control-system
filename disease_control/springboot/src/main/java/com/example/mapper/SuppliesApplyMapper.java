package com.example.mapper;

import com.example.entity.SuppliesApply;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SuppliesApplyMapper {

    int insert(SuppliesApply suppliesApply);

    void updateById(SuppliesApply suppliesApply);

    void deleteById(Integer id);

    @Select("select * from `suppliesApply` where id = #{id}")
    SuppliesApply selectById(Integer id);

    List<SuppliesApply> selectAll(SuppliesApply suppliesApply);

}
