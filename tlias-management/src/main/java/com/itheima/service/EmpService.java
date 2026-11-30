package com.itheima.service;

import com.itheima.pojo.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface EmpService {
	// 方案一PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin,LocalDate end);
	PageResult<Emp> page(EmpQueryParam empQueryParam);

	void save(Emp emp);

	void deletemp(List<Integer> ids);

	Emp getInfo(Integer id);

	void updatemp(Emp emp);

	loginInfo login(Emp emp);
}
