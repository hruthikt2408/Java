package Basic;

import java.util.Scanner;

public class VoteDLSeniorCitizen {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        System.out.println("Enter Your age");
        a = sc.nextInt();

        if (a >= 60) {
            System.out.println("You are eligible to vote");
            System.out.println("You are eligible to have Driving License");
            System.out.println("You are a Senior citizen");
        } else if (a >= 18) {
            System.out.println("You are eligible to vote");
            System.out.println("You are eligible to have Driving License");
            System.out.println("You are not a Senior citizen");
        } else {
            System.out.println("You are not eligible to vote or have a Driving License");
        }
        
        
    }
}