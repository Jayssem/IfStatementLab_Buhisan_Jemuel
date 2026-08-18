/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab1_circlecalculator_buhisan_jemuel.j;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class IfStatementLab1_CircleCalculator_Buhisan_JemuelJ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input=new Scanner(System.in);
       
       System.out.println("Circle Calculator");
       System.out.println("Enter the radius of the circle:");
       double radius = input.nextDouble();
       
       if (radius <=0){
           System.out.println("Soryy Invalid Radius. Try again.");
       }else{
           double area = Math.PI * radius * radius;
           double circumference = 2 * Math.PI * radius;
           
           System.out.println("The area is:" + area);
           System.out.println("The circumference is:" +  circumference);
       }
    }
    
}
