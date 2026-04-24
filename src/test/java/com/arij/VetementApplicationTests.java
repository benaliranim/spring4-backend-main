package com.arij;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.arij.entities.Collection;
import com.arij.entities.Image;
import com.arij.entities.Vetement;
import com.arij.repos.ImageRepository;
import com.arij.repos.VetementRepository;


@SpringBootTest
class VetementApplicationTests {

	@Autowired
	private VetementRepository vetementRepository;

	@Autowired
	ImageRepository imageRepository;

	@Test
	public void testCreateVetement() {
	    // Récupérer une image déjà en base
	    Image image = imageRepository.findById(1L)
	        .orElseThrow(() -> new RuntimeException("Image introuvable"));

	    Vetement vet = new Vetement("Robe D'été", 228.500, "robe@gmail.com",LocalDate.now());
	    vet.setImage(image); // ← associer l'image

	    vetementRepository.save(vet);
	}
	@Test
	public void testFindVetement()
	{
	Vetement v = vetementRepository.findById(1L).get();
	System.out.println(v);
	}
	@Test
	public void testUpdateVetement()
	{
	Vetement v = vetementRepository.findById(1L).get();
	v.setPrixVetement(195.5);
	vetementRepository.save(v);
	System.out.println(v);
	}
	@Test
	public void testDeleteVetement()
	{
	vetementRepository.deleteById(1L);
	}

	@Test
	public void testListerTousVetements()
	{
	List<Vetement> vets = vetementRepository.findAll();
	for (Vetement v : vets)
	{
		System.out.println(v);
	}
	}
	@Test
	public void testFindByNomVetement()
	{
		List<Vetement> vets = vetementRepository.findByNomVetement("pull");
		for (Vetement v : vets)
		{
			System.out.println(v);
		}
	}
		@Test
		public void testFindByNomVetementContains()
		{
		List<Vetement> vets=vetementRepository.findByNomVetementContains ("Robe");
		for (Vetement v : vets)
		{
			System.out.println(v);
		}
	}
		@Test
		public void testfindByNomPrix()
		{
		List<Vetement> vets = vetementRepository.findByNomPrix("pull",39.0);
		for (Vetement v : vets)
		{
			System.out.println(v);
		}
		}
		@Test
		public void testfindByCollection()
		{
			Collection col = new Collection();
			col.setIdCol(1L);
			List<Vetement> vets = vetementRepository.findByCollection(col);
			for (Vetement v: vets)
			{
				System.out.println(v);
			}
		}
		@Test
		public void findByCollectionIdCol()
		{
			List<Vetement> vets = vetementRepository.findByCollectionIdCol(1L);
			for (Vetement v : vets)
			{
				System.out.println(v);
			}
		 }
		@Test
		public void testfindByOrderByNomVetementAsc()
		{
			List<Vetement> vets =vetementRepository.findByOrderByNomVetementAsc();
			for (Vetement v :vets)
			{
				System.out.println(v);
			}
		}
		@Test
		public void testTrierVetementsNomsPrix()
		{
		List<Vetement> vets = vetementRepository.trierVetementsNomsPrix();
		for (Vetement v : vets)
		{
		System.out.println(v);
		}
		}




}
