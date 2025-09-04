package com.aksdeo5.projects;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class MortgageCalculator {

  public static void run() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Principal: ");
    int principal = scanner.nextInt();

    System.out.print("Rate (Annual %): ");
    float anualRatePercent = scanner.nextFloat();

    System.out.print("Period (Years): ");
    byte periodInYears = scanner.nextByte();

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
