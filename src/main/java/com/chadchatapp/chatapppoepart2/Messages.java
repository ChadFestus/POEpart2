/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chadchatapp.chatapppoepart2;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author chadl
 */

public class Messages {

    //variables
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String messageText;
    private String messageHash;

   
    //Arrays
    private static ArrayList<String> sentMessagesList    = new ArrayList<>();
    private static ArrayList<String> storedMessagesList  = new ArrayList<>();
    private static int totalMessagesSent                 = 0;

    // Default Constructor
    public Messages() {
        this.messageID       = "";
        this.numMessagesSent = 0;
        this.recipient       = "";
        this.messageText     = "";
        this.messageHash     = "";
    }

    // Parameterised Constructor
    public Messages(String recipient, String messageText) {
        this.recipient       = recipient;
        this.messageText     = messageText;
        this.messageID       = generateMessageID();
        this.numMessagesSent = totalMessagesSent;
        this.messageHash     = createMessageHash();
    }

    public Messages(String string, String test_message, int i) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    //makes a 10-digit message ID

    private String generateMessageID() {
        // Creates a random 10-digit number as a String
        Random random       = new Random();
        long   randomNumber = (long)(random.nextDouble() * 9000000000L) + 1000000000L;
        return String.valueOf(randomNumber);
    }

    
    //Makes sure the ID is no longer than 10 characters long

    public boolean checkMessageID() {
      boolean isValid = messageID.length() <= 10;
        return isValid;
    }

    // checks if user is valid and checck the number

    public String checkRecipientCell() {

        boolean countrycodeFormat = recipient.matches("^\\+27\\d{9}$");
        boolean localFormat= recipient.matches("^0\\d{9}$");
        if (countrycodeFormat || localFormat) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain "
                 + "an international code. Please correct the number and try again.";
        }
    }

    //hash for message

    public String createMessageHash() {

        // first 2 letters
        String firstTwoOfID = "";
        if (messageID.length() >= 2) {
            firstTwoOfID = messageID.substring(0, 2);
        } else {
            firstTwoOfID = messageID;
        }

        //split into first and last word
        String trimmedMessage = messageText.trim();
        String[] words        = trimmedMessage.split("\\s+");

        String firstWord = "";
        String lastWord  = "";

        if (words.length == 1) {
            // Only one word, it is both first and last
            firstWord = words[0];
            lastWord  = words[0];
        } else if (words.length > 1) {
            firstWord = words[0];
            lastWord  = words[words.length - 1];
        }

        //Build the hash
        String hash = firstTwoOfID + ":" + numMessagesSent + ":" + firstWord + lastWord;

        //Uppercase
        hash = hash.toUpperCase();

        return hash;
    }

    

    public String sentMessage(String recipientCell, String messageText, java.util.Scanner scanner) {

        //Checks the length
        if (messageText.length() > 250) {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess
                 + "; please reduce the size.";
        }

        //Checks the recipient cell number
        this.recipient    = recipientCell;
        this.messageText  = messageText;
        this.messageID    = generateMessageID();
        this.numMessagesSent = totalMessagesSent;
        this.messageHash  = createMessageHash();

        // Check the recipient
        String cellCheck = checkRecipientCell();
        if (!cellCheck.equals("Cell phone number successfully captured.")) {
            return cellCheck;
        }

        // Check the message ID
        if (!checkMessageID()) {
            return "Message ID is invalid.";
        }

        // Show the user the options
        System.out.println("\nMessage Details:");
        System.out.println("Message ID   : " + messageID);
        System.out.println("Message Hash : " + messageHash);
        System.out.println("Recipient    : " + recipient);
        System.out.println("Message      : " + messageText);
        System.out.println("\nWhat would you like to do?");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Choose: ");

        String userChoice = scanner.nextLine().trim();

        if (userChoice.equals("1")) {

            // Add to sent list and counter
            totalMessagesSent = totalMessagesSent + 1;
            sentMessagesList.add("Message ID: "   + messageID
                               + " | Hash: "      + messageHash
                               + " | Recipient: " + recipient
                               + " | Message: "   + messageText);
            return "Message successfully sent.";

        } else if (userChoice.equals("2")) {

            //press 0 to delete
            System.out.print("Press 0 to delete the message: ");
            String pressZero = scanner.nextLine().trim();

            if (pressZero.equals("0")) {
                return "Press 0 to delete the message.";
            } else {
                return "Message was not deleted.";
            }

        } else if (userChoice.equals("3")) {

            //It stores the message 
            storedMessagesList.add("Message ID: "   + messageID
                                 + " | Hash: "      + messageHash
                                 + " | Recipient: " + recipient
                                 + " | Message: "   + messageText);
            return "Message successfully stored.";

        } else {
            return "Invalid choice. Message was not sent.";
        }
    }

    
    //Returns all messages sent while the program is running

    public String printMessages() {

        if (sentMessagesList.isEmpty()) {
            return "No messages have been sent yet.";
        }

        //it builds a string with all sent messages
        String result = "\n--- All Sent Messages ---\n";

        for (int i = 0; i < sentMessagesList.size(); i++) {
            int displayNumber = i + 1;
            result = result + displayNumber + ") " + sentMessagesList.get(i) + "\n";
        }

        return result;
    }

   // Returns the total number of messages sent

    public int returnTotalMessages() {
        return totalMessagesSent;
    }

    
    //Stores the message information into a JSON file

    public String storeMessage() {

    //Build the JSON string
    String jsonMessage = "{"
            + "\"messageID\": \""     + messageID     + "\", "
            + "\"recipient\": \""     + recipient     + "\", "
            + "\"messageText\": \""   + messageText   + "\", "
            + "\"messageHash\": \""   + messageHash   + "\", "
            + "\"numMessagesSent\": " + numMessagesSent
            + "}";

    //Write to a JSON file
    try {
        java.io.FileWriter fileWriter = new java.io.FileWriter("storedMessages.json", true);
        fileWriter.write(jsonMessage + "\n");
        fileWriter.close();
    } catch (java.io.IOException e) {
        return "Error storing message: " + e.getMessage();
    }

    return jsonMessage;
}

    //getter for junit

    public String getMessageID() {
      return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageText() {
        return messageText;
    }

    public String getMessageHash() {
        return messageHash;  }
}