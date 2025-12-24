package Practise;

import java.util.ArrayList;
import java.util.Scanner;

public class FirstLastOccuranceSpecificLetter {

	public static void main(String args[]) {

		ArrayList<Character> arr=new ArrayList<>();
		String givenString = "amazonaanazzz";

		Scanner sc = new Scanner(System.in);
		System.out.print("Mention the character --- ");
		String mentiontheNumber = sc.next();

		

		for (int i = 0; i < givenString.length(); i++) {
			if(mentiontheNumber.contentEquals(Character.toString(givenString.charAt(i)))) {
				arr.add(givenString.charAt(i));
				System.out.print(i + " ");
				
			}
			

		}
		
		// System.out.println(" ");
		
		System.out.print("Print the array "+arr.size());

	}

}
