/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab1_evenoroddnumber_buhisan_jemuel.j;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class IfStatementLab1_EvenOrOddNumber_Buhisan_JemuelJ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
        System.out.println("Problem 5: Even or Odd Number");
        System.out.println("Enter an Integer:");
        int number = input.nextInt();
        
        if (number % 2 == 0){
            System.out.println(number + "Is an even number.");
        }else{
            System.out.println(number + "Is an odd number.");
        }
        
    }
    
}
