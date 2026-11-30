package com.itheima.aop;

import com.alibaba.fastjson2.JSON;
import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Component
@Aspect
public class OperateLogAspect {

  @Autowired
  private HttpServletRequest request;

  @Autowired
  private OperateLogMapper operateLogMapper;

  @Around("@annotation(com.itheima.anno.Log)")
  public Object logOperation(ProceedingJoinPoint joinPoint) throws Throwable {
    long startTime = System.currentTimeMillis();

    // 执行目标方法
    Object result = joinPoint.proceed();

    // 计算耗时
    long endTime = System.currentTimeMillis();
    long costTime = endTime - startTime;

    // 构建日志实体
    OperateLog logo = new OperateLog();
    logo.setOperateEmpId(getCurrentUserId());
    logo.setOperateTime(LocalDateTime.now());
    logo.setClassName(joinPoint.getTarget().getClass().getName());
    logo.setMethodName(joinPoint.getSignature().getName());
    logo.setMethodParams(Arrays.toString(joinPoint.getArgs()));
    logo.setReturnValue(result != null ? JSON.toJSONString(result) : "void");
    logo.setCostTime((int) costTime);


    log.info("记录操作日记:{}",logo);
    // 保存日志
    operateLogMapper.insert(logo);

    return result;
  }

  private Integer getCurrentUserId() {
    String token = request.getHeader("token");
    Claims claims = JwtUtils.parseJwt(token);
    return (Integer) claims.get("id");
  }
}
