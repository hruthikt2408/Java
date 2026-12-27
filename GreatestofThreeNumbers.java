package Basic;
import java.util.Scanner;
public class GreatestofThreeNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter first value");
		a = sc.nextInt();
		System.out.println("Enter second value");
		b = sc.nextInt();
		System.out.println("Enter third  value");
		c = sc.nextInt();
		if (a>b) {
			if (a>c)
				System.out.println("First term is great");
			else 
				System.out.println("Third term is Greatest ");
			
		}
		else {	
		if (b>c)
			System.out.println("Second term is Greatest");
		else
			System.out.println("Third term is Greatest");
		}
	}

}
