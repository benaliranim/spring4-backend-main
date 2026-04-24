package com.arij.entities;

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
public class Vetement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVetement;

    @OneToMany(mappedBy = "vetement")
    @JsonIgnoreProperties("vetement")
    private List<Image> images;

    @OneToOne                          // ✅ annotation manquante ajoutée
    @JsonIgnoreProperties("vetement")  // ✅ éviter boucle infinie JSON
    private Image image;

    private String nomVetement;
    private Double prixVetement;
    private String email;
    private LocalDate dateCreation;
    private String imagePath;

    @ManyToOne
    private Collection collection;

    public Vetement() {}

    public Vetement(String nomVetement, Double prixVetement, String email, LocalDate dateCreation) {
        this.nomVetement = nomVetement;
        this.prixVetement = prixVetement;
        this.email = email;
        this.dateCreation = dateCreation;
    }

    public Long getIdVetement() { return idVetement; }
    public void setIdVetement(Long idVetement) { this.idVetement = idVetement; }

    public String getNomVetement() { return nomVetement; }
    public void setNomVetement(String nomVetement) { this.nomVetement = nomVetement; }

    public Double getPrixVetement() { return prixVetement; }
    public void setPrixVetement(Double prixVetement) { this.prixVetement = prixVetement; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }

    public Collection getCollection() { return collection; }
    public void setCollection(Collection collection) { this.collection = collection; }

    public List<Image> getImages() { return images; }
    public void setImages(List<Image> images) { this.images = images; }

    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    @Override
    public String toString() {
        return "Vetement [idVetement=" + idVetement + ", nomVetement=" + nomVetement +
               ", prixVetement=" + prixVetement + ", dateCreation=" + dateCreation + "]";
    }
}