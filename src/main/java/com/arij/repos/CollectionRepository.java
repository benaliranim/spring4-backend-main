package com.arij.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.arij.entities.Collection;

@RepositoryRestResource(path = "col")
@CrossOrigin("http://localhost:4200/") //pour autoriser angular


public interface CollectionRepository  extends JpaRepository<Collection, Long>{
 
	
	
	
}
