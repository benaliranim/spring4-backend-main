package com.ranim;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.ranim.entities.TypeMeuble;
import com.ranim.entities.Image;
import com.ranim.entities.Meuble;
import com.ranim.repos.ImageRepository;
import com.ranim.repos.MeubleRepository;


@SpringBootTest
class MeubleApplicationTests {

	@Autowired
	private MeubleRepository MeubleRepository;

	@Autowired
	ImageRepository imageRepository;

	@Test
	public void testCreateMeuble() {
	    // Récupérer une image déjà en base
	    Image image = imageRepository.findById(1L)
	        .orElseThrow(() -> new RuntimeException("Image introuvable"));

	    Meuble vet = new Meuble("Robe D'été", 228.500, "robe@gmail.com",LocalDate.now());
	    vet.setImage(image); // ← associer l'image

	    MeubleRepository.save(vet);
	}
	@Test
	public void testFindMeuble()
	{
	Meuble v = MeubleRepository.findById(1L).get();
	System.out.println(v);
	}
	@Test
	public void testUpdateMeuble()
	{
	Meuble v = MeubleRepository.findById(1L).get();
	v.setPrixMeuble(195.5);
	MeubleRepository.save(v);
	System.out.println(v);
	}
	@Test
	public void testDeleteMeuble()
	{
	MeubleRepository.deleteById(1L);
	}

	@Test
	public void testListerTousMeubles()
	{
	List<Meuble> vets = MeubleRepository.findAll();
	for (Meuble v : vets)
	{
		System.out.println(v);
	}
	}
	@Test
	public void testFindByNomMeuble()
	{
		List<Meuble> vets = MeubleRepository.findByNomMeuble("pull");
		for (Meuble v : vets)
		{
			System.out.println(v);
		}
	}
		@Test
		public void testFindByNomMeubleContains()
		{
		List<Meuble> vets=MeubleRepository.findByNomMeubleContains ("Robe");
		for (Meuble v : vets)
		{
			System.out.println(v);
		}
	}
		@Test
		public void testfindByNomPrix()
		{
		List<Meuble> vets = MeubleRepository.findByNomPrix("pull",39.0);
		for (Meuble v : vets)
		{
			System.out.println(v);
		}
		}
		@Test
		public void testfindByTypeMeuble()
		{
			TypeMeuble col = new TypeMeuble();
			col.setIdTypeMeuble(1L);
			List<Meuble> vets = MeubleRepository.findByTypeMeuble(col);
			for (Meuble v: vets)
			{
				System.out.println(v);
			}
		}
		@Test
		public void findByTypeMeubleidTypeMeuble()
		{
			List<Meuble> vets = MeubleRepository.findByTypeMeubleIdTypeMeuble(1L);
			for (Meuble v : vets)
			{
				System.out.println(v);
			}
		 }
		@Test
		public void testfindByOrderByNomMeubleAsc()
		{
			List<Meuble> vets =MeubleRepository.findByOrderByNomMeubleAsc();
			for (Meuble v :vets)
			{
				System.out.println(v);
			}
		}
		@Test
		public void testTrierMeublesNomsPrix()
		{
		List<Meuble> vets = MeubleRepository.trierMeublesNomsPrix();
		for (Meuble v : vets)
		{
		System.out.println(v);
		}
		}




}
