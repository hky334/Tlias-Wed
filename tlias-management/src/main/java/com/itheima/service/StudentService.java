package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentsQueryParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {

	PageResult<Student> getpage(StudentsQueryParam studentsQueryParam);

	Student getInfo(Integer id);

	void deleteById(List<Integer> ids);

	void save(Student student);

	void updateById(Student student);
}
