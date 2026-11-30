package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
	@Autowired
	private ClazzMapper clazzMapper;

	@Override
	public List<Clazz> queryClassList() {
		List<Clazz> classList = clazzMapper.findAll();
		return classList;
	}

	@Override
	public Clazz selectByID(Integer id) {
		Clazz clazz = clazzMapper.selectByID(id);
		// 计算班级状态
		if (clazz != null && clazz.getBeginDate() != null && clazz.getEndDate() != null) {
			LocalDate today = LocalDate.now();
			if (today.isBefore(clazz.getBeginDate())) {
				clazz.setStatus("未开班");
			} else if (today.isAfter(clazz.getEndDate())) {
				clazz.setStatus("已结课");
			} else {
				clazz.setStatus("在读");
			}
		}
		return clazz;
	}

	@Override
	// public PageResult<Clazz> page(Integer page, Integer pageSize, String name,
	// LocalDate begin,LocalDate end) {
	public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
		// Long total=clazzMapper.count();
		// Integer start=(page-1)*pageSize;
		// List<Clazz> rows= clazzMapper.list(start,pageSize);
		// 1．定义的SQL语句结尾不能加分号;
		// 2.PageHelper仅仅能对紧跟在其后的第一个查询语句进行分页处理
		PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());

		List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);

		// 计算每个班级的状态
		LocalDate today = LocalDate.now();
		for (Clazz clazz : clazzList) {
			if (clazz.getBeginDate() != null && clazz.getEndDate() != null) {
				if (today.isBefore(clazz.getBeginDate())) {
					clazz.setStatus("未开班");
				} else if (today.isAfter(clazz.getEndDate())) {
					clazz.setStatus("已结课");
				} else {
					clazz.setStatus("在读");
				}
			}
		}

		Page<Clazz> p = (Page<Clazz>) clazzList;
		return new PageResult<Clazz>(p.getTotal(), p.getResult());
	}

	@Override
	public void insertClazz(Clazz clazz) {
		clazz.setCreateTime(LocalDateTime.now());
		clazz.setUpdateTime(LocalDateTime.now());
		clazzMapper.insert(clazz);
	}

	@Override
	public void deleteByID(Integer id) {
		clazzMapper.deleteByID(id);
	}

	@Override
	public void updateClazz(Clazz clazz) {
		clazz.setUpdateTime(LocalDateTime.now());
		clazzMapper.updateClazz(clazz);
	}
}