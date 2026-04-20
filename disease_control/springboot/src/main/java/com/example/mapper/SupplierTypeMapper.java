package com.example.mapper;

import com.example.entity.SupplierType;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SupplierTypeMapper {

    int insert(SupplierType supplierType);

    void updateById(SupplierType supplierType);

    void deleteById(Integer id);

    @Select("select * from `supplierType` where id = #{id}")
    SupplierType selectById(Integer id);

    List<SupplierType> selectAll(SupplierType supplierType);

}
