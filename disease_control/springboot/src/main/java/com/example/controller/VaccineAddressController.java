package com.example.controller;

import com.example.common.Result;
import com.example.entity.VaccineAddress;
import com.example.service.VaccineAddressService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 疫苗接种点前端请求接口
 */
@RestController
@RequestMapping("/vaccineAddress")
public class VaccineAddressController {

    @Resource
    private VaccineAddressService vaccineAddressService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody VaccineAddress vaccineAddress) {
        vaccineAddressService.add(vaccineAddress);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody VaccineAddress vaccineAddress) {
        vaccineAddressService.updateById(vaccineAddress);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        vaccineAddressService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        vaccineAddressService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        VaccineAddress vaccineAddress = vaccineAddressService.selectById(id);
        return Result.success(vaccineAddress);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(VaccineAddress vaccineAddress) {
        List<VaccineAddress> list = vaccineAddressService.selectAll(vaccineAddress);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(VaccineAddress vaccineAddress,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<VaccineAddress> pageInfo = vaccineAddressService.selectPage(vaccineAddress, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
