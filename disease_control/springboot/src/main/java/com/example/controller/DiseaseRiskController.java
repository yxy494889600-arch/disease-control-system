package com.example.controller;

import com.example.common.Result;
import com.example.entity.DiseaseRisk;
import com.example.service.DiseaseRiskService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

/**
 * 风险上报前端请求接口
 */
@RestController
@RequestMapping("/diseaseRisk")
public class DiseaseRiskController {

    @Resource
    private DiseaseRiskService diseaseRiskService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody DiseaseRisk diseaseRisk) throws ParseException {
        diseaseRiskService.add(diseaseRisk);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody DiseaseRisk diseaseRisk) {
        diseaseRiskService.updateById(diseaseRisk);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        diseaseRiskService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        diseaseRiskService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        DiseaseRisk diseaseRisk = diseaseRiskService.selectById(id);
        return Result.success(diseaseRisk);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(DiseaseRisk diseaseRisk) {
        List<DiseaseRisk> list = diseaseRiskService.selectAll(diseaseRisk);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(DiseaseRisk diseaseRisk,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<DiseaseRisk> pageInfo = diseaseRiskService.selectPage(diseaseRisk, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
