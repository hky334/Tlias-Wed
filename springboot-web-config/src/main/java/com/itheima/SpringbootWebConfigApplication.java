package com.itheima;

import com.example.EnableHeaderConfig;
import com.example.HeaderConfig;
import com.example.MyImportSelector;
import com.example.TokenParser;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;


@SpringBootApplication
// @ComponentScan({"com.itheima","com.example"})方案一
// @Import(TokenParser.class)方案二导入一个类
// @Import(HeaderConfig.class)方案三导入配置类
// @Import(MyImportSelector.class)
@EnableHeaderConfig
public class SpringbootWebConfigApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootWebConfigApplication.class, args);
    }

}
