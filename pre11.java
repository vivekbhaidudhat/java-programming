import java.util.*;
class pre11{
	public static void main(String args[]){
		Scanner ob = new Scanner(System.in);
		int arr[]=new int[10];
		
		for(int v=0; v<arr.length ; v++){
			arr[v]=ob.nextInt();
		}
		
		Arrays.sort(arr);
		System.out.println("--------all value in ascending--------");
		for(int k : arr){
			System.out.println(k);
		}
	}
}