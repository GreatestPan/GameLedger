package com.gameledger.gameledger;

import org.apache.ibatis.annotations.Mapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.gameledger.gameledger.mapper")
public class GameledgerApplication {

	public static void main(String[] args) {
		SpringApplication.run(GameledgerApplication.class, args);
	}

}
