package com.arij.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Collection {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idCol;
	private String nomCol;
	private String descriptionCol;

	@JsonIgnore
	@OneToMany(mappedBy = "collection")
	private List<Vetement> vetements;

	public Collection() {
	}

	public Collection(Long idCol, String nomCol, String descriptionCol, List<Vetement> vetements) {
		this.idCol = idCol;
		this.nomCol = nomCol;
		this.descriptionCol = descriptionCol;
		this.vetements = vetements;
	}

	public Collection(Long idCol, String nomCol, String descriptionCol) {
		this.idCol = idCol;
		this.nomCol = nomCol;
		this.descriptionCol = descriptionCol;
	}

	public Long getIdCol() {
		return idCol;
	}
	public void setIdCol(Long idCol) {
		this.idCol = idCol;
	}
	public String getNomCol() {
		return nomCol;
	}
	public void setNomCol(String nomCol) {
		this.nomCol = nomCol;
	}
	public String getDescriptionCol() {
		return descriptionCol;
	}
	public void setDescriptionCol(String descriptionCol) {
		this.descriptionCol = descriptionCol;
	}
	public List<Vetement> getVetements() {
		return vetements;
		}
		public void setVetements(List<Vetement> vetements) {
		this.vetements = vetements;
		}
}
