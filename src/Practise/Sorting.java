package Practise;

import java.util.Arrays;

public class Sorting {

	public static void main(String[] args) {

		int[] sortrequiredarray = new int[] { 2, 4, 15, 1, 6, 8 };

		int lenth = sortrequiredarray.length;

		while (true) {

			boolean swapes = true;

			for (int i = 0; i < lenth - 1; i++) {

				if (sortrequiredarray[i + 1] < sortrequiredarray[i]) {

					int temp = sortrequiredarray[i];

					sortrequiredarray[i] = sortrequiredarray[i + 1];

					sortrequiredarray[i + 1] = temp;

					swapes = false;

				}

			}

			if (swapes == true) {
				break;

			}

		}

		System.out.println(Arrays.toString(sortrequiredarray));
	}

}
