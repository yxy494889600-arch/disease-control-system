package com.example.mapper;

import com.example.entity.Supplies;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SuppliesMapper {

    int insert(Supplies supplies);

    void updateById(Supplies supplies);

    void deleteById(Integer id);

    @Select("select * from `supplies` where id = #{id}")
    Supplies selectById(Integer id);

    List<Supplies> selectAll(Supplies supplies);

}
