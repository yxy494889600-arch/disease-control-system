package com.example.controller;

import com.example.common.Result;
import com.example.entity.HealthStatus;
import com.example.service.HealthStatusService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 健康状态前端请求接口
 */
@RestController
@RequestMapping("/healthStatus")
public class HealthStatusController {

    @Resource
    private HealthStatusService healthStatusService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody HealthStatus healthStatus) {
        healthStatusService.add(healthStatus);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody HealthStatus healthStatus) {
        healthStatusService.updateById(healthStatus);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        healthStatusService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        healthStatusService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        HealthStatus healthStatus = healthStatusService.selectById(id);
        return Result.success(healthStatus);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(HealthStatus healthStatus) {
        List<HealthStatus> list = healthStatusService.selectAll(healthStatus);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(HealthStatus healthStatus,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<HealthStatus> pageInfo = healthStatusService.selectPage(healthStatus, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
