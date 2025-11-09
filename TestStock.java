//package com.s4m.poo.basics;
package com.s4m.poo.test;
import com.s4m.poo.basics.Ordinateur;
import com.s4m.poo.basics.Stock;

public class TestStock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stock stock = new Stock(3);
		
		//on crée quelques ordinateurs
		Ordinateur o1 = new Ordinateur("HP", "idee", "i9", 16, 256);
		Ordinateur o2 = new Ordinateur("Dell", "pc portable", "Intel i5", 8, 512);
		Ordinateur o3 = new Ordinateur("Appel", "McBook Air", "M2", 8, 256);
		
		//on les ajoute au stock
		stock.ajouterOrdinateur(o1);
		stock.ajouterOrdinateur(o2);
		stock.ajouterOrdinateur(o3);
		
		//puis on affiche le stock
		stock.afficherStock();
		
		//test de la recherche
		System.out.println("Recherche de HP idee : ");
		Ordinateur result = stock.rechercherOrdinateur("HP", "idee");
		if(result != null) {
			System.out.println("Trouvé : ");
			result.afficherInfos();
		}
		else {
			System.out.println("Non trouvé");
		}
		
		//test de la suppression
		System.out.println("Suppression de HP idee ");
		stock.supprimerOrdinateur("Appel", "McBook Air");
		
		stock.afficherStock();
		
		//deadline lundi à 8h pour rendre sur github l'exercice fini en entier il sera noté
	}

}
