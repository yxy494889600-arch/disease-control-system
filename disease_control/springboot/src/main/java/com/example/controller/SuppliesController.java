package com.example.controller;

import com.example.common.Result;
import com.example.entity.Supplies;
import com.example.service.SuppliesService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 物资信息前端请求接口
 */
@RestController
@RequestMapping("/supplies")
public class SuppliesController {

    @Resource
    private SuppliesService suppliesService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Supplies supplies) {
        suppliesService.add(supplies);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody Supplies supplies) {
        suppliesService.updateById(supplies);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        suppliesService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        suppliesService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Supplies supplies = suppliesService.selectById(id);
        return Result.success(supplies);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Supplies supplies) {
        List<Supplies> list = suppliesService.selectAll(supplies);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Supplies supplies,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Supplies> pageInfo = suppliesService.selectPage(supplies, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
