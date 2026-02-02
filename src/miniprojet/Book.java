package miniprojet;

public class Book {
	private String name;
	private Author author;
	private double price;
	private int qtyInStock;
	
	public String getName() {
		return this.name;
	}
	public Author getAuthor() {
		return this.author;
	}
	public double getPrice() {
		return this.price;
	}
	public int getQtyInStock() {
		return this.qtyInStock;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public void setAuthor(Author author) {
		this.author = author;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setQtyInStock(int qtyInStock) {
		this.qtyInStock = qtyInStock;
	}
	
	public Book(String name, Author author, double price) {
		this.name = name;
		this.author = author;
		this.price = price;
	}
	public Book(String name, Author author, double price, int qtyInStock) {
		this.name = name;
		this.author = author;
		this.price = price;
		this.qtyInStock = qtyInStock;
	}
	
	public String toString() {
		return "Book[name="+name+", author="+author.getName()+", price="+price+", qtyInStock="+qtyInStock+"]";
	}
	
	public boolean isAvailable() {
		return qtyInStock > 0;
	}
	
	public void sell(int quantity) {
		if (quantity <= qtyInStock) {
	        qtyInStock -= quantity;
	        System.out.println(quantity + " livre(s) vendu(s).");
	    } else {
	        System.out.println("Erreur : quantité demandée supérieure au stock disponible.");
	    }
	}
	
	public void restock(int quantity) {
		if(quantity > 0) {
		qtyInStock += quantity;
		}
		else {
			System.out.println("Erreue : quantité invalide.");
		}
	}
	
	public void discount(double percentage) {
	    if (percentage < 0) {
	        System.out.println("Erreur : pourcentage invalide.");
	        return;
	    }

	    double reduction = price * (percentage / 100);
	    price -= reduction;

	    if (price < 0) {
	        price = 0;
	    }
	}

}
