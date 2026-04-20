package com.example.controller;

import com.example.common.Result;
import com.example.entity.SuppliesApply;
import com.example.service.SuppliesApplyService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 物资申请前端请求接口
 */
@RestController
@RequestMapping("/suppliesApply")
public class SuppliesApplyController {

    @Resource
    private SuppliesApplyService suppliesApplyService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody SuppliesApply suppliesApply) {
        suppliesApplyService.add(suppliesApply);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody SuppliesApply suppliesApply) {
        suppliesApplyService.updateById(suppliesApply);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        suppliesApplyService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        suppliesApplyService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        SuppliesApply suppliesApply = suppliesApplyService.selectById(id);
        return Result.success(suppliesApply);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(SuppliesApply suppliesApply) {
        List<SuppliesApply> list = suppliesApplyService.selectAll(suppliesApply);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(SuppliesApply suppliesApply,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<SuppliesApply> pageInfo = suppliesApplyService.selectPage(suppliesApply, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
