package com.aksdeo5.projects;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class MortgageCalculator {

  private static Scanner scanner = new Scanner(System.in);

  public static void run() {
    int principal = (int) promptUser("Principal", 1_000, 1_000_000);
    float anualRatePercent = (float) promptUser("Rate (Annual %)", 1, 30);
    byte periodInYears = (byte) promptUser("Period (Years)", 1, 30);

    double mortgagePayment = calculateMortgage(principal, anualRatePercent, periodInYears);

    System.out.println(String.format("Mortgage Payment: %s",
        NumberFormat.getCurrencyInstance(Locale.US).format(mortgagePayment)));
  }

  private static double promptUser(String prompt, double min, double max) {
    double value;
    while (true) {
      System.out.print(String.format("%s: ", prompt));
      value = Double.parseDouble(scanner.nextLine());
      if (value >= min && value <= max)
        break;
      System.out.println(String.format("Enter a number between %s and %s", min, max));
    }
    return value;
  }

  private static double calculateMortgage(int principal, float anualRatePercent, byte periodInYears) {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)

    // Mortgage Payment calculation formula
    double mortgagePayment = p * (r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);

    return mortgagePayment;
  }

}
