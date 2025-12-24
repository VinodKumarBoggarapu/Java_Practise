package Practise;

public class SeparateTheNumbers {

	public static void main(String[] args) {

		String input = "abc38gh89"; // O/p - 3889
		String output = " ";

		for (int i = 0; i <= input.length() - 1; i++) {

			if (Character.isDigit(input.charAt(i))) {

				output = output + input.charAt(i);

			}

		}

		System.out.println(output.trim());

	}
}
