package Practise;

public class BinarysearchfirstOccurance {

	public static int firstoccurance(int[] array, int target) {
		int lo = 0;
		int ho = array.length - 1;

		while (lo < ho) {

			int mid = (lo + ho) / 2;

			if (target > array[mid]) {

				lo = mid + 1;

			} else {
				ho = mid;
			}
		}

		if (array[lo] == target) {
			return lo;
		} else {
			return -1;
		}

	}

	public static void main(String[] args) {

		int[] array = new int[] { 1, 3, 3, 3, 4, 4, 6, 6, 6, 6, 7, 8, 11, 15, 22, 25, 33 };

		int index = firstoccurance(array, 3);

		System.out.println(index);

	}

}
