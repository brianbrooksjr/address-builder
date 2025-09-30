package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Declare variables
        String fullName;
        String billingStreet, billingCity, billingState, billingZip;
        String shippingStreet, shippingCity, shippingState, shippingZip;

        // Create a StringBuilder to hold the address information
        StringBuilder addressInfo = new StringBuilder();

        // Prompt for full name
        System.out.print("Enter your full name: ");
        fullName = scanner.nextLine();
        addressInfo.append(fullName).append("\n");

        // Prompt for billing address
        System.out.println("Enter your billing address:");
        System.out.print("Street: ");
        billingStreet = scanner.nextLine();
        System.out.print("City: ");
        billingCity = scanner.nextLine();
        System.out.print("State: ");
        billingState = scanner.nextLine();
        System.out.print("Zip: ");
        billingZip = scanner.nextLine();

        // Append billing address to StringBuilder
        addressInfo.append("Billing Address:\n")
                .append(billingStreet).append("\n")
                .append(billingCity).append(", ").append(billingState).append(" ").append(billingZip).append("\n");

        // Prompt for shipping address
        System.out.println("Enter your shipping address:");
        System.out.print("Street: ");
        shippingStreet = scanner.nextLine();
        System.out.print("City: ");
        shippingCity = scanner.nextLine();
        System.out.print("State: ");
        shippingState = scanner.nextLine();
        System.out.print("Zip: ");
        shippingZip = scanner.nextLine();

        // Append shipping address to StringBuilder
        addressInfo.append("Shipping Address:\n")
                .append(shippingStreet).append("\n")
                .append(shippingCity).append(", ").append(shippingState).append(" ").append(shippingZip).append("\n");

        // Print the complete address information
        System.out.println("\nCustomer Information:");
        System.out.println(addressInfo.toString());

        // Close the scanner
        scanner.close();
    }
}
