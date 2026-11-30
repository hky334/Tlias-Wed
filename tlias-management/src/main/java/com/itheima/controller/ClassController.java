package com.itheima.controller;

import com.itheima.mapper.ClazzMapper;
import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.ClazzService;
import io.opentracing.tag.IntTag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClassController {
	@Autowired
	private ClazzService clazzService;

	@GetMapping("/list")
	public Result list() {
		log.info("查询班级列表");
		List<Clazz> classlist = clazzService.queryClassList();
		return Result.success(classlist);
	}

	@GetMapping("/{id}")
	public Result selectByID(@PathVariable Integer id) {
		log.info("根据id查询");
		Clazz clazz = clazzService.selectByID(id);
		return Result.success(clazz);
	}

	// @GetMapping
	// public Result selectPage(@RequestParam(defaultValue = "1") Integer page,
	// @RequestParam(defaultValue = "10") Integer pageSize, String name,
	// @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate begin,
	// @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){
	// log.info("分页查询{},{},{},{}",page,pageSize,name,begin,end);
	// PageResult<Clazz> pageResult=clazzService.page(page,pageSize,name,begin,end);
	// return Result.success(pageResult);
	// }
	@GetMapping
	public Result selectPage(ClazzQueryParam clazzQueryParam) {
		log.info("分页查询{}", clazzQueryParam);
		PageResult<Clazz> pageResult = clazzService.page(clazzQueryParam);
		return Result.success(pageResult);
	}

	@PostMapping
	public Result insertClazz(@RequestBody Clazz clazz){
log.info("添加班级");
clazzService.insertClazz(clazz);
return Result.success();
}

//已经成功
@DeleteMapping("/{id}")
	public Result deleteByID(@PathVariable Integer id){
		//这里要加@PathVariable不然删除不了 // ← 路径中有 {id}拿出来赋值给id
		clazzService.deleteByID(id);
		log.info("删除班级");
		return Result.success();
}
@PutMapping
	public Result updateClazz(@RequestBody Clazz clazz){
clazzService.updateClazz(clazz);
return Result.success();
}

}