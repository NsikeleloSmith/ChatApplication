
package com.mycompany.chatapplication;

import java.util.Scanner;

public class ChatApplication {

    public static void main(String[] args) {

        // Create Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        System.out.println("*************************************************");
        System.out.println(" Welcome user please enter the following details ");
        System.out.println("*************************************************");

        // Collecting the user details
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter your username: ");
        String username = scanner.nextLine();

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        System.out.print("Enter your phone number: ");
        String phoneNumber = scanner.nextLine();

        // Creating the Login object using constructor
        Login login = new Login(firstName, lastName, username, password, phoneNumber);

        // Username validation
        if (login.checkUsernameComplexity(username)) {
            System.out.println("Username is correctly formatted");
        } else {
            System.out.println("Username is not correctly formatted");
        }

        // Password validation
        if (login.checkPasswordComplexity(password)) {
            System.out.println("Password is correctly formatted");
        } else {
            System.out.println("Password is not correctly formatted");
        }

        // Phone number validation
        if (login.checkPhoneNumberComplexity(phoneNumber)) {
            System.out.println("Phone number is correctly formatted");
        } else {
            System.out.println("Phone number is not correctly formatted");
        }

        // Register user
        String registrationStatus = login.registerUser(username, password, phoneNumber);
        System.out.println("Registration: " + registrationStatus);

        //checking if the registration is successsful before log in
        if (registrationStatus.equals("Registered successfully")) {

            System.out.println("*****************");
            System.out.println(" LOGIN ");
            System.out.println("*****************");

            System.out.print("Enter username to login: ");
            String loginUsername = scanner.next();

            System.out.print("Enter password to login: ");
            String loginPassword = scanner.next();

            boolean loginSuccessful = login.loginUser(loginUsername, loginPassword);
            System.out.println(login.returnLoginStatus(loginSuccessful));

        } else {
            System.out.println("Registration unsuccessful! Please ensure all requirements are met.");
        }
    }
}
