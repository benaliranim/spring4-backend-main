package com.ranim.restcontrollers;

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

import com.ranim.entities.TypeMeuble;
import com.ranim.entities.Meuble;
import com.ranim.service.MeubleService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class MeubleRESTController {

	@Autowired
	MeubleService MeubleService;

	// ✅ UNE SEULE VERSION de chaque méthode

	@GetMapping("/all")
	public List<Meuble> getAllMeubles(){
		return MeubleService.getAllMeubles();
	}

	@GetMapping("/getbyid/{id}")
	public Meuble getMeubleById(@PathVariable("id") Long id) {
		return MeubleService.getMeuble(id);
	}

	@PostMapping("/addmeuble")
	public Meuble createMeuble(@RequestBody Meuble Meuble) {
		return MeubleService.saveMeuble(Meuble);
	}

	@PutMapping("/updatemeuble")
	public Meuble updateMeuble(@RequestBody Meuble Meuble) {
		return MeubleService.updateMeuble(Meuble);
	}

	@DeleteMapping("/delmeuble/{id}")
	public void deleteMeuble(@PathVariable("id") Long id) {
		MeubleService.deleteMeubleById(id);
	}

	@GetMapping("/meubletype/{idTypeMeuble}")
	public List<Meuble> getMeublesByColID(@PathVariable("idTypeMeuble") Long idTypeMeuble) {
		return MeubleService.findByTypeMeubleIdTypeMeuble(idTypeMeuble);
	}

	@GetMapping("/meublesByName/{nom}")
	public List<Meuble> getMeublesByNom(@PathVariable("nom") String nom) {
		return MeubleService.findByNomMeubleContains(nom);
	}

	@PutMapping("/updatecol")
	public TypeMeuble updateTypeMeuble(@RequestBody TypeMeuble TypeMeuble) {
		return MeubleService.updateTypeMeuble(TypeMeuble);
	}

	@PostMapping("/addcol")
	public TypeMeuble addTypeMeuble(@RequestBody TypeMeuble TypeMeuble) {
		return MeubleService.saveTypeMeuble(TypeMeuble);
	}
}
