package main;

public class Persona {
	protected String dni;
	protected String nom;
	public Persona(String dni, String nom) {
		super();
		this.dni = dni;
		this.nom = nom;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	@Override
	public String toString() {
		return "Persona [dni=" + dni + ", nom=" + nom + "]";
	}
	
	
}
