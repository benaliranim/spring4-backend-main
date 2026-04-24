package com.arij.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arij.entities.Image;

public interface ImageRepository extends JpaRepository<Image, Long>{

}
