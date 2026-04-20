package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.VaccineAddress;
import com.example.mapper.VaccineAddressMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 疫苗接种点业务层方法
 */
@Service
public class VaccineAddressService {

    @Resource
    private VaccineAddressMapper vaccineAddressMapper;

    public void add(VaccineAddress vaccineAddress) {
        vaccineAddressMapper.insert(vaccineAddress);
    }

    public void updateById(VaccineAddress vaccineAddress) {
        vaccineAddressMapper.updateById(vaccineAddress);
    }

    public void deleteById(Integer id) {
        vaccineAddressMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            vaccineAddressMapper.deleteById(id);
        }
    }

    public VaccineAddress selectById(Integer id) {
        return vaccineAddressMapper.selectById(id);
    }

    public List<VaccineAddress> selectAll(VaccineAddress vaccineAddress) {
        return vaccineAddressMapper.selectAll(vaccineAddress);
    }

    public PageInfo<VaccineAddress> selectPage(VaccineAddress vaccineAddress, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<VaccineAddress> list = vaccineAddressMapper.selectAll(vaccineAddress);
        return PageInfo.of(list);
    }

}
