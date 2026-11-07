package practiceexception;

public class Product {
	String name;
	double price;
	int quantity;
	
	public Product(String name, double price, int quantity) {
		super();
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	public void print() {
		System.out.println("Product : " + name);
		System.out.println("Price : " + price);
		System.out.println("Quantity : " + quantity);
	}
	

}
