package com.example.service;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Outward;
import com.example.exception.CustomException;
import com.example.mapper.OutwardMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 外出申请业务层方法
 */
@Service
public class OutwardService {

    @Resource
    private OutwardMapper outwardMapper;

    public void add(Outward outward) throws ParseException {
        Account currentUser = TokenUtils.getCurrentUser();
        outward.setUserId(currentUser.getId());
        outward.setTime(DateUtil.now());
        outward.setStatus("待审批");
        // 校验一下回归时间要比外出时间大，否则不合常理
        long start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(outward.getStart()).getTime();
        long end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(outward.getEnd()).getTime();
        if (start >= end) {
            throw new CustomException("-1", "回归时间必须晚于外出时间");
        }
        outwardMapper.insert(outward);
    }

    public void updateById(Outward outward) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.ADMIN.name().equals(currentUser.getRole())) {
            outward.setCheckName(currentUser.getUsername());
            outward.setCheckTime(DateUtil.now());
        }
        outwardMapper.updateById(outward);
    }

    public void deleteById(Integer id) {
        outwardMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            outwardMapper.deleteById(id);
        }
    }

    public Outward selectById(Integer id) {
        return outwardMapper.selectById(id);
    }

    public List<Outward> selectAll(Outward outward) {
        return outwardMapper.selectAll(outward);
    }

    public PageInfo<Outward> selectPage(Outward outward, Integer pageNum, Integer pageSize) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            outward.setUserId(currentUser.getId());
        }
        PageHelper.startPage(pageNum, pageSize);
        List<Outward> list = outwardMapper.selectAll(outward);
        return PageInfo.of(list);
    }

}
