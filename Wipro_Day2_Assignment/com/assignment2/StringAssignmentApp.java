package com.assignment2;

import java.util.Scanner;

public class StringAssignmentApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str=sc.nextLine();
		char menuChoice;
		
		StringUtility utility = new StringUtility();
		
		do {
			System.out.println("\n******** MENU ********");
            System.out.println("1. Count vowels and consonants");
            System.out.println("2. Check if palindrome");
            System.out.println("3. Reverse the string");
            System.out.println("4. Convert to uppercase");
            System.out.println("5. Convert to lowercase");
            System.out.println("6. Replace a word");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();
            
            switch(choice) {
            case 1:
            	int vowels = utility.countVowels(str);
                int consonants = utility.countConsonants(str);
                System.out.println("Vowels: " + vowels);
                System.out.println("Consonants: " + consonants);
                break;
                
            case 2:
            	boolean isPalindrome = utility.isPalindrome(str);
            	System.out.println("Palindrome: " + isPalindrome);
            	break;
            	
            case 3:
       
            	System.out.println("Reversed: " + utility.reverseString(str));
                break;
                
            case 4:
            	
                System.out.println("Uppercase: " + utility.toUpperCase(str));
                break;
                
            case 5:
            	
                System.out.println("Lowercase: " + utility.toLowerCase(str));
                break;
             
            case 6:
            	
            	System.out.print("Enter word to replace: ");
                String oldWord = sc.nextLine();
                System.out.print("Enter new word: ");
                String newWord = sc.nextLine();
                str = utility.replaceWord(str, oldWord, newWord);
                System.out.println("Updated String: " + str);
                break;
            	
            case 7:
                System.out.println("Exiting program...");
                break;
            default:
                System.out.println("Invalid choice. Try again.");
                
            }
            System.out.print("Back to Menu? (Y/N): ");
	        menuChoice = sc.next().charAt(0);
		}while (menuChoice=='Y');
		System.out.println("The program ended");
	}

}
