package com.s4m.poo.basics;

public class Ordinateur {
	private String marque, modele, processeur;
	private int ram, stockage; //en Go
	
	//constructeur
	public Ordinateur(String marque, String modele, String processeur, int ram, int stockage) {
		super();
		this.marque = marque;
		this.modele = modele;
		this.processeur = processeur;
		this.ram = ram;
		this.stockage = stockage;
	}
	//github?
	
	//getter et setter
	public String getMarque() {
		return marque;
	}

	public void setMarque(String marque) {
		this.marque = marque;
	}

	public String getModele() {
		return modele;
	}

	public void setModele(String modele) {
		this.modele = modele;
	}

	public String getProcesseur() {
		return processeur;
	}

	public void setProcesseur(String processeur) {
		this.processeur = processeur;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public int getStockage() {
		return stockage;
	}

	public void setStockage(int stockage) {
		this.stockage = stockage;
	}
	
	//simple programme d'affichage d'informations
	public void afficherInfos() {
		System.out.println("");
		System.out.println("Informations sur l'ordinateur :");
		System.out.println("Marque : "+marque);
		System.out.println("Modèle : "+modele);
		System.out.println("Processeur : "+processeur);
		System.out.println("ram : "+ram+" Go");
		System.out.println("Stockage : "+stockage+" Go");
	}
	
	
}
