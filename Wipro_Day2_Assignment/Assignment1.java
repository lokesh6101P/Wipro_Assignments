import java.util.Scanner;

public class Assignment1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char menuChoice;
		
		do {
			
			 System.out.println("********** MENU **********");
	         System.out.println("1. Print Table of a Number");
	         System.out.println("2. Calculate Factorial");
	         System.out.println("3. Check Prime Number");
	         System.out.println("4. Print Fibonacci Series");
	         System.out.println("5. Exit");
	         System.out.println("**************************");
	         System.out.print("Enter your choice: ");
	         int choice = sc.nextInt();
	         
	         switch(choice) {
	         case 1:
	        	 System.out.print("Enter the number: ");
	        	 int numMul = sc.nextInt();
	        	 System.out.println("Multiplication Table of " + numMul);
	        	 for(int i=1;i<=10;i++) {
	        		 System.out.println(numMul + " x " + i + " = " + (numMul * i));
	        	 }
	        	 break;
	        	 
	         case 2:
	        	 System.out.print("Enter a number to find factorial: ");
	        	 int numFact = sc.nextInt();
	        	 int fact=1;
	        	 for (int i = 1; i <= numFact; i++) {
                     fact *= i;
                 }
	        	 System.out.println("Factorial of " + numFact + " is: " + fact);
	        	 break;
	        	 
	         case 3:
	        	 System.out.print("Enter a number to check prime: ");
	        	 int numPrime = sc.nextInt();
	        	 boolean isPrime = true;
                 int i = 2;
                 if (numPrime <= 1) {
                     isPrime = false;
                 } else {
                     while (i <= numPrime / 2) {
                         if (numPrime % i == 0) {
                             isPrime = false;
                             break;
                         }
                         i++;
                     }
                 }
                 if (isPrime) {
                     System.out.println(numPrime + " is a prime number.");
                 } else {
                     System.out.println(numPrime + " is not a prime number.");
                 }
                 break;
                 
	         case 4:
	        	 System.out.print("Enter how many terms of Fibonacci series to print: ");
	        	 int n = sc.nextInt();
                 int first = 0, second = 1;
                 System.out.print("Fibonacci Series: ");
                 for (int j = 1; j <= n; j++) {
                     System.out.print(first + " ");
                     int next = first + second;
                     first = second;
                     second = next;
                 }
                 System.out.println();
                 break;
                 
	         case 5:
	        	 System.out.println("Exiting the program. Goodbye!");
	        	 return;
	        	 
	        default:
	        	System.out.println("Invalid choice. Please select from the menu.");
	         }
	         System.out.print("Back to Menu? (Y/N): ");
	         menuChoice = sc.next().charAt(0);
		}while (menuChoice == 'Y');
		
		System.out.println("The program ended");
	}
}
