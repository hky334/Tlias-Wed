package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.Result;
import com.itheima.pojo.PageResult;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
	@Autowired
	private EmpService empService;

	@GetMapping
	// 方案一
	// public Result page(@RequestParam(defaultValue = "1") Integer page ,
	// @RequestParam(defaultValue = "10") Integer pageSize,
	// String name, Integer gender,
	// @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
	// @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){
	// log.info("分页查询,{},{},{},{},{},{}", page, pageSize,name,gender,begin,end);
	// PageResult<Emp> pageResult= empService.page(page,
	// pageSize,name,gender,begin,end);
	// return Result.success(pageResult);
	// }
	// 方案二
	public Result page(EmpQueryParam empQueryParam) {
		log.info("分页查询,{}", empQueryParam);
		PageResult<Emp> pageResult = empService.page(empQueryParam);
		return Result.success(pageResult);
	}

	@PostMapping
public Result insert(@RequestBody Emp emp){
	empService.save(emp);
	return Result.success();
}
// @DeleteMapping
// 	public Result deletemp(Integer[] ids){
// 	return Result.success();
// }
@DeleteMapping
public Result deletemp(@RequestParam List<Integer> ids){
	empService.deletemp(ids);
	return Result.success();
}

	@GetMapping("/{id}")
	public Result getInfo(@PathVariable Integer id) {
		log.info("根据ID查询员工信息：{}", id);
		Emp emp = empService.getInfo(id);
		return Result.success(emp);
	}

	@PutMapping()
	public Result updatemp(@RequestBody Emp emp){
	empService.updatemp(emp);
	return Result.success();
}

}