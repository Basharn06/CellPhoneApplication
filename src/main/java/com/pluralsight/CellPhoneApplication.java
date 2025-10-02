package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create a new CellPhone object using the parameterless constructor
        CellPhone phone = new CellPhone();

        //  Ask user for info and use setters to update values
        System.out.print("What is the serial number? ");
        phone.setSerialNumber(input.nextInt());
        input.nextLine(); // clear enter key

        System.out.print("What model is the phone? ");
        phone.setModel(input.nextLine());

        System.out.print("Who is the carrier? ");
        phone.setCarrier(input.nextLine());

        System.out.print("What is the phone number? ");
        phone.setPhoneNumber(input.nextLine());

        System.out.print("Who is the owner of the phone? ");
        phone.setOwner(input.nextLine());

        //  Print all phone info using getters
        System.out.println("\n--- 📱 Phone Information ---");
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());

        input.close();
    }
}
