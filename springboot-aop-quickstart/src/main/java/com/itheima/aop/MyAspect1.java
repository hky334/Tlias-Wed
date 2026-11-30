package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Component
// @Aspect
/*
 * @Order注解用于控制多个切面的执行顺序
 * 不同切面类中，默认按照切面类的类名字母排序：
 *   - 目标方法前的通知方法：字母排名靠前的先执行
 *   - 目标方法后的通知方法：字母排名靠前的后执行
 * 
 * 使用@Order(数字)加在切面类上来控制顺序：
 *   - 目标方法前的通知方法：数字小的先执行
 *   - 目标方法后的通知方法：数字小的后执行
 * 
 * 示例：
 *   @Order(1)的切面Before先于@Order(2)的切面Before执行
 *   @Order(2)的切面After先于@Order(1)的切面After执行
 * 注意：本类暂未使用@Order注解，如需使用可添加在@Aspect下方
 */
public class MyAspect1 {
	//定义切入点，匹配com.itheima.service.impl包下所有类的所有方法
	@Pointcut("execution(* com.itheima.service.impl.*.*(..))")
	private void pt(){}

	//前置通知 - 在目标方法执行之前运行
	//用途：参数校验、权限检查、日志记录等
	@Before("pt()")
	public void before(){
		log.info("before.........");
	}
	//环绕通知 - 在目标方法执行前后都能执行，功能最强大的通知
	//用途：性能监控、事务管理、日志记录、异常处理等
	//注意：必须调用pjp.proceed()才会执行目标方法
	@Around("pt()")
	public Object around(ProceedingJoinPoint pjp) throws Throwable {
		log.info("around.........before");
		Object result=pjp.proceed();
		log.info("around.........before");
		return result;
	}


	//后置通知 - 在目标方法执行之后运行，无论是否出现异常都会执行
	//用途：释放资源、清理工作等（类似finally块）
	@After("pt()")
	public void after(){
		log.info("after ......");
	}

	//返回后通知 - 目标方法正常执行完毕后运行，如果出现异常不会运行
	//用途：获取方法返回值、正常执行后的日志记录等
	//可以通过returning属性获取返回值：@AfterReturning(value="pt()", returning="result")
	@AfterReturning("pt()")
	public void afterReturning(){
		log.info("afterReturning ......");
	}

	//异常后通知 - 目标方法运行之后运行，只有出现异常才会运行
	//用途：异常处理、错误日志记录、异常信息获取等
	//可以通过throwing属性获取异常信息：@AfterThrowing(value="pt()", throwing="ex")
	@AfterThrowing("pt()")
	public void afterThrowing(){
		log.info("afterThrowing ......");
	}
}