package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Supplies;
import com.example.mapper.SuppliesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 物资信息业务层方法
 */
@Service
public class SuppliesService {

    @Resource
    private SuppliesMapper suppliesMapper;

    public void add(Supplies supplies) {
        suppliesMapper.insert(supplies);
    }

    public void updateById(Supplies supplies) {
        suppliesMapper.updateById(supplies);
    }

    public void deleteById(Integer id) {
        suppliesMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            suppliesMapper.deleteById(id);
        }
    }

    public Supplies selectById(Integer id) {
        return suppliesMapper.selectById(id);
    }

    public List<Supplies> selectAll(Supplies supplies) {
        return suppliesMapper.selectAll(supplies);
    }

    public PageInfo<Supplies> selectPage(Supplies supplies, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Supplies> list = suppliesMapper.selectAll(supplies);
        return PageInfo.of(list);
    }

}
