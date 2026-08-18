/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignmentlab.pkg1;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class AssignmentLab1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        System.out.println("Problem 1: Age Category Checker");
        System.out.println("Please Enter Your Age:");
        int age=input.nextInt();
        if (age<13){
            System.out.println(age+" "+"You are a child.");
        }
        else{
            System.out.println(age+" "+"You are a Teenager.");
                }
    }
}
