package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ClazzMapper {
	List<Clazz> findAll();

	Clazz selectByID(Integer id);

	List<Clazz> list(ClazzQueryParam clazzQueryParam);

	void insert(Clazz clazz);

	@Delete("delete from clazz where id=#{id}")
	void deleteByID(Integer id);

	void updateClazz(Clazz clazz);

	// 原始方法一
	// @Select("select count(*) from clazz")
	// Long count();
	// @Select("select c.* from clazz c " +
	// "order by c.update_time desc limit #{start},#{pageSize}")
	// List<Clazz> list(Integer start, Integer pageSize);
	// 方法二，用插件底层已经帮我们完成上面两条代码了

	// @Select("select c.* from clazz c")
	// public List<Clazz> list(String name, LocalDate begin,LocalDate end);

}
