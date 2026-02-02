package miniprojet;

import java.util.Scanner;
import java.util.ArrayList;

public class LibraryApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Book> books = new ArrayList<>();
		char c = 'y';
		Scanner sc = new Scanner(System.in);
		
		//Ajouter un nouveau livre
		while(c != 'N' && c != 'n') {
			System.out.println("Entrer le nom du Livre : ");
			String name = sc.nextLine();
			System.out.println("Entrer le prix du livre : ");
			double price = sc.nextDouble();
			System.out.println("Entrer la quantité du livre en stock : ");
			int qtyInStock = sc.nextInt();
			sc.nextLine();
			System.out.println("Entrer le nom de l'autheur : ");
			String nameA = sc.nextLine();
			System.out.println("Entrer l'email de l'autheur : ");
			String email = sc.nextLine();
			System.out.println("Entrer le genre de l'autheur (M/F) : ");
			char gender = sc.next().charAt(0);
			sc.nextLine();
			
			Author author = new Author(nameA, email, gender);
			Book book = new Book(name, author, price, qtyInStock);
			books.add(book);
			
			System.out.println("Voulez-vous entrer un nouveau livre (y/n)? : ");
			c=sc.next().charAt(0);
			sc.nextLine();
		}
		
		if (books.isEmpty()) {
		    System.out.println("\nEchec de l'opération!");
		} else {
		    System.out.println("\nOpération terminée avec succès!");
		}
		
		//Vendre un livre
		System.out.println("\nEntrer le nom de livre vendu : ");
		String bookName = sc.nextLine();
		System.out.println("\nQuantité de livre vendu : ");
		int quantity = sc.nextInt();
		sc.nextLine();
		
		boolean found = false;
		
		for (Book b : books) {
		    if (b.getName().equalsIgnoreCase(bookName)) {
		    	if (quantity > 0) {
		        b.sell(quantity);
		        System.out.println("Vente effectuée avec succès.");
		        System.out.println("Quantité réstante : " + b.getQtyInStock());
		        found = true;
		        break;} 
		    	else {
		            System.out.println("Erreur : quantité invalide.");
		        }
		    }
		}

		if (!found) {
		    System.out.println("Erreur : livre introuvable.");
		}
		
		//Appliquer une remise sur un livre donné
		System.out.println("\nEntrer le nom de livre à appliquer la remise : ");
		bookName = sc.nextLine();
		System.out.println("\nEntrer le pourcentage de la remise : ");
		double percentage = sc.nextDouble();
		sc.nextLine();
		
		found = false;
		
		for (Book b : books) {
		    if (b.getName().equalsIgnoreCase(bookName)) {
		        b.discount(percentage);
		        System.out.println("Remise effectuée avec succès.");
		        System.out.println("Nouveau prix : " + b.getPrice());
		        found = true;
		        break;
		    }
		}

		if (!found) {
		    System.out.println("Erreur : livre introuvable.");
		}
		
		//Réapprovisionner un livre
		System.out.println("\nEntrer le nom de livre à réapprovisionner  : ");
		bookName = sc.nextLine();
		System.out.println("\nQuantité à ajouter dans le stock : ");
		quantity = sc.nextInt();
		sc.nextLine();
		
		found = false;
		
		for (Book b : books) {
		    if (b.getName().equalsIgnoreCase(bookName)) {
		        b.restock(quantity);
		        System.out.println("Ajout effectuée avec succès.");
		        System.out.println("Nouveau stock : " + b.getQtyInStock());
		        found = true;
		        break;
		    }
		}

		if (!found) {
		    System.out.println("Erreur : livre introuvable.");
		}
		
		//Acher la liste des livres disponibles
		System.out.println("\nListe des livres disponibles :");
		found = false;

		for (Book b : books) {
		    if (b.getQtyInStock() > 0) {
		        System.out.println(b);
		        found = true;
		    }
		}

		if (!found) {
		    System.out.println("Aucun livre disponible.");
		}
        
		sc.close();
	}

}
