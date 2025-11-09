package com.s4m.poo.basics;

public class Stock {
	private Ordinateur [] ordinateurs;
	private int nbOrdinateurs;
	
	
	public Stock(int tailleMax) { //constructeur
		System.out.println("");
		if(tailleMax <= 0) {
			System.out.println("Taille de stock invalide, définie à 1 par défaut");
			tailleMax = 1;
		}
		ordinateurs = new Ordinateur[tailleMax];
		nbOrdinateurs = 0;
	}
	
	//ajouter l'ordinateur
	public void ajouterOrdinateur(Ordinateur o) {
		System.out.println("");
		if(nbOrdinateurs < ordinateurs.length) { // on teste si on a toujours de la place pour l'ajouter
			ordinateurs[nbOrdinateurs] = o;
			nbOrdinateurs++;
			System.out.println("Ordinateur ajouté au stock : "+ o.getMarque() +" "+ o.getModele());
		}
		else { //sinon on ne peut pas
			System.err.println("Erreur de saisie, impossible d'ajouter un nouvel ordinateur au stock");
		}
		
	}
	
	public void afficherStock() {
		System.out.println("");
		if(nbOrdinateurs == 0) { // donc pas d'ordinateur en stock
			System.out.println("Le stock est vide");
			return;
		}
		System.out.println("Liste des ordinateurs en stock : ");
		for(int i = 0; i < nbOrdinateurs; i++) { //boucle pour donner les informations de chaque ordinateur
			Ordinateur o = ordinateurs[i];
			if(o != null) {
				System.out.println((i+1));
				o.afficherInfos();
			}
		}		
	}
	
	//simple recherche
	public Ordinateur rechercherOrdinateur(String marque, String modele) {
		for(int i = 0; i < nbOrdinateurs; i++) {
			Ordinateur o = ordinateurs[i];
			if(o != null && ordinateurs[i].getMarque() == marque && ordinateurs[i].getModele() == modele) {
				return o; //ça s'arrête alors là
			}
		}
		return null;
	}
	
	//on teste si on peut trouver et supprimer l'ordinateur
	public void supprimerOrdinateur(String marque, String modele) {
		System.out.println("");
		for(int i = 0; i< nbOrdinateurs; i++) {
			if(ordinateurs[i].getMarque() == marque && ordinateurs[i].getModele() == modele) {
				for(int j = i; j < nbOrdinateurs - 1; j++) {
					ordinateurs[j] = ordinateurs[j + 1];
				}
				ordinateurs[nbOrdinateurs - 1] = null;
				nbOrdinateurs--;
				System.out.println("Ordinateur supprimé : "+ marque +" "+ modele);
				return;
			}
		}
		// et si on ne peut pas?
		System.out.println("Aucun ordinateur trouvé avec la marque : "+marque+" et/ou le modèle : "+modele);
	}
}