/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkgfinal.coding.task;

import java.math.BigInteger;
import java.util.Scanner;
/**
 *
 * @author THIS
 */
public class FINALCODINGTASK {

    /**
     * @param args the command line arguments
     */
        public static void main(String[] args) {
           Scanner input = new Scanner(System.in);
           
          
        System.out.println("========================================");
        System.out.println(" DIGITAL LOGIC NUMBER SYSTEM CONVERTER");
        System.out.println("========================================");

        // STEP 1: SELECT NUMBER SYSTEM
        int choice = 0;
        int attempts = 0;

        while (attempts < 3) {

            System.out.println("\nSELECT NUMBER SYSTEM:");
            System.out.println("[1] Binary");
            System.out.println("[2] Octal");
            System.out.println("[3] Decimal");
            System.out.println("[4] Hexadecimal");
            System.out.print("\nEnter your choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();

                if (choice >= 1 && choice <= 4) {
                    break;
                }
            } else {
                input.next();
            }

            attempts++;
            System.out.println("Invalid choice! Attempts left: "
                    + (3 - attempts));
        }

        if (choice < 1 || choice > 4) {
            System.out.println("Too many invalid attempts. Program stopped.");
            input.close();
            return;
        }

        int base;

        switch (choice) {
            case 1: base = 2; break;
            case 2: base = 8; break;
            case 3: base = 10; break;
            default: base = 16; break;
        }

        // STEP 2: ENTER NUMBER
        String number = null;
        attempts = 0;

        while (attempts < 3) {

            System.out.print("\nEnter your number: ");
            String enteredNumber = input.next();

            try {
                new BigInteger(enteredNumber, base);
                number = enteredNumber;
                break;
            } catch (NumberFormatException e) {
                attempts++;
                System.out.println("Invalid number! Attempts left: "
                        + (3 - attempts));
            }
        }

        if (number == null) {
            System.out.println("Too many invalid attempts. Program stopped.");
            input.close();
            return;
        }

        // STEP 3: SELECT BIT WIDTH
        int bits = 0;
        attempts = 0;

        while (attempts < 3) {

            System.out.print("\nSelect bit width (8 or 16): ");

            if (input.hasNextInt()) {
                bits = input.nextInt();

                if (bits == 8 || bits == 16) {
                    break;
                }
            } else {
                input.next();
            }

            attempts++;
            System.out.println("Invalid bit width! Attempts left: "
                    + (3 - attempts));
        }

        if (bits != 8 && bits != 16) {
            System.out.println("Too many invalid attempts. Program stopped.");
            input.close();
            return;
        }

        // STEP 4: CREATE CONVERTER OBJECT
        NumberSystemConverter converter =
                new NumberSystemConverter(number, base, bits);

        BigInteger decimal = converter.toDecimal();

        // STEP 5: DISPLAY CONVERSION RESULTS
        System.out.println("\n========================================");
        System.out.println("           CONVERSION RESULTS");
        System.out.println("========================================");

        System.out.println("Original Input : " + number);
        System.out.println("Decimal        : " + converter.convertToBase(10));
        System.out.println("Binary         : " + converter.getBinary());
        System.out.println("Octal          : " + converter.getOctal());
        System.out.println("Hexadecimal    : " + converter.getHexadecimal());

        // STEP 6: TWO'S COMPLEMENT
        System.out.println("\n========================================");
        System.out.println("           TWO'S COMPLEMENT");
        System.out.println("========================================");

        System.out.println("Bit Width: " + bits);
        System.out.println("Result: " + converter.getTwosComplement(bits));

        // STEP 7: OVERFLOW CHECKER
        System.out.println("\n========================================");
        System.out.println("           OVERFLOW CHECKER");
        System.out.println("========================================");

        for (int width : new int[]{8, 16}) {

            System.out.println("\n" + width + "-BIT SIGNED INTEGER");

            System.out.println("Minimum: "
                    + converter.getMinimumValue(width));

            System.out.println("Maximum: "
                    + converter.getMaximumValue(width));

            if (converter.fitsSignedRange(decimal, width)) {
                System.out.println("Status: PASS - No Overflow");
            } else {
                System.out.println("Status: FAIL - Overflow Detected");
            }
        }

        // STEP 8: PARAMETRIC SWEEP
        System.out.println("\n========================================");
        System.out.println("             PARAMETRIC SWEEP");
        System.out.println("========================================");

        BigInteger[] values = converter.generateSweepValues();

        System.out.printf("%-12s %-12s %-12s%n",
                "Decimal", "8-bit", "16-bit");

        System.out.println("------------------------------------");

        for (BigInteger value : values) {

            String status8 = converter.fitsSignedRange(value, 8)
                    ? "PASS" : "OVERFLOW";

            String status16 = converter.fitsSignedRange(value, 16)
                    ? "PASS" : "OVERFLOW";

            System.out.printf("%-12s %-12s %-12s%n",
                    value, status8, status16);
        }

        System.out.println("\n========================================");
        System.out.println("          PROGRAM COMPLETED!");
        System.out.println("========================================");

        input.close();
           
        }
}
