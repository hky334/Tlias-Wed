package com.itheima.service;

import com.itheima.pojo.Dept;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface DeptService {
    //查询所有的部门数据
    public List<Dept> queryDeptList();

	void delete(Integer id);

	void insert(Dept dept);

	void update(Dept dept);

	Dept getInfo(Integer id);
}