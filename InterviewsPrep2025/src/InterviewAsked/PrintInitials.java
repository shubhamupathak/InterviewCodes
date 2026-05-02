package InterviewAsked;

import java.util.Scanner;

public class PrintInitials
{
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String input = scanner.nextLine();
	        scanner.close();
	        
	        System.out.println("Initials: " + getInitials(input));
	    }

	    public static String getInitials(String str) {
	        StringBuilder initials = new StringBuilder();
	        String[] words = str.split("\\s+");
	        
	        for (String word : words) {
	            if (!word.isEmpty()) {
	                initials.append(word.charAt(0)).append(" ");
	            }
	        }
	        
	        return initials.toString().trim();
	    }
	}
