package collectionlist;

public class Student {
	private String name;
	private int age;
	private int std;
	private int id;

	public Student(String name, int age, int std,int id) {
		this.name = name;
		this.age = age; 
		this.std = std;
		this.id=id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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
 
	public int getStd() {
		return std;
	}

	public void setStd(int std) {
		this.std = std;
	}
	
	@Override
	public String toString() { 
		return name+age+std+id;
	}
 
}
