package com.example.controller;

import com.example.common.Result;
import com.example.entity.HealthPromotion;
import com.example.service.HealthPromotionService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 健康宣传前端请求接口
 */
@RestController
@RequestMapping("/healthPromotion")
public class HealthPromotionController {

    @Resource
    private HealthPromotionService healthPromotionService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody HealthPromotion healthPromotion) {
        healthPromotionService.add(healthPromotion);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody HealthPromotion healthPromotion) {
        healthPromotionService.updateById(healthPromotion);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        healthPromotionService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        healthPromotionService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        HealthPromotion healthPromotion = healthPromotionService.selectById(id);
        return Result.success(healthPromotion);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(HealthPromotion healthPromotion) {
        List<HealthPromotion> list = healthPromotionService.selectAll(healthPromotion);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(HealthPromotion healthPromotion,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<HealthPromotion> pageInfo = healthPromotionService.selectPage(healthPromotion, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/selectUserPage")
    public Result selectUserPage(HealthPromotion healthPromotion,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<HealthPromotion> pageInfo = healthPromotionService.selectUserPage(healthPromotion, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
