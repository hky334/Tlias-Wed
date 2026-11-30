package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.Emp;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentsQueryParam;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	private StudentMapper studentMapper;

	@Override
	public PageResult<Student> getpage(StudentsQueryParam studentsQueryParam) {
		PageHelper.startPage(studentsQueryParam.getPage(), studentsQueryParam.getPageSize());
		List<Student> studentslist = studentMapper.list(studentsQueryParam);
		Page<Student> p = (Page<Student>) studentslist;
		return new PageResult<Student>(p.getTotal(), p.getResult());
	}

	@Override
	public Student getInfo(Integer id) {
		return studentMapper.getInfo(id);
	}

	@Override
	public void deleteById(List<Integer> ids) {
		studentMapper.deleteById(ids);
	}

	@Override
	public void save(Student student) {
		student.setCreateTime(LocalDateTime.now());
		student.setUpdateTime(LocalDateTime.now());
		studentMapper.save(student);
	}

	@Override
	public void updateById(Student student) {
		student.setUpdateTime(LocalDateTime.now());
		studentMapper.updateById(student);
	}
}