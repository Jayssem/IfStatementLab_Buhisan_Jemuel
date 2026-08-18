/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ifstatementlab1_simplegradeevaluator_buhisan_jemuel.j;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class IfStatementLab1_SimpleGradeEvaluator_Buhisan_JemuelJ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        
         System.out.println("Problem 3: Simple Grade Evaluator");
        System.out.println("Enter your test Scores:");
        double score=input.nextDouble();
        if (score>=90){
            System.out.println("Excellent.");
            
        }else if (score >75 && score <=89){
            System.out.println("Good.");
            
        }else{
            System.out.println("Needs Improvement.");
        }
    }
    
}
