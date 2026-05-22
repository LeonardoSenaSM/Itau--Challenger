package dev.java10x.ItauChallenge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ItauChallengeApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItauChallengeApplication.class, args);
	}

}