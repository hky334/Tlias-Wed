package com.itheima.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解 - 用于标记需要记录操作日志的方法
 * 
 * @Target 指定注解可以标注的位置
 *   - ElementType.METHOD: 可以标注在方法上
 *   - ElementType.TYPE: 可以标注在类上
 *   - ElementType.FIELD: 可以标注在字段上
 * 
 * @Retention 指定注解的保留策略
 *   - RetentionPolicy.RUNTIME: 运行时保留（可以通过反射获取）
 *   - RetentionPolicy.CLASS: 编译时保留（默认）
 *   - RetentionPolicy.SOURCE: 源码中保留
 * 
 * @Documented 表示该注解会被包含在javadoc中
 */
@Target({ElementType.METHOD})//用在方法上
@Retention(RetentionPolicy.RUNTIME)//运行时生效
public @interface LogOperation {
    
    /**
     * 操作类型/描述
     * 例如："删除部门"、"添加员工"等
     */

}
