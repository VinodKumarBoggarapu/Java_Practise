package Practise;

public class ASCII_VALUES {

	public static void main(String[] args) {

		String given = "vinvinod";
		int[] array = new int[256];

		for (char c : given.toCharArray()) {
			++array[c];
		}

		for (int i = 0; i < array.length; i++) {
			if (array[i] > 1) {
				System.out.println((char) i + " : " + array[i]);
				
			}
		}

	}

}
