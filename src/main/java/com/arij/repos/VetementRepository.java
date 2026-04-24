package com.arij.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.arij.entities.Collection;
import com.arij.entities.Vetement;

import jakarta.transaction.Transactional;

@RepositoryRestResource(path = "rest")

public interface VetementRepository extends JpaRepository<Vetement, Long> {
	List<Vetement> findByNomVetement(String nom);
	 List<Vetement> findByNomVetementContains (String nom);
	 /*@Query("select v from Vetement v where v.nomVetement like %?1 and v.prixVetement > ?2")
	 List<Vetement> findByNom(String nom, Double prix);*/
	 @Query("select v from Vetement v where v.nomVetement like %:nom% and v.prixVetement > :prix")
	 List<Vetement> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);
	 @Query("select v from Vetement v where v.collection = ?1")
	 List<Vetement> findByCollection(Collection collection);
	 List<Vetement> findByCollectionIdCol(Long id);
	 List<Vetement> findByOrderByNomVetementAsc();
	 @Query("select v from Vetement v order by v.nomVetement ASC, v.prixVetement DESC")
	 List<Vetement> trierVetementsNomsPrix ();
	 @Modifying
	 @Transactional
	 @Query("UPDATE Vetement v SET v.imagePath = :imagePath WHERE v.idVetement = :id")
	 void updateImagePath(@Param("id") Long id, @Param("imagePath") String imagePath);

}
