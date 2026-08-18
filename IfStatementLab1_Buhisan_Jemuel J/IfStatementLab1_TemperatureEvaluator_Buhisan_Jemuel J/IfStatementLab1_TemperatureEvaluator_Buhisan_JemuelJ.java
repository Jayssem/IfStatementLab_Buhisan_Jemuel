/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab1_temperatureevaluator_buhisan_jemuel.j;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class IfStatementLab1_TemperatureEvaluator_Buhisan_JemuelJ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input=new Scanner(System.in);
         
         System.out.println("Problem 2: Temperature Evaluator");
         System.out.println("Enter Today's Temprature in Celsius:");
         double temp = input.nextDouble();
            if (temp <0){
            System.out.println("Freezing Point.");
            
        }else if (temp >=0 && temp <=25){
             System.out.println("Normal Weather.");
             
        }else{
            System.out.println("Hot Weather.");
        }
         
    }
    
}
