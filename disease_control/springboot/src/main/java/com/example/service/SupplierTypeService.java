package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.SupplierType;
import com.example.mapper.SupplierTypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 物资类型业务层方法
 */
@Service
public class SupplierTypeService {

    @Resource
    private SupplierTypeMapper supplierTypeMapper;

    public void add(SupplierType supplierType) {
        supplierTypeMapper.insert(supplierType);
    }

    public void updateById(SupplierType supplierType) {
        supplierTypeMapper.updateById(supplierType);
    }

    public void deleteById(Integer id) {
        supplierTypeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            supplierTypeMapper.deleteById(id);
        }
    }

    public SupplierType selectById(Integer id) {
        return supplierTypeMapper.selectById(id);
    }

    public List<SupplierType> selectAll(SupplierType supplierType) {
        return supplierTypeMapper.selectAll(supplierType);
    }

    public PageInfo<SupplierType> selectPage(SupplierType supplierType, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<SupplierType> list = supplierTypeMapper.selectAll(supplierType);
        return PageInfo.of(list);
    }

}
