package jour01.job02;

import java.util.Scanner;

public class Job02{
    public static void main (String[] args){
        System.out.println("What is your name ? ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();


       System.out.println("Bonjour, " + name);
    }
}
