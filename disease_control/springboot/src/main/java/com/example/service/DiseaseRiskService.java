package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.entity.DiseaseRisk;
import com.example.exception.CustomException;
import com.example.mapper.DiseaseRiskMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * 风险上报业务层方法
 */
@Service
public class DiseaseRiskService {

    @Resource
    private DiseaseRiskMapper diseaseRiskMapper;

    public void add(DiseaseRisk diseaseRisk) throws ParseException {
        Account currentUser = TokenUtils.getCurrentUser();
        diseaseRisk.setUserId(currentUser.getId());
        diseaseRisk.setTime(DateUtil.now());
        diseaseRisk.setStatus("待处理");
        diseaseRiskMapper.insert(diseaseRisk);
    }

    public void updateById(DiseaseRisk diseaseRisk) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.ADMIN.name().equals(currentUser.getRole())) {
            diseaseRisk.setCheckName(currentUser.getUsername());
            diseaseRisk.setCheckTime(DateUtil.now());
        }
        diseaseRiskMapper.updateById(diseaseRisk);
    }

    public void deleteById(Integer id) {
        diseaseRiskMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            diseaseRiskMapper.deleteById(id);
        }
    }

    public DiseaseRisk selectById(Integer id) {
        return diseaseRiskMapper.selectById(id);
    }

    public List<DiseaseRisk> selectAll(DiseaseRisk diseaseRisk) {
        return diseaseRiskMapper.selectAll(diseaseRisk);
    }

    public PageInfo<DiseaseRisk> selectPage(DiseaseRisk diseaseRisk, Integer pageNum, Integer pageSize) {
        Account currentUser = TokenUtils.getCurrentUser();
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            diseaseRisk.setUserId(currentUser.getId());
        }
        PageHelper.startPage(pageNum, pageSize);
        List<DiseaseRisk> list = diseaseRiskMapper.selectAll(diseaseRisk);
        return PageInfo.of(list);
    }

}
