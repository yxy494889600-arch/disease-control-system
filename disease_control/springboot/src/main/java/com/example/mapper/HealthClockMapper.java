package com.example.mapper;

import com.example.entity.HealthClock;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface HealthClockMapper {

    int insert(HealthClock healthClock);

    void updateById(HealthClock healthClock);

    void deleteById(Integer id);

    @Select("select * from `healthClock` where id = #{id}")
    HealthClock selectById(Integer id);

    List<HealthClock> selectAll(HealthClock healthClock);

    @Select("select * from health_clock where user_id = #{userId} and day = #{day}")
    List<HealthClock> selectByUserIdAndDay(@Param("userId") Integer userId, @Param("day") String day);
}
