package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Community;
import com.example.mapper.CommunityMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 社区信息业务层方法
 */
@Service
public class CommunityService {

    @Resource
    private CommunityMapper communityMapper;

    public void add(Community community) {
        communityMapper.insert(community);
    }

    public void updateById(Community community) {
        communityMapper.updateById(community);
    }

    public void deleteById(Integer id) {
        communityMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            communityMapper.deleteById(id);
        }
    }

    public Community selectById(Integer id) {
        return communityMapper.selectById(id);
    }

    public List<Community> selectAll(Community community) {
        return communityMapper.selectAll(community);
    }

    public PageInfo<Community> selectPage(Community community, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Community> list = communityMapper.selectAll(community);
        return PageInfo.of(list);
    }

}
