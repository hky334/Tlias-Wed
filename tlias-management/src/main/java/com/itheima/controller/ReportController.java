package com.itheima.controller;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.JobOption;
import com.itheima.pojo.Result;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
	@Autowired
	private ReportService reportService;
	@GetMapping("/empJobData")
	public Result JobOptioncount(){
		JobOption jobOption=reportService.CountDate();
		log.info("职位统计图");
		return Result.success(jobOption);
	}

	@GetMapping("/empGenderData")
	public Result getEmpGenderData(){
		log.info("统计员工性别人数");
		List<Map<String,Object>> map= reportService.getEmpGenderData();
		return Result.success(map);
	}
	@GetMapping("/studentDegreeData")
	public Result getDegree(){
		log.info("统计学生学历");
		List<Map<String,Object>> map=reportService.getDegreeData();
		return Result.success(map);
	}

	@GetMapping("/studentCountData")
	public Result getStudentCountData(){
		log.info("统计班级人数");
		ClazzCountOption clazzCountOption = reportService.getStudentCountData();
		return Result.success(clazzCountOption);
	}


}