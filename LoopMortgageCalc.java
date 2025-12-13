// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package project;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class LoopMortgageCalc {
   public LoopMortgageCalc() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Criminal record (true/false): ");
      boolean var2 = var1.nextBoolean();
      if (var2) {
         System.out.println("You're not eligible for the loan");
      } else {
         double var3 = 0.0;

         while(true) {
            System.out.print("Enter your Salary: ");
            if (var1.hasNextDouble()) {
               var3 = var1.nextDouble();
               double var5 = 0.0;

               while(true) {
                  System.out.print("Credit Score: ");
                  if (var1.hasNextDouble()) {
                     var5 = var1.nextDouble();
                     double var7 = 0.0;

                     while(true) {
                        System.out.print("Enter loan amount (Principal in BDT): ");
                        if (var1.hasNextDouble()) {
                           var7 = var1.nextDouble();
                           if (!(var5 < 650.0) && !(var7 > var3 * 2.0)) {
                              System.out.println("\n You are eligible for the loan.");
                              double var9 = 0.0;

                              while(true) {
                                 System.out.print("Enter annual interest rate (e.g., 8.5): ");
                                 if (var1.hasNextDouble()) {
                                    var9 = var1.nextDouble();
                                    boolean var11 = false;

                                    while(true) {
                                       System.out.print("Enter loan period (in years): ");
                                       if (var1.hasNextInt()) {
                                          int var23 = var1.nextInt();
                                          double var12 = var9 / 100.0 / 12.0;
                                          int var14 = var23 * 12;
                                          double var15 = var7 * var12 * Math.pow(1.0 + var12, (double)var14) / (Math.pow(1.0 + var12, (double)var14) - 1.0);
                                          double var17 = var15 * (double)var14;
                                          double var19 = var17 - var7;
                                          Locale var21 = Locale.of("en", "BD");
                                          NumberFormat var22 = NumberFormat.getCurrencyInstance(var21);
                                          System.out.println("\n=== Mortgage Summary ===");
                                          PrintStream var10000 = System.out;
                                          String var10001 = var22.format(var7);
                                          var10000.println("Loan Amount: " + var10001);
                                          var10000 = System.out;
                                          var10001 = var22.format(var15);
                                          var10000.println("Monthly Payment: " + var10001);
                                          var10000 = System.out;
                                          var10001 = var22.format(var17);
                                          var10000.println("Total Payment: " + var10001);
                                          var10000 = System.out;
                                          var10001 = var22.format(var19);
                                          var10000.println("Total Interest: " + var10001);
                                          var1.close();
                                          return;
                                       }

                                       System.out.println("Invalid number! Type numerical number . ");
                                       var1.next();
                                    }
                                 }

                                 System.out.println("Invalid number! Type numerical number . ");
                                 var1.next();
                              }
                           } else {
                              System.out.println("You're not eligible for the loan");
                              return;
                           }
                        }

                        System.out.println("Invalid input . Type numerical number !");
                        var1.next();
                     }
                  }

                  System.out.println("Invalid input . Type numerical number !");
                  var1.next();
               }
            }

            System.out.println("Wrong attempt, Type number!");
            var1.next();
         }
      }
   }
}
