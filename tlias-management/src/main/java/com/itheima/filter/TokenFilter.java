package com.itheima.filter;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.logging.LogRecord;
@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;
		//1.获取到请求路径
		String requestURI = request.getRequestURI();

		//2.判断是否是登录请求包含login，登录请求不需要校验,
		if (requestURI.contains("/login")) {
			log.info("登录请求放行");
			filterChain.doFilter(request, response);
			return;
		}
		//3.获取请求头token
		String token = request.getHeader("token");
		//4.判断token是否存在不存在则说明没有登录，返回401
		if (token == null || token.isEmpty()) {
			log.info("令牌为空,响应401");
			response.setStatus(401);
			return;
		}
		//5如果token存在校验令牌，如果校验失败，返回错误信息
		try {

			JwtUtils.parseJwt(token);
		} catch (Exception e) {
			log.info("令牌违法,响应401");
			response.setStatus(401);
			return;
		}
		//6校验通过放行
		log.info("令牌合法,放行");
		filterChain.doFilter(request,response);
	}
}