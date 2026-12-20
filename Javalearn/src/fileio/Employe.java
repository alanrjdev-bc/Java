package fileio;

import java.io.Serializable;

public class Employe implements Serializable  {
  String name;
  transient int age;
  
  
  public Employe(String name, int age) {
	super();
	this.name = name;
	this.age = age;
  }


  @Override
  public String toString() {
	return "Employe [name=" + name + ", age=" + age + "]";
  }
  
 
}
