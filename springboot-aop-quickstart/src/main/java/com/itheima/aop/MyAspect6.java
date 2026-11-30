package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Component
@Aspect
/**
 * JoinPoint 与 ProceedingJoinPoint 使用说明：
 * 
 * 在Spring中用 JoinPoint 抽象了连接点，用它可以获得方法执行时的相关信息，
 * 如目标类名、方法名、方法参数等。
 * 
 * 1. 对于 @Around 通知，获取连接点信息只能使用 ProceedingJoinPoint
 *    - ProceedingJoinPoint 继承自 JoinPoint
 *    - 提供了 proceed() 方法来执行目标方法
 * 
 * 2. 对于其它四种通知（@Before、@After、@AfterReturning、@AfterThrowing），
 *    获取连接点信息只能使用 JoinPoint
 *    - JoinPoint 是 ProceedingJoinPoint 的父类型
 *    - 不能调用 proceed() 方法
 */
public class MyAspect6 {
    @Before("execution(* com.itheima.service.*.*(..))")
    public void before(JoinPoint joinPoint){
        log.info("before ....");

        //1. 获取目标对象
        Object target = joinPoint.getTarget();
        log.info("获取目标对象：{}", target);

        //2. 获取目标类
        String className = joinPoint.getTarget().getClass().getName();
        log.info("获取目标类：{}", className);

        //3. 获取目标方法
        String methodName = joinPoint.getSignature().getName();
        log.info("获取目标方法：{}" , methodName);

        //4. 获取目标方法参数
        Object[] args = joinPoint.getArgs();
        log.info("获取目标方法参数：{}", Arrays.toString(args));
    }

    @Around("execution(* com.itheima.service.*.*(..))")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        log.info("around ... before ....");


        Object result = pjp.proceed();
        log.info("around ... after ....");
        return result;
    }
}
