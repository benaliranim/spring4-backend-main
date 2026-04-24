package com.arij.service;

import java.util.List;

import com.arij.entities.Collection;
import com.arij.entities.Vetement;

public interface VetementService  {
	Vetement saveVetement(Vetement v);
	Vetement updateVetement(Vetement v);
	void deleteVetement(Vetement v);
	void deleteVetementById(Long id);
	Vetement getVetement(Long id);
	List<Vetement> getAllVetements();
	List<Vetement> findByNomVetement(String nom);
	List<Vetement> findByNomVetementContains (String nom);
	List<Vetement> findByNomPrix(String nom, Double prix);
	List<Vetement> findByCollection(Collection collection);
	List<Vetement> findByCollectionIdCol(Long id);
	List<Vetement> findByOrderByNomVetementAsc();
	List<Vetement> trierVetementsNomsPrix ();
    Collection saveCollection(Collection collection);
    Collection updateCollection(Collection collection);
    void updateImagePath(Long id, String imagePath);

}
