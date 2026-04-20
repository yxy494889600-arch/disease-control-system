package com.example.mapper;

import com.example.entity.HealthStatus;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface HealthStatusMapper {

    int insert(HealthStatus healthStatus);

    void updateById(HealthStatus healthStatus);

    void deleteById(Integer id);

    @Select("select * from `healthStatus` where id = #{id}")
    HealthStatus selectById(Integer id);

    List<HealthStatus> selectAll(HealthStatus healthStatus);

}
