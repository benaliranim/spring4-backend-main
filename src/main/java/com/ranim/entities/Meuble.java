package com.ranim.entities;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Meuble {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMeuble;

    @OneToMany(mappedBy = "Meuble")
    @JsonIgnoreProperties("Meuble")
    private List<Image> images;

    @OneToOne                          // ✅ annotation manquante ajoutée
    @JsonIgnoreProperties("Meuble")  // ✅ éviter boucle infinie JSON
    private Image image;

    private String nomMeuble;
    private Double prixMeuble;
    private String email;
    private LocalDate dateCreation;
    private String imagePath;

    @ManyToOne
    private TypeMeuble TypeMeuble;

    public Meuble() {}

    public Meuble(String nomMeuble, Double prixMeuble, String email, LocalDate dateCreation) {
        this.nomMeuble = nomMeuble;
        this.prixMeuble = prixMeuble;
        this.email = email;
        this.dateCreation = dateCreation;
    }

    public Long getIdMeuble() { return idMeuble; }
    public void setIdMeuble(Long idMeuble) { this.idMeuble = idMeuble; }

    public String getNomMeuble() { return nomMeuble; }
    public void setNomMeuble(String nomMeuble) { this.nomMeuble = nomMeuble; }

    public Double getPrixMeuble() { return prixMeuble; }
    public void setPrixMeuble(Double prixMeuble) { this.prixMeuble = prixMeuble; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }

    public TypeMeuble getTypeMeuble() { return TypeMeuble; }
    public void setTypeMeuble(TypeMeuble TypeMeuble) { this.TypeMeuble = TypeMeuble; }

    public List<Image> getImages() { return images; }
    public void setImages(List<Image> images) { this.images = images; }

    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    @Override
    public String toString() {
        return "Meuble [idMeuble=" + idMeuble + ", nomMeuble=" + nomMeuble +
               ", prixMeuble=" + prixMeuble + ", dateCreation=" + dateCreation + "]";
    }
}
