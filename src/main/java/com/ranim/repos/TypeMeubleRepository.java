package com.ranim.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.ranim.entities.TypeMeuble;

@RepositoryRestResource(path = "col")
@CrossOrigin("http://localhost:4200/") //pour autoriser angular


public interface TypeMeubleRepository  extends JpaRepository<TypeMeuble, Long>{




}
