package com.arij.restcontrollers;

import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arij.entities.Collection;
import com.arij.entities.Vetement;
import com.arij.service.VetementService; 

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class VetementRESTControlle {
	
	@Autowired	
	VetementService vetementService;
	
	// ✅ UNE SEULE VERSION de chaque méthode
	
	@GetMapping("/all")
	public List<Vetement> getAllVetements(){
		return vetementService.getAllVetements();
	}
	
	@GetMapping("/getbyid/{id}")
	public Vetement getVetementById(@PathVariable("id") Long id) {
		return vetementService.getVetement(id);
	}
	
	@PostMapping("/addvet")
	public Vetement createVetement(@RequestBody Vetement vetement) {
		return vetementService.saveVetement(vetement);
	}
	
	@PutMapping("/updatevet")
	public Vetement updateVetement(@RequestBody Vetement vetement) {
		return vetementService.updateVetement(vetement);
	}
	
	@DeleteMapping("/delvet/{id}")
	public void deleteVetement(@PathVariable("id") Long id) {
		vetementService.deleteVetementById(id);
	}
	
	@GetMapping("/vetcol/{idCol}")
	public List<Vetement> getVetementsByColID(@PathVariable("idCol") Long idCol) {
		return vetementService.findByCollectionIdCol(idCol);
	}
	
	@GetMapping("/vetsByName/{nom}")
	public List<Vetement> getVetementsByNom(@PathVariable("nom") String nom) {
		return vetementService.findByNomVetementContains(nom);
	}
	 
	@PutMapping("/updatecol")
	public Collection updateCollection(@RequestBody Collection collection) {
		return vetementService.updateCollection(collection);
	}

	@PostMapping("/addcol")
	public Collection addCollection(@RequestBody Collection collection) {
		return vetementService.saveCollection(collection);
	}
}