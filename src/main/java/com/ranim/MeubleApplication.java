package com.ranim;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.ranim.entities.TypeMeuble;
import com.ranim.entities.Meuble;


@SpringBootApplication
public class MeubleApplication implements CommandLineRunner {
	@Autowired
	private RepositoryRestConfiguration repositoryRestConfiguration;

	public static void main(String[] args) {
        SpringApplication.run(MeubleApplication.class, args);
    }

	@Override
	public void run(String[] args) throws Exception {
	repositoryRestConfiguration.exposeIdsFor(Meuble.class,TypeMeuble.class);
	}



}
