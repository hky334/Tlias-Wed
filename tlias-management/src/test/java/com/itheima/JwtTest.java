package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.HashMap;
public class JwtTest {
	@Test
	public void testGenerateJwt(){
		HashMap<String, Object> dataMap = new HashMap<>();
		String jwt= Jwts.builder()
				.signWith(SignatureAlgorithm.HS256, "aGt5")//指定指令
				.addClaims(dataMap)//添加自定义信息
				.setExpiration(new Date(System.currentTimeMillis()+3600 *1000))
				.compact();
		System.out.println(jwt);
	}
	@Test
	public void testParseJwt(){
		String token="eyJhbGciOiJIUzI1NiJ9.eyJleHAiOjE3Nzg5MDc4ODZ9.sFpAGvtHv8mBhs_7QWJKwefH8Y4UQGCUcPObhVlHbhw";
		Claims c = Jwts.parser()
				.setSigningKey("aGt5")
				.parseClaimsJws(token)//解析令牌
				.getBody();
		System.out.println(c);
	}
}