package com.pluralsight;

import java.util.Scanner;

public class StaticClasses {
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
                    "'*' must fill slot. \n");
            System.out.print("Prefix: ");
            prefix = scanner.nextLine().trim();
            System.out.print("*First name: ");
            firstName = scanner.nextLine().trim();
            System.out.print("Middle name: ");
            middleName = scanner.nextLine().trim();
            System.out.print("*Last name: ");
            lastName = scanner.nextLine().trim();
            System.out.print("Suffix: ");
            suffix = scanner.nextLine().trim();

            if (firstName.equalsIgnoreCase("") || lastName.equalsIgnoreCase("")){
                System.out.println("please ensure you have entered both first and last name.");
            }else {
                done = true;
            }
        }

        fullName.append(prefix).append(" ");
        fullName.append(firstName).append(" ");
        fullName.append(middleName).append(" ");
        fullName.append(lastName).append(" ");
        fullName.append(suffix).append(" ");

        System.out.println(fullName);



    }
}
