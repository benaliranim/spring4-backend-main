package com.arij.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.arij.entities.Collection;
import com.arij.repos.CollectionRepository;

@RestController
@RequestMapping("/api/col")
@CrossOrigin("*")
public class CollectionRESTController {
@Autowired
CollectionRepository collectionRepository;
@RequestMapping(method=RequestMethod.GET)
public List<Collection> getAllCategories()
{
return collectionRepository.findAll();
}
@RequestMapping(value="/{id}",method = RequestMethod.GET)
public Collection getCollectionById(@PathVariable("id") Long id) {
return collectionRepository.findById(id).get();
}
}