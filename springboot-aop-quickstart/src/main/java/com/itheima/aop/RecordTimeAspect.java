package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

// @Aspect
@Component
@Slf4j
public class RecordTimeAspect {
//1.引入依赖，标明是个切面类
	@Around("execution(* com.itheima.service.impl.*.*(..))")//针对哪些方法
	public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
		long begin=System.currentTimeMillis();
		Object result=pjp.proceed();
		long end=System.currentTimeMillis();
		log.info("方法:{},方法执行时间: {}ms",pjp.getSignature(),end-begin);//pjp.getSignature()哪个方法名字
		return  result;
	}
}