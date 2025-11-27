package com.arij.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

import com.arij.repos.CollectionRepository;
import com.arij.repos.vetementRepository;
import com.arij.entities.Collection;
import com.arij.entities.Vetement;
@Service
public class VetementServiceImpl implements VetementService{
	
	@Autowired
	vetementRepository vetementRepository;
	
	@Autowired
    CollectionRepository collectionRepository;
	
	@Override
	public Vetement saveVetement(Vetement v) {
		 v.setIdVetement(null);
		return vetementRepository.save(v);
	}
	@Override
	public Vetement updateVetement(Vetement v) {
		 if (v.getIdVetement() == null) {
		        throw new RuntimeException("ID requis pour la mise à jour");
		    }
		return vetementRepository.save(v);
	}
	@Override
	public void deleteVetement(Vetement v) {
		vetementRepository.delete(v);
	}
	 @Override
	public void deleteVetementById(Long id) {
		 vetementRepository.deleteById(id);
	}
	@Override
	public Vetement getVetement(Long id) {
		return vetementRepository.findById(id).get();
	}
	@Override
	public List<Vetement> getAllVetements() {
		return vetementRepository.findAll();
	}
	@Override
	public List<Vetement> findByNomVetement(String nom){
		return vetementRepository.findByNomVetement(nom);
	}
	@Override
	public List<Vetement> findByNomVetementContains (String nom){
		return vetementRepository.findByNomVetementContains(nom);


	}
	@Override
	public List<Vetement> findByNomPrix(String nom, Double prix){
		return vetementRepository.findByNomPrix(nom,prix);
	}
	@Override
	public List<Vetement> findByCollection(Collection collection){
		return vetementRepository.findByCollection(collection);
	}
	@Override
	public List<Vetement> findByCollectionIdCol(Long id){
		return vetementRepository.findByCollectionIdCol(id);
	}
	@Override
	public List<Vetement> findByOrderByNomVetementAsc(){
		return vetementRepository.findByOrderByNomVetementAsc();

	}
	@Override
	public List<Vetement> trierVetementsNomsPrix (){
		return vetementRepository.trierVetementsNomsPrix();

		
	}
	 @Override
	    public Collection saveCollection(Collection collection) {
	        return collectionRepository.save(collection);
	    }
	    
	    @Override
	    public Collection updateCollection(Collection collection) {
	        return collectionRepository.save(collection);
	    }
}
