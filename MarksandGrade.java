
package Basic;
import java.util.Scanner;

public class MarksandGrade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c, d, e, mrks=0, per=0;

        System.out.println("First Subject Marks");
        a = sc.nextInt();

        System.out.println("Second Subject Marks");
        b = sc.nextInt();

        System.out.println("Third Subject Marks");
        c = sc.nextInt();

        System.out.println("Fourth Subject Marks");
        d = sc.nextInt();

        System.out.println("Fifth Subject Marks");
        e = sc.nextInt();

        mrks = a + b + c + d + e;

        per = (mrks * 100) / 500;

        System.out.println("Total Marks: "+mrks);

        if (per >= 90)
            System.out.println("Grade A");
        else if (per >= 80 && per < 90)
            System.out.println("Grade B");
        else if (per >= 70 && per < 80)
            System.out.println("Grade C");
        else if (per >= 60 && per < 70)
            System.out.println("Grade D");
        else if (per >= 50 && per < 60)
            System.out.println("Grade E");
        else
            System.out.println("Fail");

        sc.close();
    }
}
