package com.example.service;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.VaccineApply;
import com.example.exception.CustomException;
import com.example.mapper.VaccineApplyMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 疫苗申请业务层方法
 */
@Service
public class VaccineApplyService {

    @Resource
    private VaccineApplyMapper vaccineApplyMapper;

    public void add(VaccineApply vaccineApply) {
        Account currentUser = TokenUtils.getCurrentUser();
        vaccineApply.setUserId(currentUser.getId());
        vaccineApply.setStatus("待审批");
        // 校验一下该用户有没有申请过该疫苗（待审批或者已通过）
        List<VaccineApply> list = vaccineApplyMapper.selectByUserIdAndVaccineIdAndStatus(currentUser.getId(), vaccineApply.getVaccineId());
        if (CollectionUtil.isNotEmpty(list)) {
            throw new CustomException("-1", "该疫苗您已申请过，请勿重复提交");
        }
        vaccineApplyMapper.insert(vaccineApply);
    }

    public void updateById(VaccineApply vaccineApply) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.ADMIN.name().equals(currentUser.getRole())) {
            vaccineApply.setApplyName(currentUser.getUsername());
            vaccineApply.setCheckTime(DateUtil.now());
        }
        vaccineApplyMapper.updateById(vaccineApply);
    }

    public void deleteById(Integer id) {
        vaccineApplyMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            vaccineApplyMapper.deleteById(id);
        }
    }

    public VaccineApply selectById(Integer id) {
        return vaccineApplyMapper.selectById(id);
    }

    public List<VaccineApply> selectAll(VaccineApply vaccineApply) {
        return vaccineApplyMapper.selectAll(vaccineApply);
    }

    public PageInfo<VaccineApply> selectPage(VaccineApply vaccineApply, Integer pageNum, Integer pageSize) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            vaccineApply.setUserId(currentUser.getId());
        }
        PageHelper.startPage(pageNum, pageSize);
        List<VaccineApply> list = vaccineApplyMapper.selectAll(vaccineApply);
        return PageInfo.of(list);
    }

}
