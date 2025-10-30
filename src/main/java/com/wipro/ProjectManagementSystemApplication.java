package com.wipro;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class ProjectManagementSystemApplication {

	public static void main(String[] args) {

        log.info("main() starts--> ");
        SpringApplication.run(ProjectManagementSystemApplication.class, args);
        log.info("main() ends--> ");
	}

}
