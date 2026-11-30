package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentsQueryParam;
import com.itheima.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Slf4j
@RequestMapping("/students")
public class StudentsController {
	@Autowired
	private StudentService studentService;

	@GetMapping
	public Result page(StudentsQueryParam studentsQueryParam) {
		log.info("学生分页查询{}", studentsQueryParam);
		PageResult<Student> pageResult = studentService.getpage(studentsQueryParam);
		return Result.success(pageResult);
	}

	@GetMapping("/{id}")
	public Result getInfo(@PathVariable Integer id) {
		log.info("根据ID查询学生信息：{}", id);
		Student student = studentService.getInfo(id);
		return Result.success(student);
	}

	@DeleteMapping("/{ids}")
	public Result deleteById(@PathVariable String ids) {
		log.info("批量删除学员信息：{}", ids);
		List<Integer> idList = Arrays.stream(ids.split(","))
				.map(Integer::parseInt)
				.collect(Collectors.toList());
		studentService.deleteById(idList);
		return Result.success();
	}

	@PostMapping
	public Result save(@RequestBody Student student) {
		log.info("添加学员信息：{}", student);
		studentService.save(student);
		return Result.success();
	}

	@PutMapping
	public Result updateById(@RequestBody Student student) {
		log.info("修改学员信息：{}", student);
		studentService.updateById(student);
		return Result.success();
	}

}