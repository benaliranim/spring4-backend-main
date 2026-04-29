package com.ranim.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.ranim.entities.TypeMeuble;
import com.ranim.repos.TypeMeubleRepository;

@RestController
@RequestMapping("/api/col")
@CrossOrigin("*")
public class TypeMeubleRESTController {
@Autowired
TypeMeubleRepository TypeMeubleRepository;
@RequestMapping(method=RequestMethod.GET)
public List<TypeMeuble> getAllCategories()
{
return TypeMeubleRepository.findAll();
}
@RequestMapping(value="/{id}",method = RequestMethod.GET)
public TypeMeuble getTypeMeubleById(@PathVariable("id") Long id) {
return TypeMeubleRepository.findById(id).get();
}
}
