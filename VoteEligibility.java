package Basic;
import java.util.Scanner;
public class VoteEligibility {
 
	public static void main(String[] args) {
	  
		Scanner sc = new Scanner(System.in);
		int a;
		System.out.println("Enter Your age");
		a = sc.nextInt();
		if (a>=18)
			System.out.println("You are eligible to vote");
		else 
			System.out.println("You are not eligiible to vote");
		sc.close();
		
	}
	
}
