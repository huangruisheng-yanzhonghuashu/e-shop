package com.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author shop
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class ShopApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(ShopApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  Shop启动成功   ლ(´ڡ`ლ)ﾞ ");
    }
}
