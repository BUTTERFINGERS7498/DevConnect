package com.devconnect.DevConnect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class DevConnectApplication {

	public static void main(String[] args) {
		// Windows reports the legacy id Asia/Calcutta. PostgreSQL 16 rejects it at connect time.
		if ("Asia/Calcutta".equals(TimeZone.getDefault().getID())) {
			TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		}
		SpringApplication.run(DevConnectApplication.class, args);
	}

}
