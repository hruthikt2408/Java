package Basic;
import java.util.*;
public class UserInput {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int id;
		String name;
		float cgpa;
        System.out.println("Enter id");
        id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name");
        name = sc.next();
        System.out.println("Enter cgpa");
        cgpa = sc.nextFloat();
        System.out.println("ID="+id);
        System.out.println("Name="+name);
        System.out.println("cgpa="+cgpa);
        
        
	}

}
