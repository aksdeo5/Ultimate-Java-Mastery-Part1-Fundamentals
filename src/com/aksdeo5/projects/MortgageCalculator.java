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
    System.out.println();

    double mortgagePayment = calculateMortgage(principal, anualRatePercent, periodInYears);
    System.out.println("MORTGAGE");
    System.out.println("--------");
    System.out.println(String.format("Monthly Payment: %s",
        NumberFormat.getCurrencyInstance(Locale.US).format(mortgagePayment)));
    System.out.println();

    System.out.println("PAYAMENT SCHEDULE");
    System.out.println("-----------------");
    for (short i = 1; i <= periodInYears * 12; i++) {
      double balance = calculateBalance(principal, anualRatePercent, periodInYears, i);
      System.out.println(NumberFormat.getCurrencyInstance(Locale.US).format(balance));
    }
    System.out.println();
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
    double mortgagePayment = p * ((r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1));

    return mortgagePayment;
  }

  private static double calculateBalance(int principal, float anualRatePercent, byte periodInYears,
      short numberOfInstallmentsPaid) {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)
    final short i = numberOfInstallmentsPaid;

    // Remaining Loan BLance calculation formula
    double balance = p * (Math.pow(1 + r, n) - Math.pow(1 + r, i)) / (Math.pow(1 + r, n) - 1);

    return balance;
  }

}
