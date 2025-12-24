package Practise;

import java.util.Arrays;

public class SelectedSorting {

	public static void main(String args[]) {

		int[] declareArray = new int[] { 2, 4, 15, 1, 6, 8 };

		int lenthofdeclarearray = declareArray.length;

		for (int i = 0; i < lenthofdeclarearray - 1; i++) {

			int min = 0;

			for (int j = i + 1; j < lenthofdeclarearray; j++) {

				if (declareArray[j] < declareArray[i]) {

					min = declareArray[j];

					int temp = declareArray[i];

					declareArray[i] = declareArray[j];

					declareArray[j] = temp;

				}

			}

		}

		System.out.println(Arrays.toString(declareArray));

	}

}