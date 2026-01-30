/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.skmotorsauction;

import java.util.Scanner;

/**
 *
 * @author VALENTINE BIRUNGI
 */
public class SKMotorsAuction {

public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
        System.out.println("SK Motors - Vehicle Auction System");

        // Vehicle details
        System.out.print("Enter Vehicle Registration Number: ");
        String regNumber = scanner.nextLine().trim();

        System.out.print("Enter Vehicle Cost (UGX): ");
        double cost = scanner.nextDouble();

        System.out.print("Enter Expenses incurred (UGX): ");
        double expenses = scanner.nextDouble();

        System.out.print("Enter any remaining balance/loan on vehicle (UGX): ");
        double balance = scanner.nextDouble();

        double totalCost = cost + expenses;

        // Bidders
        String winnerName = "";
        double highestBid = -1;
        scanner.nextLine(); // consume newline

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nBidder " + i + ":");
            System.out.print("  Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("  Bid Amount (UGX): ");
            double bid;
            try {
                bid = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid bid! Skipped.");
                scanner.nextLine();
                continue;
            }
            scanner.nextLine(); // consume newline

            if (bid > highestBid) {
                highestBid = bid;
                winnerName = name;
            }
        }

        // Result
        System.out.println("\n===== AUCTION RESULT =====");
        System.out.println("Vehicle: " + regNumber);
        System.out.println("Cost: " + cost + " | Expenses: " + expenses + " | Total Cost: " + totalCost);
        System.out.println("Highest Bidder: " + winnerName + " with UGX " + highestBid);

        double finalPaid = highestBid; // assume clears balance
        double profitLoss = finalPaid - totalCost - balance;

        if (profitLoss > 0) {
            System.out.printf("Profit made: UGX %.2f%n", profitLoss);
        } else if (profitLoss < 0) {
            System.out.printf("Loss incurred: UGX %.2f%n", -profitLoss);
        } else {
            System.out.println("Break-even: No profit or loss.");
        }
    }
    }
}
