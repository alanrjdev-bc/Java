package practiceexception;

public class Furniture extends Product {

	public Furniture(String name, double price, int quantity) {
		super(name, price, quantity);
		
	}

	public static void main(String[] args) {
		Product obj=new Product("Table",23400.4,1);
		obj.print();
		try {
		Furniture obj1=(Furniture)obj;
		}
		catch(ClassCastException eds) {
			System.out.println(eds);
		}
		Product obj2=new Furniture("Chair",3000,4);
		obj2.print();
	}

}
