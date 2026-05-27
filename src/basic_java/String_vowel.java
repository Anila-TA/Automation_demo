package basic_java;

import java.util.Scanner;

public class String_vowel {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a string:");
		String word =sc.next();
		String lword=word.toLowerCase();
		char [] c=lword.toCharArray();
		int vow_count=0;
		for(char temp:c) {
			if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u') {
				vow_count++;
			}
		}
		System.out.println("Vowel count: "+vow_count);
		}
}
