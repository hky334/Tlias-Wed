package com.itheima;

import com.example.HeaderConfig;
import com.example.HeaderParser;
import com.example.TokenParser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootWebTests {

// private TokenParser tokenParser;

	// @Test
	// public void testTokenParser(){
	// 	tokenParser.parse();
	// }
@Autowired
	private HeaderParser headerParser;

	@Test
	public void testHeaderParser(){
		headerParser.parse();
	}

}
