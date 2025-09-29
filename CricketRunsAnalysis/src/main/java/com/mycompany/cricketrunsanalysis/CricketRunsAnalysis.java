/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cricketrunsanalysis;
import java.util.Scanner;
/**
 *
 * @author ronel
 */
public class CricketRunsAnalysis {

    public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
        
        //  arrays for batsmen and stadiums
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"KINGSMEAD", "ST GEORGES", "Wanderers"};
        
        //  arrays to store runs for each batsman at each stadium
        int[] kallisRuns = new int[3];    // Runs for Jacques Kallis at 3 stadiums
        int[] amlaRuns = new int[3];      // Runs for Hashim Amla at 3 stadiums  
        int[] abRuns = new int[3];        // Runs for AB de Villiers at 3 stadiums
        
        System.out.println("=== CRICKET RUNS ANALYSIS SYSTEM ===");
        System.out.println("Enter runs scored by South African cricket legends\n");
        
        // Input runs data for each batsman
        inputBatsmanRuns(scanner, batsmen[0], kallisRuns, stadiums);
        inputBatsmanRuns(scanner, batsmen[1], amlaRuns, stadiums);
        inputBatsmanRuns(scanner, batsmen[2], abRuns, stadiums);
        
        // Display simplified batsmen report only
        displayBatsmenReport(batsmen, stadiums, kallisRuns, amlaRuns, abRuns);
        displayStadiumTotals(stadiums, kallisRuns, amlaRuns, abRuns);
        scanner.close();
    }
    
    
     // Method to input runs for one batsman at all stadiums
     
    private static void inputBatsmanRuns(Scanner scanner, String batsmanName, 
                                       int[] runs, String[] stadiums) {
        System.out.println("Enter runs scored by " + batsmanName + ":");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.print("  At " + stadiums[i] + ": ");
            runs[i] = scanner.nextInt();
        }
        System.out.println();
    }
    
    
    //  Display runs scored by each batsman grouped by batsman
     
    private static void displayBatsmenReport(String[] batsmen, String[] stadiums,
                                           int[] kallisRuns, int[] amlaRuns, int[] abRuns) {
        System.out.println("\nCRICKET RUNS REPORT");
        System.out.println("===================");
        
        // Display Jacques Kallis runs
        System.out.println("\n" + batsmen[0] + ":");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("  " + stadiums[i] + ": " + kallisRuns[i] + " runs");
        }
        
        // Display Hashim Amla runs
        System.out.println("\n" + batsmen[1] + ":");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("  " + stadiums[i] + ": " + amlaRuns[i] + " runs");
        }
        
        // Display AB de Villiers runs
        System.out.println("\n" + batsmen[2] + ":");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("  " + stadiums[i] + ": " + abRuns[i] + " runs");
        }
    }
        // Display total runs for each stadium
       
        
       private static void displayStadiumTotals(String[] stadiums,
                                           int[] kallisRuns, int[] amlaRuns, int[] abRuns) {
        System.out.println("\nSTADIUM RUNS TOTALS");
        System.out.println("===================");
        
        // Calculate and display total for each stadium
        for (int i = 0; i < stadiums.length; i++) {
            int stadiumTotal = kallisRuns[i] + amlaRuns[i] + abRuns[i];
            System.out.println(stadiums[i] + ": " + stadiumTotal + " runs");
        }
        
        // Calculate grand total across all stadiums
        int grandTotal = 0;
        for (int i = 0; i < stadiums.length; i++) {
            grandTotal += kallisRuns[i] + amlaRuns[i] + abRuns[i];
        }
        
        System.out.println("\nTOTAL RUNS ACROSS ALL STADIUMS: " + grandTotal + " runs");
        
    }
    
  
  }
