package com.example.controller;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.example.common.Result;
import com.example.entity.*;
import com.example.service.*;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/statistics")
public class DashboardController {

    @Resource
    private SupplierTypeService supplierTypeService;
    @Resource
    private SuppliesService suppliesService;
    @Resource
    private VaccineTypeService vaccineTypeService;
    @Resource
    private HealthClockService healthClockService;
    @Resource
    private CommunityService communityService;
    @Resource
    private UserService userService;
    @Resource
    private SuppliesApplyService suppliesApplyService;
    @Resource
    private VaccineService vaccineService;
    @Resource
    private VaccineApplyService vaccineApplyService;

    @GetMapping("/base")
    public Result base() {
        Map<String, Integer> map = new HashMap<>();

        List<SupplierType> supplies = supplierTypeService.selectAll(new SupplierType());
        List<VaccineType> vaccineTypes = vaccineTypeService.selectAll(new VaccineType());
        List<Community> communities = communityService.selectAll(new Community());
        List<User> users = userService.selectAll(new User());

        HealthClock healthClock = new HealthClock();
        healthClock.setDay(DateUtil.today());
        List<HealthClock> healthClocks = healthClockService.selectAll(healthClock);

        map.put("suppliesType", supplies.size());
        map.put("vaccineType", vaccineTypes.size());
        map.put("clock", healthClocks.size());
        map.put("community", communities.size());
        map.put("user", users.size());
        return Result.success(map);
    }

    @GetMapping("/line")
    public Result line() {
        Map<String, Object> map = new HashMap<>();

        Date today = new Date();
        DateTime start = DateUtil.offsetDay(today, -7);
        List<String> xList = DateUtil.rangeToList(start, today, DateField.DAY_OF_YEAR).stream().map(DateUtil::formatDate).toList();

        List<SuppliesApply> suppliesApplies = suppliesApplyService.selectAll(new SuppliesApply());
        List<SuppliesApply> collect = suppliesApplies.stream().filter(x -> !"待审批".equals(x.getStatus()) && !"已拒绝".equals(x.getStatus())).collect(Collectors.toList());
        List<Integer> yList = new ArrayList<>();
        for (String time : xList) {
            List<SuppliesApply> list = collect.stream().filter(x -> ObjectUtil.isNotEmpty(x.getCheckTime()) && x.getCheckTime().contains(time)).toList();
            yList.add(list.size());
        }

        map.put("xAxis", xList);
        map.put("yAxis", yList);
        return Result.success(map);
    }

    @GetMapping("/bar")
    public Result bar() {
        Map<String, Object> map = new HashMap<>();

        List<Vaccine> vaccines = vaccineService.selectAll(new Vaccine());
        List<String> xList = vaccines.stream().map(Vaccine::getName).collect(Collectors.toList());

        List<VaccineApply> vaccineApplies = vaccineApplyService.selectAll(new VaccineApply());
        List<Integer> yList = new ArrayList<>();
        for (String name : xList) {
            List<VaccineApply> list = vaccineApplies.stream().filter(x -> ObjectUtil.isNotEmpty(x.getVaccineName()) && x.getVaccineName().equals(name)).toList();
            yList.add(list.size());
        }

        map.put("xAxis", xList);
        map.put("yAxis", yList);
        return Result.success(map);
    }

    @GetMapping("/pie")
    public Result pie() {
        List<Map<String, Object>> list = new ArrayList<>();

        List<SupplierType> supplierTypes = supplierTypeService.selectAll(new SupplierType());
        List<Supplies> supplies = suppliesService.selectAll(new Supplies());

        for (SupplierType type : supplierTypes) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", type.getName());
            map.put("value", supplies.stream().filter(x -> x.getTypeId().equals(type.getId())).count());
            list.add(map);
        }

        return Result.success(list);
    }
}
