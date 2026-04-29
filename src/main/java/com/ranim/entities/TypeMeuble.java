package com.ranim.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class TypeMeuble {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idTypeMeuble;
	private String nomTypeMeuble;
	private String descriptionTypeMeuble;

	@JsonIgnore
	@OneToMany(mappedBy = "TypeMeuble")
	private List<Meuble> Meubles;

	public TypeMeuble() {
	}

	public TypeMeuble(Long idTypeMeuble, String nomTypeMeuble, String descriptionTypeMeuble, List<Meuble> Meubles) {
		this.idTypeMeuble = idTypeMeuble;
		this.nomTypeMeuble = nomTypeMeuble;
		this.descriptionTypeMeuble = descriptionTypeMeuble;
		this.Meubles = Meubles;
	}

	public TypeMeuble(Long idTypeMeuble, String nomTypeMeuble, String descriptionTypeMeuble) {
		this.idTypeMeuble = idTypeMeuble;
		this.nomTypeMeuble = nomTypeMeuble;
		this.descriptionTypeMeuble = descriptionTypeMeuble;
	}

	public Long getIdTypeMeuble() {
		return idTypeMeuble;
	}
	public void setIdTypeMeuble(Long idTypeMeuble) {
		this.idTypeMeuble = idTypeMeuble;
	}
	public String getNomTypeMeuble() {
		return nomTypeMeuble;
	}
	public void setNomTypeMeuble(String nomTypeMeuble) {
		this.nomTypeMeuble = nomTypeMeuble;
	}
	public String getDescriptionTypeMeuble() {
		return descriptionTypeMeuble;
	}
	public void setDescriptionTypeMeuble(String descriptionTypeMeuble) {
		this.descriptionTypeMeuble = descriptionTypeMeuble;
	}
	public List<Meuble> getMeubles() {
		return Meubles;
		}
		public void setMeubles(List<Meuble> Meubles) {
		this.Meubles = Meubles;
		}
}
