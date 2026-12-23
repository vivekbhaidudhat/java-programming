import java.util.*;
class pre13{
	public static void main(String args[]){
		Scanner ob=new Scanner(System.in);
		int num;
		num=ob.nextInt();
		if(num == 0)
			System.out.println("number is " + num);
		else if(num < 0)
			System.out.println("number is negitive : " + num);
		else
			System.out.println("number is positive : " + num);
			
	} 
}