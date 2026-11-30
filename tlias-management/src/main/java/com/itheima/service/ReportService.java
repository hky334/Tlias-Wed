package com.itheima.service;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobOption;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface ReportService {
	JobOption CountDate();

	List<Map<String, Object>> getEmpGenderData();

	List<Map<String, Object>> getDegreeData();

	ClazzCountOption getStudentCountData();
}
