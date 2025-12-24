package Practise;

import java.util.Arrays;

public class thirdlargetarray {

	public static void main(String[] args) {

		int[] array = new int[] { 2, 4, 1, 5, 3, 6 };

		for (int i = 0; i < array.length - 1; i++) {

			for (int j = i + 1; j < array.length; j++) {

				if (array[i] < array[j]) {

					int temp = array[i]; // 2

					array[i] = array[j]; // 1

					array[j] = temp; // 2

				}

			}
		}
		
		

		System.out.println(Arrays.toString(array));

	}

}
