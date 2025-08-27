/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bagaprelim1;

import java.util.Scanner;

/**
 *
 * @author PC 36
 */
public class Bagaprelim1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Scanner sc = new Scanner(System.in);
       
        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = sc.nextDouble();

        double interest = (principal * rate) / 100;

        System.out.printf("Interest for one year: %.2f\n", interest);
    }
    
}
       
    