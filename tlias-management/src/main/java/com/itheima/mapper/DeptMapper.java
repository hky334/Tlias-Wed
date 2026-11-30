package com.itheima.mapper;

import com.itheima.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    public List<Dept> findAll();


    @Delete("delete from dept where id=#{id}")
    void delete(Integer id);

    @Insert("insert into dept(id, name, create_time, update_time) VALUES(#{id},#{name},#{createTime},#{updateTime}) ")
    void insert(Dept dept);

    void update(Dept dept);

    // @Select("select d.id, name, create_time, update_time from dept d where id=#{id}")
    // Dept getIn(Integer id);
    // @Param让你写的 SQL 语句里的 #{名字}，能准确找到方法里对应的那个参数。

    @Select("select id, name, create_time as createTime, update_time as updateTime from dept where id=#{id}")
    Dept getIn(@Param("id") Integer id);
}
