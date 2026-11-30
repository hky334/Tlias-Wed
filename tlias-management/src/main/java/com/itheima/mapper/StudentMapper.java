package com.itheima.mapper;

import com.itheima.pojo.Student;
import com.itheima.pojo.StudentsQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
	List<Map<String, Object>> getDegree();

	List<Map<String, Object>> getStudentCount();

	List<Student> list(StudentsQueryParam studentsQueryParam);

	Student getInfo(Integer id);

	void deleteById(List<Integer> ids);

	void save(Student student);

	void updateById(Student student);
}
