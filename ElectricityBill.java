package Basic;
import java.util.Scanner;
public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,units=0,bill=0;
		System.out.println("Enter units");
		units = sc.nextInt();
		if (units<=100) {
			bill = units*2;
			
			}
		else if (units <= 200) {
			bill = (100*2)  + ((units-100)* 3);
			
		}
		else if (units <= 300) {
			bill = (100*2) + (100*3) + ((units-200)* 5);
			
		
	}
		else {
			bill = (100*2) + (100*3) + (100*5) + ((units-300)* 7);
			
			}
		System.out.println("Bill="+bill);
			
		
	}
	

}
