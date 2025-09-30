package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculatorApp {
    public static void main() {
        Scanner input = new Scanner(System.in);

        // pickup date
        System.out.println("What day (1–30) do you want to pick up?");
        int pickupDay = input.nextInt();

        // number of days rented
        System.out.println("How many days would you like to rent our vehicle for?");
        int rentalDays = input.nextInt();

        //agreement
        System.out.printf("Rental Agreement: 'You vow to return the vehicle in %d days'%n", rentalDays);
        String signatureAgreement = input.nextLine();
        System.out.print("Signature Here: X___");
        String signatureHere = input.nextLine();

        // optional server
        System.out.printf("Would you like an electronic toll tag at $3.95/day? (yes/no)%n");
        boolean tollTag = input.next().equalsIgnoreCase("yes");

        System.out.printf("Need a a GPS at the low rate of $2.95/day? (yes/no)%n");
        boolean gps = input.next().equalsIgnoreCase("yes");

        System.out.printf("Do you want roadside assistance at only $3.95/day? (yes/no)%n");
        boolean roadside = input.next().equalsIgnoreCase("yes");

        // Ask for age
        System.out.println("What is your age?");
        int age = input.nextInt();

        // create a base pay
        double basePrice = 29.99 * rentalDays;

        // add optional services
        if (tollTag) basePrice += 3.95 * rentalDays;
        if (gps) basePrice += 2.95 * rentalDays;
        if (roadside) basePrice += 3.95 * rentalDays;

        // Age surcharge if under 25
        if (age < 25) {
            basePrice *= 1.30; // 30% surcharge
        }

        System.out.printf("Your estimated total for renting our vehicle for " + rentalDays + " day(s) is going to be $%.2f", basePrice);

        input.close();
    }
}