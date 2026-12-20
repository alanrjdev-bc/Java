package array;

public class Among {

	public static void main(String[] args) {
		int largest=0;
		int smallest=0;
		int arr[]=new int[5];
		arr[0]=1;
		arr[1]=2;
		arr[2]=30;
		arr[3]=4;
		arr[4]=5;
		for(int i=0;i<arr.length;i++) {
			int temp=arr[i];
			if(temp>largest) {
				largest=temp;
			}
			
		}
		System.out.println(smallest);
		System.out.println(largest);

	}

}
