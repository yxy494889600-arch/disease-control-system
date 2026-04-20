package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.http.HtmlUtil;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.entity.HealthPromotion;
import com.example.mapper.AdminMapper;
import com.example.mapper.HealthPromotionMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 健康宣传业务层方法
 */
@Service
public class HealthPromotionService {

    @Resource
    private HealthPromotionMapper healthPromotionMapper;
    @Resource
    private AdminMapper adminMapper;

    public void add(HealthPromotion healthPromotion) {
        healthPromotion.setTime(DateUtil.now());
        Account currentUser = TokenUtils.getCurrentUser();
        healthPromotion.setUsername(currentUser.getUsername());
        healthPromotion.setNum(0);
        healthPromotionMapper.insert(healthPromotion);
    }

    public void updateById(HealthPromotion healthPromotion) {
        healthPromotionMapper.updateById(healthPromotion);
    }

    public void deleteById(Integer id) {
        healthPromotionMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            healthPromotionMapper.deleteById(id);
        }
    }

    public HealthPromotion selectById(Integer id) {
        return healthPromotionMapper.selectById(id);
    }

    public List<HealthPromotion> selectAll(HealthPromotion healthPromotion) {
        return healthPromotionMapper.selectAll(healthPromotion);
    }

    public PageInfo<HealthPromotion> selectPage(HealthPromotion healthPromotion, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<HealthPromotion> list = healthPromotionMapper.selectAll(healthPromotion);
        return PageInfo.of(list);
    }
    public PageInfo<HealthPromotion> selectUserPage(HealthPromotion healthPromotion, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<HealthPromotion> list = healthPromotionMapper.selectAll(healthPromotion);
        for (HealthPromotion promotion : list) {
            promotion.setContent(HtmlUtil.cleanHtmlTag(promotion.getContent()));
            Admin admin = adminMapper.selectByUsername(promotion.getUsername());
            promotion.setAvatar(admin.getAvatar());
        }
        return PageInfo.of(list);
    }

}
