package collectionlist;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Todo {

	

	public static void main(String[] args) {
		Task obj=new Task("Go to gym", false);
		Task obj1=new Task("Buy grocery", false);
		Task obj2=new Task("Go to play", false);
		
		List<Task> list=new LinkedList();
		list.add(obj);
		list.add(obj1);
		list.add(obj2);
		
	
		
	    
		int num=0;
		while(num!=4) {
			Scanner sc=new Scanner(System.in);
		
			System.out.println(1 +" Add new task");
			System.out.println(2 +" Mark the completed task");
			System.out.println(3 +" Display remaining Task");
			System.out.println(4+ " Exit");
			num=sc.nextInt();
			
		switch(num) {
		
		case 1:{
			System.out.println("Enter new Task : ");
			sc.nextLine();
			String task=sc.nextLine();
			
        	Task obj3=new Task(task,false);
        	list.add(obj3);
			break; 
		}
		
		
		case 2:{
			for(Task data: list) {
				System.out.println(data.getTask());
			}
			System.out.println("Mark completed task : ");
			sc.nextLine();
			String task1=sc.nextLine();
			for(Task data : list) {
				if(task1.equals(data.getTask())) {
				data.setStatus(true);
				System.out.println("Mark as compleated");
				}
				else {
					System.out.println("Not Marked");
				}	
			}
			
			break;
		}
		
		case 3: {
			for(Task data : list) {
				if(data.status==false) {
					System.out.println(data.getTask());
				}
			}
			break;
		}
		
		case 4 : {
			System.out.println("Exit");
			break;
		}
		
		}
		}

	}

}
