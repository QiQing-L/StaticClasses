package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String lastName ="";
        String prefix = "";
        String firstName = "";
        String middleName = "";
        String suffix = "";

        StringBuilder fullName = new StringBuilder();

        Scanner scanner = new Scanner(System.in);

        boolean done = false;

        while (!done){
            System.out.println("Enter your name below. \n" +
                    "Examples of prefix: Prefix: Mr., Mrs., Miss., Dr. etc\n" +
                    "Examples of suffix: Suffix: PhD, Jr, III etc\n" +
                    "'*' must fill slot.");
            System.out.print("Prefix: ");
            prefix = scanner.nextLine().trim();
            System.out.println("*First name: ");
            firstName = scanner.nextLine().trim();
            System.out.println("Middle name: ");
            middleName = scanner.nextLine().trim();
            System.out.println("*Last name: ");
            lastName = scanner.nextLine().trim();
            System.out.println("Suffix: ");
            suffix = scanner.nextLine().trim();

            if (firstName.equalsIgnoreCase("") || lastName.equalsIgnoreCase("")){
                System.out.println("please ensure you have entered both first and last name.");
            }else {
                done = true;
            }
        }

        fullName.append(prefix);
        fullName.append(firstName);
        fullName.append(middleName);
        fullName.append(lastName);
        fullName.append(suffix);

        System.out.println(fullName);






    }
}
