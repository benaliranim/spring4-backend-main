package com.arij;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import com.arij.entities.Collection;
import com.arij.entities.Vetement;


@SpringBootApplication
public class VetementApplication implements CommandLineRunner {
	@Autowired
	private RepositoryRestConfiguration repositoryRestConfiguration;
    
	public static void main(String[] args) {
        SpringApplication.run(VetementApplication.class, args);
    }
	
	@Override
	public void run(String[] args) throws Exception {
	repositoryRestConfiguration.exposeIdsFor(Vetement.class,Collection.class);
	}
	

	
}