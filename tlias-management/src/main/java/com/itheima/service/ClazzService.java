package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public interface ClazzService {
	List<Clazz> queryClassList();

	Clazz selectByID(Integer id);

	PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

	void insertClazz(Clazz clazz);

	void deleteByID(Integer id);

	void updateClazz(Clazz clazz);

	// PageResult<Clazz> page(Integer page, Integer pageSize ,String name, LocalDate begin,LocalDate end);
}
