package com.example.mapper;

import com.example.entity.VaccineAddress;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface VaccineAddressMapper {

    int insert(VaccineAddress vaccineAddress);

    void updateById(VaccineAddress vaccineAddress);

    void deleteById(Integer id);

    @Select("select * from `vaccineAddress` where id = #{id}")
    VaccineAddress selectById(Integer id);

    List<VaccineAddress> selectAll(VaccineAddress vaccineAddress);

}
