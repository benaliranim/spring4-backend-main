package com.ranim.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ranim.entities.Image;

public interface ImageRepository extends JpaRepository<Image, Long>{

}
