package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
	@Autowired
	private EmpMapper empMapper;
	@Autowired
	private EmpExprMapper empExprMapper;
	@Autowired
	private EmpLogService empLogService;
	//原始方法
// 	@Override
// 	public PageResult<Emp> page(Integer page, Integer pageSize) {//表示这个分页结果里装的是 Emp（员工）类型的对象。
// 		Long total=empMapper.count();
// 		Integer start=(page-1)*pageSize;//根据用户所要查询的页算出起始索引
// List<Emp> rows=empMapper.list(start,pageSize);
//
// 		return new PageResult<Emp>(total,rows);
//	}

	//a. PageHelper方法,SQL 语句结尾不要加分号 (;)
// b. PageHelper 只会对紧跟在其后的第一条 SQL 语句进行分页处理
	@Override
	// public PageResult<Emp> page(Integer page, Integer pageSize, String name,
	// 							Integer gender, LocalDate begin,LocalDate end) {
	// 	PageHelper.startPage(page,pageSize);
	// 	List<Emp> emplist=empMapper.list(name,gender,begin,end);
	//
	// 	Page<Emp> p=(Page<Emp>)emplist;
	// 	return new PageResult<Emp>(p.getTotal(),p.getResult());

	public PageResult<Emp> page(EmpQueryParam empQueryParam) {
		PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
		List<Emp> emplist = empMapper.list(empQueryParam);
		Page<Emp> p = (Page<Emp>) emplist;
		return new PageResult<Emp>(p.getTotal(), p.getResult());
	}
	@Transactional(rollbackFor = {Exception.class})//这个是事物避免只
// 增加员工信息而中途员工经历没增加成功，将他们视为一个整体，加到方法上具体点，
// 其中rollbackFor设置日志级别，Exception.class为出异常就报错，默认为运行时异常
	@Override
	public void save(Emp emp) {
		//1.补全基础属性
		try {
			emp.setCreateTime(LocalDateTime.now());
			emp.setUpdateTime(LocalDateTime.now());
			empMapper.save(emp);

			Integer empId = emp.getId();
			List<EmpExpr> exprList = emp.getExprList();
			if (!CollectionUtils.isEmpty(exprList)) {// 应届生可能没有经历
				exprList.forEach(empExpr -> empExpr.setEmpId(empId));
				empExprMapper.insertBatch(exprList);
			}
		}
		finally {//这里是测试事物的，不论新增员工成不成功都会新增记录，如果不给日记记录加事物的话默认是用save的事物，
			// 一旦新增员工失败则记录不会有记录回滚了，要单独给日记记录设置记录
			EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工：" + emp);
			empLogService.insertLog(empLog);
		}
	}
@Transactional(rollbackFor = {Exception.class})
	@Override
	public void deletemp(List<Integer> ids) {
		empMapper.deleteById(ids);
		empExprMapper.deleteByEmpID(ids);
	}
	@Override
	public Emp getInfo(Integer id) {
	return empMapper.getInfo(id);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public void updatemp(Emp emp) {
		//1. 根据ID修改员工的基本信息
		emp.setUpdateTime(LocalDateTime.now());
		empMapper.updateById(emp);

		//2. 根据ID修改员工的工作经历信息
		//2.1 先根据员工ID删除原有的工作经历
		empExprMapper.deleteByEmpID(Arrays.asList(emp.getId()));

		//2.2 再添加这个员工新的工作经历
		List<EmpExpr> exprList = emp.getExprList();
		if(!CollectionUtils.isEmpty(exprList)){
			exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
			empExprMapper.insertBatch(exprList);
		}
	}
	@Override
	public loginInfo login(Emp emp) {
	Emp emlogin=empMapper.getUsernamePassword(emp);
	if(emlogin !=null){
log.info("登录成功，员工信息{}",emlogin);
		Map<String,Object> claims=new HashMap<>();
		claims.put("id",emlogin.getId());
		claims.put("username", emlogin.getUsername());
		String jwt=JwtUtils.generateJwt(claims);
		loginInfo loginInfo = new loginInfo(emlogin.getName(),
				jwt,
				emlogin.getId(),
				 emlogin.getUsername()
				);
		return loginInfo;
	}
		return null;
	}
}