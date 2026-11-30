package com.itheima.controller;

import com.itheima.anno.Log;
import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list() {
        // 1. 调用deptService
        List<Dept> deptList = deptService.queryDeptList();
        // 2. 响应数据
        log.info("查询所有部门");
        return Result.success(deptList);
    }

    @DeleteMapping
    @Log
    public Result delete(Integer id) {
        deptService.delete(id);
        log.info("删除部门{}", id);
        return Result.success();
    }

    @PostMapping
    @Log
    public Result insert(@RequestBody Dept dept) {
        deptService.insert(dept);
        log.info("增加部门{}", dept);
        return Result.success();
    }

    @PutMapping
    @Log
    public Result update(@RequestBody Dept dept) {
        deptService.update(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    // 从 URL 路径中获取参数id然后赋值给Integer id
    public Result getInfo(@PathVariable Integer id) {
        Dept dept = deptService.getInfo(id);
        return Result.success(dept);
    }

}
