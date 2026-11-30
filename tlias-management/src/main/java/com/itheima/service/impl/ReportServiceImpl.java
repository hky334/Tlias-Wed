package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobOption;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public  class ReportServiceImpl implements ReportService {
	@Autowired
private EmpMapper empMapper;
	@Autowired
	private StudentMapper studentMapper;
	@Override
	public JobOption CountDate() {
		List<Map<String,Object>> list= empMapper.countEmpJobDate();
		List<Object> pos = list.stream().map(dataMap -> dataMap.get("pos")).toList();
		List<Object> num = list.stream().map(dataMap -> dataMap.get("num")).toList();
		return new JobOption(pos,num);
	}

	@Override
	public List<Map<String, Object>> getEmpGenderData() {
		return empMapper.countEmpGenderData();
	}

	@Override
	public List<Map<String, Object>> getDegreeData() {
		return studentMapper.getDegree();
	}

	@Override
	public ClazzCountOption getStudentCountData() {
		List<Map<String, Object>> list = studentMapper.getStudentCount();
		List<String> clazzList = list.stream().map(dataMap -> (String) dataMap.get("name")).toList();
		List<Integer> dataList = list.stream().map(dataMap -> ((Number) dataMap.get("value")).intValue()).toList();
		return new ClazzCountOption(clazzList, dataList);
	}
}