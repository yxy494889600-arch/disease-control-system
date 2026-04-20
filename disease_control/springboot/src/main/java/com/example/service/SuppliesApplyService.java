package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.Supplies;
import com.example.entity.SuppliesApply;
import com.example.exception.CustomException;
import com.example.mapper.SuppliesApplyMapper;
import com.example.mapper.SuppliesMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 物资申请业务层方法
 */
@Service
public class SuppliesApplyService {

    @Resource
    private SuppliesApplyMapper suppliesApplyMapper;
    @Resource
    private SuppliesMapper suppliesMapper;

    public void add(SuppliesApply suppliesApply) {
        Account currentUser = TokenUtils.getCurrentUser();
        suppliesApply.setUserId(currentUser.getId());
        // 判断一下申请的物资数量是否超过了当前物资剩余的数量
        Supplies supplies = suppliesMapper.selectById(suppliesApply.getSuppliesId());
        if (supplies.getNum() < suppliesApply.getNum()) {
            throw new CustomException("-1", "您申请的物资数量已经超出剩余数量，请重新填写");
        }
        suppliesApply.setStatus("待审批");
        suppliesApply.setApplyTime(DateUtil.now());
        suppliesApplyMapper.insert(suppliesApply);
        // 更新物资的剩余数量，如果管理员审批不通过，再还原数量
        supplies.setNum(supplies.getNum() - suppliesApply.getNum());
        suppliesMapper.updateById(supplies);
    }

    public void updateById(SuppliesApply suppliesApply) {
        Account currentUser = TokenUtils.getCurrentUser();
        suppliesApply.setCheckTime(DateUtil.now());
        suppliesApply.setUsername(currentUser.getUsername());
        // 如果审批不通过，要还原物资的剩余数量
        if ("已拒绝".equals(suppliesApply.getStatus())) {
            Supplies supplies = suppliesMapper.selectById(suppliesApply.getSuppliesId());
            if (ObjectUtil.isNotEmpty(supplies)) {
                supplies.setNum(supplies.getNum() + suppliesApply.getNum());
                suppliesMapper.updateById(supplies);
            }
        }
        suppliesApplyMapper.updateById(suppliesApply);
    }

    public void deleteById(Integer id) {
        suppliesApplyMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            suppliesApplyMapper.deleteById(id);
        }
    }

    public SuppliesApply selectById(Integer id) {
        return suppliesApplyMapper.selectById(id);
    }

    public List<SuppliesApply> selectAll(SuppliesApply suppliesApply) {
        return suppliesApplyMapper.selectAll(suppliesApply);
    }

    public PageInfo<SuppliesApply> selectPage(SuppliesApply suppliesApply, Integer pageNum, Integer pageSize) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            suppliesApply.setUserId(currentUser.getId());
        }
        PageHelper.startPage(pageNum, pageSize);
        List<SuppliesApply> list = suppliesApplyMapper.selectAll(suppliesApply);
        return PageInfo.of(list);
    }

}
