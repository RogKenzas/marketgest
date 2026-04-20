package model;

import enums.TypeProduit;

public class Produit extends Entite {
	
	private String nom;
	private String description;
	private double prix;
	private String paysOrigine;
	private TypeProduit type;
	private double tva;
	private int quantiteStock;
	private String fournisseur;
	private String codeBarre;
	private int seuilAlerte;
	
	public Produit(String nom, String description, double prix, String paysOrigine, TypeProduit type, double tva,
			int quantiteStock, String fournisseur, String codeBarre, int seuilAlerte) {
		this.nom = nom;
		this.description = description;
		this.prix = prix;
		this.paysOrigine = paysOrigine;
		this.type = type;
		this.tva = tva;
		this.quantiteStock = quantiteStock;
		this.fournisseur = fournisseur;
		this.codeBarre = codeBarre;
		this.seuilAlerte = seuilAlerte;
	}
	
	public double calculerPrixTTC() {
	    return prix * (1 + tva / 100);
	}
	
	public String getNom() { return nom; }
	public double getPrix() { return prix; }
	public double getTva() { return tva; }
	public int getQuantiteStock() { return quantiteStock; }
	public TypeProduit getType() { return type; }
	public String getPaysOrigine() { return paysOrigine; }
	public String getFournisseur() { return fournisseur; }
}
