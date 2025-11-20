package TestProject;
import java.util.Scanner;
public class Calculator {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
	System.out.print("Enter Number A: ");
		int a=sc.nextInt();
	System.out.print("Enter Number B: ");
		int b=sc.nextInt();
		
		System.out.println("Choose Your Operation");
		System.out.println("1. Addition");
		System.out.println("2. Substraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Divivsion");
		
		System.out.print("Enter Your Opration: ");
		int option=sc.nextInt();
		int c=0;
		
		
		
		switch(option) {
		case 1:
				c=a+b;
			System.out.println("Addition:"+c);
				break;
				
		case 2:
			c=a-b;
			System.out.println("Substraction:"+c);
			break;
		
		case 3:
			c=a*b;
			System.out.println("Multiplication:"+c);
			break;
		case 4:
			c=a/b;
			System.out.println("Devision:"+c);
		}
			
		
		
	
		
		
		
		
	}

}
