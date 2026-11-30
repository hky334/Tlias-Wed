package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Component
// @Aspect
public class MyAspect5 {

	//前置通知 - 各种切入点表达式写法示例
	//execution表达式格式：execution(访问修饰符 返回值类型 包名.类名.方法名(参数))
	
	//1. 完整写法（包含访问修饰符、返回值、包名、类名、方法名、参数）
	//@Before("execution(public void com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
	
	//2. 省略访问修饰符（* 表示任意访问修饰符）
	//@Before("execution(* com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
	
	//3. 省略包名、类名（强烈不建议省略）
	//@Before("execution(void delete(java.lang.Integer))")
	
	//4. 省略访问修饰符，使用*匹配任意返回值
	//@Before("execution(* com.itheima.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
	
	//5. 使用*匹配任意中间包名
	//@Before("execution(* com.*.service.impl.DeptServiceImpl.delete(java.lang.Integer))")
	
	//6. 使用*匹配任意类名
	//@Before("execution(* com.itheima.service.impl.*.delete(java.lang.Integer))")
	
	//7. 使用*匹配任意方法名
	//@Before("execution(* com.itheima.service.impl.*.*(java.lang.Integer))")
	
	//8. 使用*(..)匹配任意方法（任意参数）
	//@Before("execution(* com.itheima.service.impl.*.*(..))")
	
	//9. 匹配任意返回值、任意类、任意方法
	//@Before("execution(* com.itheima.service.impl.*.del*(*)")
	
	//10. 匹配任意返回值、任意方法名、任意参数
	//@Before("execution(* com.itheima.service.impl.*.*(*))")
	
	//11. 错误的写法（包名不能省略）
	//@Before("execution(* com..service.impl.DeptServiceImpl.*(..))")
	
	//12. 错误的写法（包名层级不对）
	//@Before("execution(* com.itheima.service.*.*(..))")

	//13. 匹配多个方法 - 使用 || (OR) 连接多个切入点表达式
	//匹配list与delete方法下面用aop简化了
	// @Before("execution(* com.itheima.service.impl.DeptServiceImpl.list(..)) || " +
	// 		"execution(* com.itheima.service.impl.DeptServiceImpl.delete(..))")

	//标识方法的作用
@Before("@annotation(com.itheima.anno.LogOperation)")//要匹配带LogOperation
	public void before(){
		log.info("MyAspect5 -> before ...");
	}
}
