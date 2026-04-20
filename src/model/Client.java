package model;

public class Client extends Entite {
	
	private String nom;
	private String prenom;
	private int numCarteFidelite;
	private String mail;
	private int codePostal;
	private String Cagnote;

	public Client(String nom, String prenom, int numCarteFidelite, String mail, int codePostal, String cagnote) {
		this.nom = nom;
		this.prenom = prenom;
		this.numCarteFidelite = numCarteFidelite;
		this.mail = mail;
		this.codePostal = codePostal;
		Cagnote = cagnote;
	}
}
