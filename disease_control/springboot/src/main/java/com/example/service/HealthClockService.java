package com.example.service;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.HealthClock;
import com.example.exception.CustomException;
import com.example.mapper.HealthClockMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 健康打卡业务层方法
 */
@Service
public class HealthClockService {

    @Resource
    private HealthClockMapper healthClockMapper;

    public void add(HealthClock healthClock) {
        Account currentUser = TokenUtils.getCurrentUser();
        healthClock.setUserId(currentUser.getId());
        healthClock.setTime(DateUtil.now());
        healthClock.setDay(DateUtil.today());
        // 确认下该用户今天有没有打过卡
        List<HealthClock> list = healthClockMapper.selectByUserIdAndDay(currentUser.getId(), healthClock.getDay());
        if (CollectionUtil.isNotEmpty(list)) {
            throw new CustomException("-1", "您今天已经打过卡了");
        }
        healthClockMapper.insert(healthClock);
    }

    public void updateById(HealthClock healthClock) {
        healthClockMapper.updateById(healthClock);
    }

    public void deleteById(Integer id) {
        healthClockMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            healthClockMapper.deleteById(id);
        }
    }

    public HealthClock selectById(Integer id) {
        return healthClockMapper.selectById(id);
    }

    public List<HealthClock> selectAll(HealthClock healthClock) {
        return healthClockMapper.selectAll(healthClock);
    }

    public PageInfo<HealthClock> selectPage(HealthClock healthClock, Integer pageNum, Integer pageSize) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            healthClock.setUserId(currentUser.getId());
        }
        PageHelper.startPage(pageNum, pageSize);
        List<HealthClock> list = healthClockMapper.selectAll(healthClock);
        return PageInfo.of(list);
    }

}
