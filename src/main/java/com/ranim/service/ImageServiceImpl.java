package com.ranim.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ranim.entities.Image;
import com.ranim.entities.Meuble;
import com.ranim.repos.ImageRepository;
import com.ranim.repos.MeubleRepository;


@Service
public class ImageServiceImpl implements ImageService {

	@Autowired
	 ImageRepository imageRepository;

	@Autowired
	MeubleService MeubleService;
	
	@Autowired
	MeubleRepository MeubleRepository;

	@Override
	public Image uplaodImage(MultipartFile file) throws IOException {
		/*Ce code commenté est équivalent au code utilisant le design pattern Builder
		 * Image image = new Image(null, file.getOriginalFilename(),
		 file.getContentType(), file.getBytes(), null);
		 return imageRepository.save(image);*/
		 Image image = new Image();
		 image.setName(file.getOriginalFilename());
		 image.setType(file.getContentType());
		 image.setImage(file.getBytes());
		 return imageRepository.save(image);

	}

	@Override
	public Image getImageDetails(Long id) throws IOException {
		final Optional<Image> dbImage = imageRepository. findById (id);
		 Image image = new Image();
		 image.setIdImage(dbImage.get().getIdImage());
		 image.setName(dbImage.get().getName());
		 image.setType(dbImage.get().getType());
		 image.setImage(dbImage.get().getImage());
		 return image;
	}

	@Override
	public ResponseEntity<byte[]> getImage(Long id) throws IOException {
		Optional<Image> dbImage = imageRepository. findById (id);
		 return ResponseEntity
		 .ok()
		 .contentType(MediaType.valueOf(dbImage.get().getType()))
		 .body(dbImage.get().getImage());
	}

	@Override
	public void deleteImage(Long id) {
		imageRepository.deleteById(id);

	}
	
	@Override
	public Image uplaodImageVet(MultipartFile file, Long idVet) throws IOException {
	    Meuble v = new Meuble();
	    v.setIdMeuble(idVet);
	    Image image = new Image();
	    image.setName(file.getOriginalFilename());
	    image.setType(file.getContentType());
	    image.setImage(file.getBytes());
	    image.setMeuble(v);
	    return imageRepository.save(image);
	}

	@Override
	public List<Image> getImagesParVet(Long vetId) {
	    Meuble v = MeubleRepository.findById(vetId).get();
	    return v.getImages();
	}

}
