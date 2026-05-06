package com.ranim.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.ranim.entities.TypeMeuble;
import com.ranim.entities.Image;
import com.ranim.entities.Meuble;
import com.ranim.repos.TypeMeubleRepository;
import com.ranim.repos.ImageRepository;
import com.ranim.repos.MeubleRepository;

@Service
public class MeubleServiceImpl implements MeubleService {

    @Autowired
    MeubleRepository MeubleRepository;

    @Autowired
    TypeMeubleRepository TypeMeubleRepository;

    @Autowired
    ImageRepository imageRepository;

    @Override
    public Meuble saveMeuble(Meuble v) {
        // ✅ SUPPRIMÉ : v.setIdMeuble(null) — causait l'erreur 500

        if (v.getTypeMeuble() != null && v.getTypeMeuble().getIdTypeMeuble() != null) {
            TypeMeuble col = TypeMeubleRepository.findById(v.getTypeMeuble().getIdTypeMeuble())
                .orElseThrow(() -> new RuntimeException("TypeMeuble introuvable"));
            v.setTypeMeuble(col);
        }

/*
        if (v.getImage() != null && v.getImage().getIdImage() != null) {
            Image image = imageRepository.findById(v.getImage().getIdImage())
                .orElseThrow(() -> new RuntimeException("Image introuvable"));
            v.setImage(image);
        }
*/

        return MeubleRepository.save(v);
    }

    @Override
    public Meuble updateMeuble(Meuble v) {
        if (v.getIdMeuble() == null) {
            throw new RuntimeException("ID requis pour la mise à jour");
        }

        Meuble existingMeuble = MeubleRepository.findById(v.getIdMeuble())
                .orElseThrow(() -> new RuntimeException("Vêtement introuvable"));

        existingMeuble.setNomMeuble(v.getNomMeuble());
        existingMeuble.setPrixMeuble(v.getPrixMeuble());
        existingMeuble.setEmail(v.getEmail());
        existingMeuble.setDateCreation(v.getDateCreation());

        if (v.getTypeMeuble() != null && v.getTypeMeuble().getIdTypeMeuble() != null) {
            TypeMeuble col = TypeMeubleRepository.findById(v.getTypeMeuble().getIdTypeMeuble())
                    .orElseThrow(() -> new RuntimeException("TypeMeuble introuvable"));
            existingMeuble.setTypeMeuble(col);
        }

/*
        if (v.getImage() != null && v.getImage().getIdImage() != null) {
            Long oldImageId = existingMeuble.getImage() != null
                    ? existingMeuble.getImage().getIdImage()
                    : null;
            Long newImageId = v.getImage().getIdImage();

            Image image = imageRepository.findById(newImageId)
                    .orElseThrow(() -> new RuntimeException("Image introuvable"));
            existingMeuble.setImage(image);

            if (oldImageId != null && !oldImageId.equals(newImageId)) {
                imageRepository.deleteById(oldImageId);
            }
        }
*/

        return MeubleRepository.save(existingMeuble);
    }

    @Override
    public void deleteMeuble(Meuble v) {
        MeubleRepository.delete(v);
    }

    @Override
    public void deleteMeubleById(Long id) {
        Meuble v = getMeuble(id);
        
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
/*
        if (v.getImages() != null && !v.getImages().isEmpty()) {
            imageRepository.deleteAll(v.getImages());
        }
*/
        
        // 3️⃣ Supprimer le Meuble
        MeubleRepository.deleteById(id);
    }
    @Override
    public Meuble getMeuble(Long id) {
        return MeubleRepository.findById(id).get();
    }

    @Override
    public List<Meuble> getAllMeubles() {
        return MeubleRepository.findAll();
    }

    @Override
    public List<Meuble> findByNomMeuble(String nom) {
        return MeubleRepository.findByNomMeuble(nom);
    }

    @Override
    public List<Meuble> findByNomMeubleContains(String nom) {
        return MeubleRepository.findByNomMeubleContains(nom);
    }

    @Override
    public List<Meuble> findByNomPrix(String nom, Double prix) {
        return MeubleRepository.findByNomPrix(nom, prix);
    }

    @Override
    public List<Meuble> findByTypeMeuble(TypeMeuble TypeMeuble) {
        return MeubleRepository.findByTypeMeuble(TypeMeuble);
    }

    @Override
    public List<Meuble> findByTypeMeubleIdTypeMeuble(Long id) {
        return MeubleRepository.findByTypeMeubleIdTypeMeuble(id);
    }

    @Override
    public List<Meuble> findByOrderByNomMeubleAsc() {
        return MeubleRepository.findByOrderByNomMeubleAsc();
    }

    @Override
    public List<Meuble> trierMeublesNomsPrix() {
        return MeubleRepository.trierMeublesNomsPrix();
    }

    @Override
    public TypeMeuble saveTypeMeuble(TypeMeuble TypeMeuble) {
        return TypeMeubleRepository.save(TypeMeuble);
    }

    @Override
    public TypeMeuble updateTypeMeuble(TypeMeuble TypeMeuble) {
        return TypeMeubleRepository.save(TypeMeuble);
    }

	@Override
	public void updateImagePath(Long id, String imagePath) {
		MeubleRepository.updateImagePath(id, imagePath);		
	}
	
}
