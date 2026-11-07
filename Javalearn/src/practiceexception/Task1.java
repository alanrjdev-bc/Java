package practiceexception;

public class Task1 {

	public static void main(String[] args) {
		int arr[]=new int[4];
		try {
		arr[0]=1;
		arr[1]=2;
		arr[2]=3;
		arr[3]=4;
		arr[4]=5;
		arr[5]=6;
		System.out.println(arr);
		}
		catch(ArrayIndexOutOfBoundsException eds) {
			System.out.println(eds);
		}
		System.out.println("Rest of coe work");
	}

}
