package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CellPhone phone = new CellPhone();
        // Prompt user for input and collect cell phone information // serial number
        System.out.print  ("What is the serial number:? ");
        int serialNumber = scanner.nextInt();
        scanner.nextLine();

       // let's print the model
        System.out.print("What model is the phone:? ");
        String model = scanner.nextLine();

        // let's print the carrier
        System.out.print("Who is the carrier:? ");
        String carrier = scanner.nextLine();

        // let's prompt the user for their phone number
        System.out.print("What is the phone number:? ");
        String phoneNumber = scanner.nextLine();

        // let's ask eho is the owner
        System.out.print("Who is the owner? ");
        String owner = scanner.nextLine();

        phone.setOwner(owner);
        phone.dial("855-226-1516");

        // Moved outside the main method
        // Use setters to assign user input to the CellPhone object
        phone.setSerialNumber(serialNumber);
        phone.setModel(model);
        phone.setCarrier(carrier);
        phone.setPhoneNumber(phoneNumber);
        phone.setOwner(owner);


        // Display the cell phone information using getters
        System.out.println("\n--- Cell Phone Info ---");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());


        }


    }
