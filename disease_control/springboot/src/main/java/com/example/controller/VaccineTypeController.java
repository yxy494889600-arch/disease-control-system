package com.example.controller;

import com.example.common.Result;
import com.example.entity.VaccineType;
import com.example.service.VaccineTypeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 疫苗类型前端请求接口
 */
@RestController
@RequestMapping("/vaccineType")
public class VaccineTypeController {

    @Resource
    private VaccineTypeService vaccineTypeService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody VaccineType vaccineType) {
        vaccineTypeService.add(vaccineType);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody VaccineType vaccineType) {
        vaccineTypeService.updateById(vaccineType);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        vaccineTypeService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        vaccineTypeService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        VaccineType vaccineType = vaccineTypeService.selectById(id);
        return Result.success(vaccineType);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(VaccineType vaccineType) {
        List<VaccineType> list = vaccineTypeService.selectAll(vaccineType);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(VaccineType vaccineType,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<VaccineType> pageInfo = vaccineTypeService.selectPage(vaccineType, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
