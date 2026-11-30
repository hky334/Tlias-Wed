package com.itheima.controller;

import com.itheima.pojo.Emp;
import com.itheima.pojo.Result;
import com.itheima.pojo.loginInfo;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController

public class LoginController {
@Autowired
	private EmpService empService;
@PostMapping("login")
	public Result login(@RequestBody Emp emp){
	loginInfo loginInfo=empService.login(emp);
	log.info("员工登录");
	if(loginInfo !=null){
		return Result.success(loginInfo);
	}
	else {
		return Result.error("错误");
	}
}
}