package collectionlist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Studentob {

	public static void main(String[] args) {
		Student stud=new Student("Alan",12,6,12002);
		Student stud1=new Student("Ziyan",15,10,12004);
		Student stud2=new Student("Manu",18,12,12001);
		Student stud3=new Student("Rayan",8,4,12003);
		Student stud4=new Student("Sonia",14,9,12005);
		
		
		List<Student> list=new ArrayList();
		list.add(stud);
		list.add(stud1);
		list.add(stud2);
		list.add(stud3);
		list.add(stud4);
		
		int num=0;
		Scanner select=new Scanner(System.in);
		 
		while(num!=7){
			
		
		System.out.println(1 +" Add Student details");
		System.out.println(2 +" Remove Student details");
		System.out.println(3 +" View Student details");
		System.out.println(4 + " View by Name ");
		System.out.println(5 + " Sort by Name ");
		System.out.println(6 + " Sort by id");
		System.out.println(7 +" Exit");
		System.out.println("Enter your choice : ");
		 num=select.nextInt();
		
		
		switch(num) {
		 
		case 1 : {
			System.out.println("Enter the Name : ");
			String name=select.next();
			System.out.println("Enter the age : ");
			int age=select.nextInt();
			System.out.println("Enter the standar od Student : ");
			int std =select.nextInt();
			System.out.println("Eneter the id of the Student : ");
			int id=select.nextInt();
			Student stude5=new Student(name,age,std,id);
			list.add(stude5);
			break;
			
		}
		/////
		case 2 : {
			System.out.println("Enter the id to remove Student  : ");
			int id1=select.nextInt();
				Iterator<Student> it=list.iterator();
				while(it.hasNext()) {
					if(id1==it.next().getId()) {
						it.remove();
					}
				}
			break;
		}
		/////
		
		case 3 : {
			for( Student data2 : list) {
				System.out.println(data2);
			}
			break;
		}
		
		case 4 :{
			System.out.println("Enter the Student name : ");
			String name2=select.next();
			for(Student data : list) {
				if(name2.equals(data.getName())) {
					System.out.println(data);
				}
			}	
			break;
		}
		case 5 : {
			Collections.sort(list, new Studnamesort());
			System.out.println(list);
			break;
		}
		case 6 : {
			Collections.sort(list,new Studsortid());
			System.out.println(list);
			break;
		}
		
		case 7 : {
			System.out.println("Exit");
			break;
		}
		
		default:{
			System.out.println("No such option");
		}
			break;
		} 
		
		}
		
	}

	}
		
		
		
		
		
		
		
		
		
	
























