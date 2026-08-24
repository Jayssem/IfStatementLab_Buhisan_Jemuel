/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trigonometrylab;

import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author user
 */
public class TrigonometryLab {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // TODO code application logic here
        // Problem 1: Trigometric Function Calculator.
        
        System.out.println("Problem 1: Trigonometric Function Calculator");

         System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

         System.out.println("1. Sine");
         System.out.println("2. Cosine");
         System.out.println("3. Tangent");
         System.out.println("4. All three");
         System.out.print("Enter your choice: ");

        int choice = input.nextInt();
        double radians = Math.toRadians(angle);
        double normalized = angle % 360;

        if (normalized < 0)
            normalized = normalized + 360;

        boolean tangentWarning =
                Math.abs(normalized - 90) <= 1 ||
                Math.abs(normalized - 270) <= 1;

        if (choice == 1) {

             System.out.println("Sine: " + Math.sin(radians));

        } else if (choice == 2) {

             System.out.println("Cosine: " + Math.cos(radians));

        } else if (choice == 3) {

            if (tangentWarning)
                System.out.println("Alert: Tangent is undefined near 90 or 270 degrees.");
            else
                System.out.println("Tangent: " + Math.tan(radians));

        } else if (choice == 4) {

         System.out.println("Sine: " + Math.sin(radians));
         System.out.println("Cosine: " + Math.cos(radians));

            if (tangentWarning)
                System.out.println("Alert: Tangent is undefined near 90 or 270 degrees.");
            else
                System.out.println("Tangent: " + Math.tan(radians));

        } else {

            System.out.println("WARNING: Invalid choice.");

        }

        /*
         * Critical Thinking:
         
          1. We convert degrees to radians to measure angles using
            intrinsic geometry of a circle.
          2. Tangent is undefined when cosine is zero, 
            like 90 and 270 degrees.   
         3. Reciprocal functions can be added using:
             csc = 1/sin, sec = 1/cos, and cot = 1/tan.
         */

       // Problem 2: Agle Quadrant Detector:

         System.out.println();
         System.out.println("Problem 2: Angle Quadrant Detector");
         System.out.print("Enter angle in degrees: ");
            
         double angle2 = input.nextDouble();
           if (angle2 == 0) {

         System.out.println("The angle is on the x-axis.");
         System.out.println("Sine: 0");
         System.out.println("Cosine: Positive");
         System.out.println("Tangent: 0");

       } else if (angle2 == 90) {

         System.out.println("The angle is on the y-axis.");
         System.out.println("Sine: Positive");
         System.out.println("Cosine: 0");
         System.out.println("Tangent: Undefined");

       } else if (angle2 == 180) {

         System.out.println("The angle is on the x-axis.");
         System.out.println("Sine: 0");
         System.out.println("Cosine: Negative");
         System.out.println("Tangent: 0");

      } else if (angle2 == 270) {

         System.out.println("The angle is on the y-axis.");
         System.out.println("Sine: Negative");
         System.out.println("Cosine: 0");
         System.out.println("Tangent: Undefined");

      } else if (angle2 > 0 && angle2 < 90) {

         System.out.println("Quadrant 1");
         System.out.println("Sine: Positive");
         System.out.println("Cosine: Positive");
         System.out.println("Tangent: Positive");

      } else if (angle2 > 90 && angle2 < 180) {

         System.out.println("Quadrant 2");
         System.out.println("Sine: Positive");
         System.out.println("Cosine: Negative");
         System.out.println("Tangent: Negative");

      } else if (angle2 > 180 && angle2 < 270) {

         System.out.println("Quadrant 3");
         System.out.println("Sine: Negative");
         System.out.println("Cosine: Negative");
         System.out.println("Tangent: Positive");

      } else if (angle2 > 270 && angle2 < 360) {

         System.out.println("Quadrant 4");
         System.out.println("Sine: Negative");
         System.out.println("Cosine: Positive");
         System.out.println("Tangent: Negative");

      } else {

         System.out.println("Invalid angle.");

    }

        /*
         * Critical Thinking:
         *
         * 1. Normalizing the angle makes it easier to determine
         *    its correct quadrant.
         *
         * 2. The signs of sine, cosine, and tangent depend
         *    on the quadrant.
         *
         * 3. Angles on the axes need special handling because
         *    some trigonometric functions become zero or undefined.
         */

       // Problem 3: Right Triangle Solver:

          System.out.println();
          System.out.println("Problem 3: Right Triangle Solver");

          System.out.println("1. Two sides");
          System.out.println("2. One side and one angle");
          System.out.print("Enter your crush/choice: ");

      int triangleChoice = input.nextInt();
                double a;
                double b;
                double c;
                double angleA;
                double angleB;

      if (triangleChoice == 1) {

         System.out.print("Enter side a: ");
             a = input.nextDouble();

         System.out.print("Enter side b: ");
             b = input.nextDouble();
             
           if (a <= 0) {
               System.out.println("WARNING: Invalid side a. It must be positive.");

         } else if (b <= 0) {
               System.out.println("WARNING: Invalid side b. It must be positive.");

           } else {

        c = Math.sqrt((a * a) + (b * b));

        angleA = Math.toDegrees(Math.atan(a / b));
        angleB = 90 - angleA;

        double area = 0.5 * a * b;

        System.out.println();
        System.out.println("----- RESULTS -----");

        System.out.println("Side a: " + a);
        System.out.println("Side b: " + b);
        System.out.println("Side c: " + c);

        System.out.println("Angle A: " + angleA + " degrees");
        System.out.println("Angle B: " + angleB + " degrees");
        System.out.println("Angle C: 90 degrees");

        System.out.println("Area: " + area);
     }

           } else if (triangleChoice == 2) {

        System.out.print("Enter side a: ");
         a = input.nextDouble();

        System.out.print("Enter angle A: ");
          angleA = input.nextDouble();

            if (a <= 0) {

        System.out.println("WARNING: Invalid side. It must be positive.");

           } else if (angleA <= 0) {

        System.out.println("WARNING: Invalid angle. It must be greater than 0.");

           } else if (angleA >= 90) {

        System.out.println("Invalid angle. It must be less than 90 degrees.");

           } else {

        c = a / Math.sin(Math.toRadians(angleA));

        b = a / Math.tan(Math.toRadians(angleA));

        angleB = 90 - angleA;
        
        double area = 0.5 * a * b;

        System.out.println();
        System.out.println("----- RESULTS -----");

        System.out.println("Side a: " + a);
        System.out.println("Side b: " + b);
        System.out.println("Side c: " + c);

        System.out.println("Angle A: " + angleA + " degrees");
        System.out.println("Angle B: " + angleB + " degrees");
        System.out.println("Angle C: 90 degrees");

        System.out.println("Area: " + area);
    }

           } else {

        System.out.println("WARNING: Invalid choice.");

     }

        /*
         * Critical Thinking:
         *
         * 1. The other two angles must be less than 90 degrees
         *    because one angle is already 90 degrees.
         *
         * 2. The program uses different formulas depending
         *    on the known values.
         *
         * 3. Invalid values are checked before calculating
         *    the triangle.
         */
        
        // Problem 4: Trigometric Identity Verifier:

        System.out.println();
        System.out.println("Problem 4: Trigonometric Identity Verifier");

        System.out.print("Enter angle in degrees: ");
        double angle4 = input.nextDouble();

        double theta = Math.toRadians(angle4);

        double left1 =
                Math.pow(Math.sin(theta), 2) +
                Math.pow(Math.cos(theta), 2);

        System.out.println();
        System.out.println("Identity 1: sin²θ + cos²θ = 1");

        if (left1 == 1.0)
            System.out.println("Outcome: True.");
        else {
            System.out.println("Outcome: False/Not True.");
            System.out.println("Left side value: " + left1);
        }

        System.out.println();
        System.out.println("Identity 2: 1 + tan²θ = sec²θ");

        if (angle4 == 90 || angle4 == 270 || angle4 == -90 || angle4 == -270) {

            System.out.println("Skipped because tangent and secant are undefined.");

        } else {

            double left2 = 1 + Math.pow(Math.tan(theta), 2);

            double right2 = Math.pow(1 / Math.cos(theta), 2);

            if (left2 == right2)
                System.out.println("Outcome: True.");
            else {
                System.out.println("Outcome: False/Not True.");
                System.out.println("Left side: " + left2 + " Right side: " + right2);
            }
        }
        
        double left3 = Math.sin(2 * theta);

        double right3 =
                2 * Math.sin(theta) * Math.cos(theta);

        System.out.println();
        System.out.println("Identity 3: sin(2θ) = 2sinθcosθ");

        if (left3 == right3)
            System.out.println("Outcome: True.");
        else {
            System.out.println("Outcome: False/Not True.");
            System.out.println("Left side: " + left3 + " Right side: " + right3);
        }

        /*
         * Critical Thinking:
         *
         * 1. /*
         * Process Explanation / Critical Thinking:
         *
         * 1. Input & Conversion: I took the angle in degrees from the user
         *    and converted it to radians because Java's trigonometric functions
         *    (sin, cos, tan) require radians to work properly.
         *
         * 2. Calculating Both Sides: For each identity, I calculated the 
         *    left side and the right side separately using standard Math 
         *    functions like Math.sin(), Math.cos(), and Math.pow().
         *
         * 3. Basic If-Else Comparison: I used basic fundamental if-else 
         *    statements and the exact equality operator (==) to check 
         *    if the left side is equal to the right side.
         *
         * 4. Handling Undefined Values: For Identity 2, I used the logical 
         *    OR operator (||) inside an if condition to check for 90, 270, 
         *    -90, or -270 degrees and skip the computation, since tangent 
         *    and secant are undefined for these angles
         */

        // Problem 5: Wave Properties Analyzer:

        System.out.println();
        System.out.println("Problem 5: Wave Properties Analyzer");

        System.out.print("Please Enter amplitude: ");
        double amplitude = input.nextDouble();

        System.out.print("Please Enter frequency (Hz): ");
        double frequency = input.nextDouble();

        System.out.print("Please Enter phase shift (radians): ");
        double phaseShift = input.nextDouble();

        System.out.print("PLease Enter time (seconds): ");
        double time = input.nextDouble();

        if (amplitude < 0) {

            System.out.println("WARNING: Invalid amplitude.");

        } else if (frequency <= 0) {

            System.out.println("WARNING: Invalid frequency. It must be greater than 0.");

        } else {

            double waveAngle =
                    2 * Math.PI * frequency * time
                    + phaseShift;

            double value =
                    amplitude * Math.sin(waveAngle);

            System.out.println();
            System.out.println("Instantaneous value: " + value);

            if (value == amplitude) {
                      System.out.println("The wave is at a PEAK.");

            } else if (value == -amplitude) {
                      System.out.println("The wave is at a TROUGH.");

            } else if (value == 0.0) {
                      System.out.println("The wave is at a ZERO-CROSSING.");

            } else {

                System.out.println("The wave is not at a peak, trough, or zero-crossing.");
            }

            double period = 1 / frequency;
            System.out.println("Wave period: " + period + " seconds");

        /*
         * Process Explanation / Critical Thinking:
         *
         * 1. Input Validation: I used a basic if-else if statement to check
         *    if the amplitude or frequency is invalid before doing any math.
         *
         * 2. Calculating Wave Value: I used the standard math formula 
         *    and Math.sin() to find the exact value of the wave at the given time.
         *
         * 3. Basic Equality Check: Instead of using advanced absolute values 
         *    (Math.abs) and tolerances, I used pure if-else logic with the 
         *    exact equality operator (==) to see if the wave is exactly at 
         *    its peak, trough, or zero-crossing.
         *
         * 4. Scope limitation: Since we only use basic if-else (==), the 
         *    computer might print "not at a peak..." even if it's visually close, 
         *    because computers have tiny decimal rounding errors.
         */

        input.close();
    }
}
}   
