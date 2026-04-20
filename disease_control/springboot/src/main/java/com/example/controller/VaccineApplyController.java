package com.example.controller;

import com.example.common.Result;
import com.example.entity.VaccineApply;
import com.example.service.VaccineApplyService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 疫苗申请前端请求接口
 */
@RestController
@RequestMapping("/vaccineApply")
public class VaccineApplyController {

    @Resource
    private VaccineApplyService vaccineApplyService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody VaccineApply vaccineApply) {
        vaccineApplyService.add(vaccineApply);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody VaccineApply vaccineApply) {
        vaccineApplyService.updateById(vaccineApply);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        vaccineApplyService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        vaccineApplyService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        VaccineApply vaccineApply = vaccineApplyService.selectById(id);
        return Result.success(vaccineApply);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(VaccineApply vaccineApply) {
        List<VaccineApply> list = vaccineApplyService.selectAll(vaccineApply);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(VaccineApply vaccineApply,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<VaccineApply> pageInfo = vaccineApplyService.selectPage(vaccineApply, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
