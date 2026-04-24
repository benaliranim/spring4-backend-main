package com.arij.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.arij.entities.Collection;
import com.arij.entities.Image;
import com.arij.entities.Vetement;
import com.arij.repos.CollectionRepository;
import com.arij.repos.ImageRepository;
import com.arij.repos.VetementRepository;

@Service
public class VetementServiceImpl implements VetementService {

    @Autowired
    VetementRepository vetementRepository;

    @Autowired
    CollectionRepository collectionRepository;

    @Autowired
    ImageRepository imageRepository;

    @Override
    public Vetement saveVetement(Vetement v) {
        // ✅ SUPPRIMÉ : v.setIdVetement(null) — causait l'erreur 500

        if (v.getCollection() != null && v.getCollection().getIdCol() != null) {
            Collection col = collectionRepository.findById(v.getCollection().getIdCol())
                .orElseThrow(() -> new RuntimeException("Collection introuvable"));
            v.setCollection(col);
        }

        if (v.getImage() != null && v.getImage().getIdImage() != null) {
            Image image = imageRepository.findById(v.getImage().getIdImage())
                .orElseThrow(() -> new RuntimeException("Image introuvable"));
            v.setImage(image);
        }

        return vetementRepository.save(v);
    }

    @Override
    public Vetement updateVetement(Vetement v) {
        if (v.getIdVetement() == null) {
            throw new RuntimeException("ID requis pour la mise à jour");
        }

        Vetement existingVetement = vetementRepository.findById(v.getIdVetement())
                .orElseThrow(() -> new RuntimeException("Vêtement introuvable"));

        existingVetement.setNomVetement(v.getNomVetement());
        existingVetement.setPrixVetement(v.getPrixVetement());
        existingVetement.setEmail(v.getEmail());
        existingVetement.setDateCreation(v.getDateCreation());

        if (v.getCollection() != null && v.getCollection().getIdCol() != null) {
            Collection col = collectionRepository.findById(v.getCollection().getIdCol())
                    .orElseThrow(() -> new RuntimeException("Collection introuvable"));
            existingVetement.setCollection(col);
        }

        if (v.getImage() != null && v.getImage().getIdImage() != null) {
            Long oldImageId = existingVetement.getImage() != null
                    ? existingVetement.getImage().getIdImage()
                    : null;
            Long newImageId = v.getImage().getIdImage();

            Image image = imageRepository.findById(newImageId)
                    .orElseThrow(() -> new RuntimeException("Image introuvable"));
            existingVetement.setImage(image);

            if (oldImageId != null && !oldImageId.equals(newImageId)) {
                imageRepository.deleteById(oldImageId);
            }
        }

        return vetementRepository.save(existingVetement);
    }

    @Override
    public void deleteVetement(Vetement v) {
        vetementRepository.delete(v);
    }

    @Override
    public void deleteVetementById(Long id) {
        Vetement v = getVetement(id);
        
        // 1️⃣ Supprimer le fichier du dossier
        try {
            if (v.getImagePath() != null) {
                Files.delete(Paths.get(
                    System.getProperty("user.home") + "/images/" + v.getImagePath()
                ));
            }
        } catch (IOException e) {
            e.printStackTrace(); // ← ne pas bloquer si fichier absent
        }
        
        // 2️⃣ Supprimer les images liées en BD d'abord
        if (v.getImages() != null && !v.getImages().isEmpty()) {
            imageRepository.deleteAll(v.getImages());
        }
        
        // 3️⃣ Supprimer le vetement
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
    public List<Vetement> findByNomVetement(String nom) {
        return vetementRepository.findByNomVetement(nom);
    }

    @Override
    public List<Vetement> findByNomVetementContains(String nom) {
        return vetementRepository.findByNomVetementContains(nom);
    }

    @Override
    public List<Vetement> findByNomPrix(String nom, Double prix) {
        return vetementRepository.findByNomPrix(nom, prix);
    }

    @Override
    public List<Vetement> findByCollection(Collection collection) {
        return vetementRepository.findByCollection(collection);
    }

    @Override
    public List<Vetement> findByCollectionIdCol(Long id) {
        return vetementRepository.findByCollectionIdCol(id);
    }

    @Override
    public List<Vetement> findByOrderByNomVetementAsc() {
        return vetementRepository.findByOrderByNomVetementAsc();
    }

    @Override
    public List<Vetement> trierVetementsNomsPrix() {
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

	@Override
	public void updateImagePath(Long id, String imagePath) {
		vetementRepository.updateImagePath(id, imagePath);		
	}
	
}