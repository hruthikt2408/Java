package Basic;
import java.util.Scanner;
public class arthemeticOperaters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,b;
		System.out.println("Enter a");
		a = sc.nextInt();
		System.out.println("Enter b");
		b = sc.nextInt();
		System.out.println("Addition: "+(a+b));
		System.out.println("Multipication: "+(a*b));
		System.out.println("Subtraction: "+(a-b));
		System.out.println("Division: "+(a/b));
		sc.close();

	}

}
