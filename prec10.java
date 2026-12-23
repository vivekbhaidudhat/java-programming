import java.util.*;
class prec10{
	public static void main(String args[]){
		Scanner ob = new Scanner(System.in);
		int arr[]=new int[5];
		
		for(int v=0; v<5 ; v++){
			arr[v]=ob.nextInt();
		}
		
		Arrays.sort(arr);
		
		int first =arr.length-1;
		int second =arr.length-2;
		int third =arr.length-3;
		
		System.out.println("frist big num : " + arr[first]);
		System.out.println("second big num : " + arr[second]);
		System.out.println("therd big num : " + arr[third]);
	}
}