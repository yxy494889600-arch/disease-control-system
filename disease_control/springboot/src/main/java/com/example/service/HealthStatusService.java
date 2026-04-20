package com.example.service;

import com.example.entity.HealthStatus;
import com.example.mapper.HealthStatusMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 健康状态业务层方法
 */
@Service
public class HealthStatusService {

    @Resource
    private HealthStatusMapper healthStatusMapper;

    public void add(HealthStatus healthStatus) {
        healthStatusMapper.insert(healthStatus);
    }

    public void updateById(HealthStatus healthStatus) {
        healthStatusMapper.updateById(healthStatus);
    }

    public void deleteById(Integer id) {
        healthStatusMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            healthStatusMapper.deleteById(id);
        }
    }

    public HealthStatus selectById(Integer id) {
        return healthStatusMapper.selectById(id);
    }

    public List<HealthStatus> selectAll(HealthStatus healthStatus) {
        return healthStatusMapper.selectAll(healthStatus);
    }

    public PageInfo<HealthStatus> selectPage(HealthStatus healthStatus, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<HealthStatus> list = healthStatusMapper.selectAll(healthStatus);
        return PageInfo.of(list);
    }

}
