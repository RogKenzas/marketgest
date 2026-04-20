package model;

import enums.TypeContrat;

public class Personnel extends Entite{
	
	private String nom;
	private String prenom;
	private String adressePersonnelle;
	private String adresseLieuTravail;
	private String poste;
	private String superieur;
	private String badge;
	private TypeContrat typeContrat;
	private int heureParSemaine;
	
	public Personnel(String nom, String prenom, String adressePersonnelle, String adresseLieuTravail, String poste,
			String superieur, String badge, TypeContrat typeContrat, int heureParSemaine) {
		this.nom = nom;
		this.prenom = prenom;
		this.adressePersonnelle = adressePersonnelle;
		this.adresseLieuTravail = adresseLieuTravail;
		this.poste = poste;
		this.superieur = superieur;
		this.badge = badge;
		this.typeContrat = typeContrat;
		this.heureParSemaine = heureParSemaine;
	}
}
