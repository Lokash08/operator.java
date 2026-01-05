import java.util.Scanner;

public class JavaAssignment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

         1. Check whether a number is positive, negative, or zero
        System.out.print("Enter a number to check (Pos/Neg/Zero): ");
        double num = input.nextDouble();
        if (num > 0) {
            System.out.println("The number is positive.");
        } else if (num < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        2. Increment a number until it reaches 10 using ++
        System.out.print("\nEnter a starting number less than 10 to increment: ");
        int count = input.nextInt();
        System.out.print("Incrementing: ");
        while (count <= 10) {
            System.out.print(count + " ");
            count++; 
        }
        System.out.println();

        3. Update a salary using arithmetic operators
        System.out.print("\nEnter current salary: ");
        double salary = input.nextDouble();
        salary += 500; 
        salary *= 1.1; 
        System.out.println("Updated salary after bonus and 10% raise: " + salary);

        4. Validate age between 18 and 60 using &&
        System.out.print("\nEnter age to validate: ");
        int age = input.nextInt();
        if (age >= 18 && age <= 60) {
            System.out.println("Age is valid (between 18 and 60).");
        } else {
            System.out.println("Age is invalid.");
        }

        5. Swap two numbers without using a third variable
        System.out.print("\nEnter first number (a) to swap: ");
        int a = input.nextInt();
        System.out.print("Enter second number (b) to swap: ");
        int b = input.nextInt();

        a = a + b; 
        b = a - b; 
        a = a - b; 

        System.out.println("After swapping: a = " + a + ", b = " + b);
        
        input.close();
    }
}
