package com.scheduledtask.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ScheduledTaskProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScheduledTaskProjectApplication.class, args);
	}

}
