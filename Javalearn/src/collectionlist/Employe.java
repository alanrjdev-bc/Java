package collectionlist;

public class Employe implements Comparable <Employe> {
  String name;
  int age;
  double salary;
  
	public Employe(String name, int age, double salary) {
	super();
	this.name = name;
	this.age = age;
	this.salary = salary;
}


	public String getName() {
	return name;
}


  public void setName(String name) {
	this.name = name;
  }


  public int getAge() {
	return age;
  }


  public void setAge(int age) {
	this.age = age;
  }


  public double getSalary() {
	return salary;
  }
 

  public void setSalary(double salary) {
	this.salary = salary;
  }
  @Override
  public String toString() {
	  return name+age+salary;
  }


	@Override
	public int compareTo(Employe o) {
		if(this.age>o.age) {
			return 1;
		}
		else if (this.age<o.age) {
			return -3;
		}
		else {
			return 0;
		}
	}
	
}
