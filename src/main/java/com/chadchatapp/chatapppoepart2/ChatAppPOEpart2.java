/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.chadchatapp.chatapppoepart2;

import java.util.Scanner;

public class ChatAppPOEpart2 {

    // Variables
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    //Default Constructor
    public ChatAppPOEpart2() {
        this.firstName       = "";
        this.lastName        = "";
        this.username        = "";
        this.password        = "";
        this.cellPhoneNumber = "";
    }

    // Parameterised Constructor
    public ChatAppPOEpart2(String firstName, String lastName, String username,
                           String password, String cellPhoneNumber) {
        this.firstName       = firstName;
        this.lastName        = lastName;
        this.username        = username;
        this.password        = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    //VALIDATION METHODS

    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password.length() < 8) return false;

        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))           hasUpper   = true;
            else if (Character.isDigit(c))          hasDigit   = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber.matches("^\\+27\\d{9}$");
    }

    //REGISTRATION

    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username contains an "
                 + "underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at "
                 + "least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number is incorrectly formatted or does not contain international code; please "
                 + "correct the number and try again.";
        }
        return "Username successfully captured.\n"
             + "Password successfully captured.\n"
             + "Cell phone number successfully added.";
    }

    //LOGIN

    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    //Getter for firstname
    public String getFirstName() {
        return firstName;
    }

    //Getter for lastname
    public String getLastName() {
        return lastName;
    }

    //Main

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n==========================================");
        System.out.println("        Welcome to the Chat Application   ");
        System.out.println("==========================================");

        //Registration

        System.out.println("-- Register a New Account ---");

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter a username (must contain _ and be max 5 characters): ");
        String username = scanner.nextLine();

        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        System.out.print("Enter your cell phone number with country code (e.g. +27838968976): ");
        String cellPhoneNumber = scanner.nextLine();

        ChatAppPOEpart2 newUser = new ChatAppPOEpart2(
                firstName, lastName, username, password, cellPhoneNumber);

        String registrationResult = newUser.registerUser();
        System.out.println("\n" + registrationResult);

        boolean registrationSuccess = newUser.checkUserName()
                                   && newUser.checkPasswordComplexity()
                                   && newUser.checkCellPhoneNumber();

        if (!registrationSuccess) {
            System.out.println("Registration failed. Please fix the errors and try again.");
            scanner.close();
            return;
        }

        //LOGIN LOOP

        System.out.println("-- Login to Your Account ---");

        boolean loggedIn = false;

        while (!loggedIn) {

            System.out.print("Enter your username: ");
            String loginUsername = scanner.nextLine();

            System.out.print("Enter your password: ");
            String loginPassword = scanner.nextLine();

            String loginResult = newUser.returnLoginStatus(loginUsername, loginPassword);
            System.out.println("\n" + loginResult);

            // Check if login was successful
            if (newUser.loginUser(loginUsername, loginPassword)) {
                loggedIn = true;
            } else {
                System.out.println("Please try again.");
            }
        }

        //menu for the app

        System.out.println("Welcome to ChatAPP.");

        // Ask user how many messages they want to send
        System.out.print("How many messages would you like to send? ");
        int numMessages = Integer.parseInt(scanner.nextLine().trim());

        // Create the Message handler
        Messages messageHandler = new Messages();

        boolean running = true;

        while (running) {

            // Show the menu
            System.out.println("--- ChatAPP Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {

                //Send messages up to the number the user chose
                int messagesSentSoFar = messageHandler.returnTotalMessages();

                if (messagesSentSoFar >= numMessages) {
                    System.out.println("You have already sent all " + numMessages + " messages.");
                } else {

                    int remaining = numMessages - messagesSentSoFar;
                    System.out.println("You can still send " + remaining + " message(s).");

                    //Get message details
                    System.out.print("Enter recipient cell number (max 10 characters, with code): ");
                    String recipientCell = scanner.nextLine().trim();

                    System.out.print("Enter your message (max 250 characters): ");
                    String messageText = scanner.nextLine().trim();

                    // Use the sentMessage method 
                    String result = messageHandler.sentMessage(recipientCell, messageText, scanner);
                    System.out.println(result);

                    // Print the message details 
                    System.out.println(messageHandler.printMessages());
                }

            } else if (choice.equals("2")) {

                //Coming Soon
                System.out.println("Coming Soon.");

            } else if (choice.equals("3")) {

                running = false;
                System.out.println("Goodbye!");

            } else {
                System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        //Show total messages sent at the end
        System.out.println("Total messages sent: " + messageHandler.returnTotalMessages());

        System.out.println("==========================================");
        System.out.println("      Thank you for using ChatApp    ");
        System.out.println("==========================================");

        scanner.close();
    }
}