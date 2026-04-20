package com.example.mapper;

import com.example.entity.Outward;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface OutwardMapper {

    int insert(Outward outward);

    void updateById(Outward outward);

    void deleteById(Integer id);

    @Select("select * from `outward` where id = #{id}")
    Outward selectById(Integer id);

    List<Outward> selectAll(Outward outward);

}
