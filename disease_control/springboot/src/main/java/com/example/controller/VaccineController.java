package com.example.controller;

import com.example.common.Result;
import com.example.entity.Vaccine;
import com.example.service.VaccineService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 疫苗信息前端请求接口
 */
@RestController
@RequestMapping("/vaccine")
public class VaccineController {

    @Resource
    private VaccineService vaccineService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Vaccine vaccine) {
        vaccineService.add(vaccine);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody Vaccine vaccine) {
        vaccineService.updateById(vaccine);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        vaccineService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        vaccineService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Vaccine vaccine = vaccineService.selectById(id);
        return Result.success(vaccine);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Vaccine vaccine) {
        List<Vaccine> list = vaccineService.selectAll(vaccine);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Vaccine vaccine,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Vaccine> pageInfo = vaccineService.selectPage(vaccine, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
