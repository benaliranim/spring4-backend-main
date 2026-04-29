package com.ranim.service;

import java.util.List;

import com.ranim.entities.TypeMeuble;
import com.ranim.entities.Meuble;

public interface MeubleService  {
	Meuble saveMeuble(Meuble v);
	Meuble updateMeuble(Meuble v);
	void deleteMeuble(Meuble v);
	void deleteMeubleById(Long id);
	Meuble getMeuble(Long id);
	List<Meuble> getAllMeubles();
	List<Meuble> findByNomMeuble(String nom);
	List<Meuble> findByNomMeubleContains (String nom);
	List<Meuble> findByNomPrix(String nom, Double prix);
	List<Meuble> findByTypeMeuble(TypeMeuble TypeMeuble);
	List<Meuble> findByTypeMeubleIdTypeMeuble(Long id);
	List<Meuble> findByOrderByNomMeubleAsc();
	List<Meuble> trierMeublesNomsPrix ();
    TypeMeuble saveTypeMeuble(TypeMeuble TypeMeuble);
    TypeMeuble updateTypeMeuble(TypeMeuble TypeMeuble);
    void updateImagePath(Long id, String imagePath);

}
