package com.example.service;

import com.example.entity.Vaccine;
import com.example.mapper.VaccineMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 疫苗信息业务层方法
 */
@Service
public class VaccineService {

    @Resource
    private VaccineMapper vaccineMapper;

    public void add(Vaccine vaccine) {
        vaccineMapper.insert(vaccine);
    }

    public void updateById(Vaccine vaccine) {
        vaccineMapper.updateById(vaccine);
    }

    public void deleteById(Integer id) {
        vaccineMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            vaccineMapper.deleteById(id);
        }
    }

    public Vaccine selectById(Integer id) {
        return vaccineMapper.selectById(id);
    }

    public List<Vaccine> selectAll(Vaccine vaccine) {
        return vaccineMapper.selectAll(vaccine);
    }

    public PageInfo<Vaccine> selectPage(Vaccine vaccine, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Vaccine> list = vaccineMapper.selectAll(vaccine);
        return PageInfo.of(list);
    }

}
