package Practise;

import java.util.Arrays;

public class InserationSort {

	public static void main(String[] args) {

		int[] insertionarray = new int[] { 2, 4, 15, 1, 6, 8 };

		int definearraylenth = insertionarray.length;

		for (int i = 1; i < definearraylenth; i++) {

			for (int j = i; j > 0 && insertionarray[j] < insertionarray[j - 1]; j--) {

				int temp = insertionarray[j];

				insertionarray[j] = insertionarray[j - 1];

				insertionarray[j - 1] = temp;

			}

		}

		System.out.println(Arrays.toString(insertionarray));

	}

}
