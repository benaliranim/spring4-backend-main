package com.ranim.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ranim.entities.TypeMeuble;
import com.ranim.entities.Meuble;

import jakarta.transaction.Transactional;

@RepositoryRestResource(path = "rest")

public interface MeubleRepository extends JpaRepository<Meuble, Long> {
	List<Meuble> findByNomMeuble(String nom);
	 List<Meuble> findByNomMeubleContains (String nom);
	 /*@Query("select v from Meuble v where v.nomMeuble like %?1 and v.prixMeuble > ?2")
	 List<Meuble> findByNom(String nom, Double prix);*/
	 @Query("select v from Meuble v where v.nomMeuble like %:nom% and v.prixMeuble > :prix")
	 List<Meuble> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);
	 @Query("select v from Meuble v where v.TypeMeuble = ?1")
	 List<Meuble> findByTypeMeuble(TypeMeuble TypeMeuble);
	 List<Meuble> findByTypeMeubleIdTypeMeuble(Long id);
	 List<Meuble> findByOrderByNomMeubleAsc();
	 @Query("select v from Meuble v order by v.nomMeuble ASC, v.prixMeuble DESC")
	 List<Meuble> trierMeublesNomsPrix ();
	 @Modifying
	 @Transactional
	 @Query("UPDATE Meuble v SET v.imagePath = :imagePath WHERE v.idMeuble = :id")
	 void updateImagePath(@Param("id") Long id, @Param("imagePath") String imagePath);

}
