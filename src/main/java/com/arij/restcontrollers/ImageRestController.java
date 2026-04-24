package com.arij.restcontrollers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.http.MediaType;

import com.arij.entities.Image;
import com.arij.entities.Vetement;
import com.arij.service.ImageService;
import com.arij.service.VetementService;
@RestController
@RequestMapping("/api/image")
@CrossOrigin(origins = "*")
public class ImageRestController {
    @Autowired
    ImageService imageService;
    @Autowired
    VetementService vetementService;

    @RequestMapping(value = "/uploadFS/{id}", method = RequestMethod.POST)
    public void uploadImageFS(@RequestParam("image") MultipartFile file,
            @PathVariable("id") Long id) throws IOException {

        // 1️⃣ Écrire le fichier sur le disque
        Files.createDirectories(
            Paths.get(System.getProperty("user.home") + "/images/")
        );
        Files.write(
            Paths.get(System.getProperty("user.home") + "/images/" + id + ".jpg"),
            file.getBytes()
        );

        // 2️⃣ Mettre à jour UNIQUEMENT imagePath — sans toucher à Hibernate session
        vetementService.updateImagePath(id, id + ".jpg");
    }

    // ← Décommenté
    @RequestMapping(value = "/uplaodImageVet/{idVet}", method = RequestMethod.POST)
    public Image uploadMultiImages(@RequestParam("image") MultipartFile file,
            @PathVariable("idVet") Long idVet) throws IOException {
        return imageService.uplaodImageVet(file, idVet);
    }

    // ← Décommenté
    @RequestMapping(value = "/getImagesVet/{idVet}", method = RequestMethod.GET)
    public List<Image> getImagesVet(@PathVariable("idVet") Long idVet) throws IOException {
        return imageService.getImagesParVet(idVet);
    }

    @RequestMapping(value = "/get/info/{id}", method = RequestMethod.GET)
    public Image getImageDetails(@PathVariable("id") Long id) throws IOException {
        return imageService.getImageDetails(id);
    }

    @RequestMapping(value = "/load/{id}", method = RequestMethod.GET)
    public ResponseEntity<byte[]> getImage(@PathVariable("id") Long id) throws IOException {
        return imageService.getImage(id);
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
    public void deleteImage(@PathVariable("id") Long id) {
        imageService.deleteImage(id);
    }

    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    public Image UpdateImage(@RequestParam("image") MultipartFile file) throws IOException {
        return imageService.uplaodImage(file);
    }
    
    @RequestMapping(value = "/loadfromFS/{id}",
    	    method = RequestMethod.GET,
    	    produces = org.springframework.http.MediaType.IMAGE_JPEG_VALUE)
    	public byte[] getImageFS(@PathVariable("id") Long id) throws IOException {
    	    Vetement v = vetementService.getVetement(id);
    	    
    	    if (v.getImagePath() == null) {
    	        return new byte[0];
    	    }
    	    
    	    Path filePath = Paths.get(
    	        System.getProperty("user.home") + "/images/" + v.getImagePath()
    	    );
    	    
    	    // ✅ Vérifier que le fichier existe
    	    if (!Files.exists(filePath)) {
    	        return new byte[0]; // retourner vide au lieu de planter
    	    }
    	    
    	    return Files.readAllBytes(filePath);
    	}
}