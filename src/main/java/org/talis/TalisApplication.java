package org.talis;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TalisApplication {

    public static void main(String[] args) {
        SpringApplication.run(TalisApplication.class, args);
    }

}
