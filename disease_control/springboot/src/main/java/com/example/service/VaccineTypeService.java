package com.example.service;

import com.example.entity.VaccineType;
import com.example.mapper.VaccineTypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 疫苗类型业务层方法
 */
@Service
public class VaccineTypeService {

    @Resource
    private VaccineTypeMapper vaccineTypeMapper;

    public void add(VaccineType vaccineType) {
        vaccineTypeMapper.insert(vaccineType);
    }

    public void updateById(VaccineType vaccineType) {
        vaccineTypeMapper.updateById(vaccineType);
    }

    public void deleteById(Integer id) {
        vaccineTypeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            vaccineTypeMapper.deleteById(id);
        }
    }

    public VaccineType selectById(Integer id) {
        return vaccineTypeMapper.selectById(id);
    }

    public List<VaccineType> selectAll(VaccineType vaccineType) {
        return vaccineTypeMapper.selectAll(vaccineType);
    }

    public PageInfo<VaccineType> selectPage(VaccineType vaccineType, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<VaccineType> list = vaccineTypeMapper.selectAll(vaccineType);
        return PageInfo.of(list);
    }

}
