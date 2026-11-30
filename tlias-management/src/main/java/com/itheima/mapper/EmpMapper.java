package com.itheima.mapper;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpExpr;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
	//分页方法一
// @Select("select e.*,d.name  deptName from emp e left join dept d on e.dept_id=d.id order by e.update_time desc limit #{start},#{pageSize}")
// 	public List<Emp> list(Integer start, Integer pageSize);
//
//
// @Select("select count(*) from emp e left join dept d on d.id = e.dept_id")
// 	public long count();
	//分页方法二
	// @Select("select e.*,d.name  deptName from emp e left join dept d on e.dept_id=d.id order by e.update_time desc ")
	// public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

	public List<Emp> list(EmpQueryParam empQueryParam);

	@Options(useGeneratedKeys = true, keyProperty = "id")//这是新增员工，返回他的id来关联经历
	@Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
			"values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
	void save(Emp emp);

	void deleteById(List<Integer> ids);

	Emp getInfo(Integer id);

	void updateById(Emp emp);

	List<Map<String, Object>> countEmpJobDate();

	List<Map<String, Object>> countEmpGenderData();

	@Select(" select * from emp where username =#{username}" +
			" and password = #{password}")
	Emp getUsernamePassword(Emp emp);
}

