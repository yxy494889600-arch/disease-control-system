package com.example.controller;

import com.example.common.Result;
import com.example.entity.SupplierType;
import com.example.service.SupplierTypeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 物资类型前端请求接口
 */
@RestController
@RequestMapping("/supplierType")
public class SupplierTypeController {

    @Resource
    private SupplierTypeService supplierTypeService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody SupplierType supplierType) {
        supplierTypeService.add(supplierType);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody SupplierType supplierType) {
        supplierTypeService.updateById(supplierType);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        supplierTypeService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        supplierTypeService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        SupplierType supplierType = supplierTypeService.selectById(id);
        return Result.success(supplierType);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(SupplierType supplierType) {
        List<SupplierType> list = supplierTypeService.selectAll(supplierType);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(SupplierType supplierType,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<SupplierType> pageInfo = supplierTypeService.selectPage(supplierType, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
