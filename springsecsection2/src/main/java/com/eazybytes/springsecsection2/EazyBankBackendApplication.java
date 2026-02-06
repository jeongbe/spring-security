package com.eazybytes.springsecsection2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@ComponentScan("com.eazybytes.springsecsection1.controller") 컨트롤러가 외부에 잇을 경우?? 그때 빈 주입해서 사용한다고 하는거 같음
@SpringBootApplication
public class EazyBankBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(EazyBankBackendApplication.class, args);
	}

}

