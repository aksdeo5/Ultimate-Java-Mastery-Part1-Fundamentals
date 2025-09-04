package com.aksdeo5.projects;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class MortgageCalculator {

  public static void run() {
    Scanner scanner = new Scanner(System.in);

    int principal;
    float anualRatePercent;
    byte periodInYears;

    while (true) {
      System.out.print("Principal: ");
      principal = scanner.nextInt();
      if (principal >= 1_000 && principal <= 1_000_000)
        break;
      System.out.println("Enter a number between 1,000 and 1,000,000.");
    }

    while (true) {
      System.out.print("Rate (Annual %): ");
      anualRatePercent = scanner.nextFloat();
      if (anualRatePercent > 0 && anualRatePercent <= 30)
        break;
      System.out.println("Enter a number greater than 0 and less than or equal to 30.");
    }

    while (true) {
      System.out.print("Period (Years): ");
      periodInYears = scanner.nextByte();
      if (periodInYears >= 1 && periodInYears <= 30)
        break;
      System.out.println("Enter a number between 1 and 30.");
    }

    scanner.close();

    double mortgagePayment = getMortgage(principal, anualRatePercent, periodInYears);
    System.out
        .println("Mortgage Payment: " + NumberFormat.getCurrencyInstance(Locale.US).format(mortgagePayment));
  }

  private static double getMortgage(int principal, float anualRatePercent, byte periodInYears) {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)

    // Mortgage Payment calculation formula
    double mortgagePayment = p * ((r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1));

    return mortgagePayment;
  }

}
