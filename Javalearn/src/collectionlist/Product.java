package collectionlist;

public class Product {
private String name;
private int quantity;
private double price;

public Product(String name,int quantity,double price) {
	this.name=name;
	this.quantity=quantity;
	this.price=price;
	}

public String getname() {
	return name;
}
public void SetName(String name) {
	this.name=name;
}

public int getQuantity() {
	return quantity;
}
public  void setQuantity(int quantity) {
  this.quantity=quantity;
}

public double getprice() {
	return price;
}
public void setprice(double price) {
	this.price=price;
}

public String toString() {
	return name+quantity+price;
	
}




}