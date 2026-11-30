package com.itheima.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
@Slf4j
//@WebFilter(urlPatterns = "/*")//用来过滤请求，可以指拦截GEt,或则Post
public class DemoFilter implements Filter {

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		log.info("int初始化方法资源加载");
	}

	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
log.info("拦截到了请求");
//放行
filterChain.doFilter(servletRequest,servletResponse);
	}

	@Override
	public void destroy() {
		log.info("destroy销毁方法");
	}
}