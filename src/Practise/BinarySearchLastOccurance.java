package Practise;

public class BinarySearchLastOccurance {

	public static int lastoccurance(int[] array, int target) {

		int lo = 0;

		int hi = array.length - 1;

		while (lo < hi) {

			int mid = (lo + hi) / 2;

			if (target < array[mid]) {

				hi = mid - 1;

			} else {

				lo = mid;

			}

		}

		if (array[lo] == target) {

			return lo;

		}

		else {

			return -1;

		}
	}

	public static void main(String[] args) {

		int[] array = new int[] { 1, 3, 3, 3, 4, 4, 6, 6, 6, 6, 7, 8, 11, 15, 22, 25, 33 };

		int index = lastoccurance(array, 4);
		
		System.out.println(index);

	}

}
