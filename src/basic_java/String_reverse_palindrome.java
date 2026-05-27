package basic_java;

import java.util.Scanner;

public class String_reverse_palindrome {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a string:");
		String st= sc.next();
		int len=st.length();
		//trim can be used to remove spaces.
		
		String rev="";
		for(int i=len-1;i>=0;i--) {
			rev=rev+st.charAt(i);
		}		
		System.out.println("Reversed String: "+rev);
		if(st.equalsIgnoreCase(rev)) {
			System.out.println("Entered string is palindrome.");
		}
		else {
			System.out.println("Entered string is not a palindrome.");
		}
	}

}
