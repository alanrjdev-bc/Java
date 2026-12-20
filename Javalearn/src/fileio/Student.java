package fileio;

import java.io.Serializable;

public class Student implements Serializable {
	String name;
	transient int id;
	int std;
	double height;
	String place;
	
	public Student(String name, int id, int std, float height, String place) {
		super();
		this.name = name;
		this.id = id;
		this.std = std;
		this.height = height;
		this.place = place;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", std=" + std + ", height=" + height + ", place=" + place
				+ "]";
	}
	
	
	
	

}
