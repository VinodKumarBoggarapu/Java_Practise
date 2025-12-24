package Practise;

import java.util.ArrayList;
import java.util.Arrays;

public class firstlastoccurance {

	public void approachOne() {

		String orginal = "amazonaazzasnsnlldslnflnsaz"; // 1 first occurance and 10 last occurance index
		for (int i = 0; i <= orginal.length();) {
			char firstletter = orginal.charAt(i);
			System.out.println("Print 1st occurance " + i);
			for (int j = orginal.length() - 1; j > 0; j--) {
				char secondletter = orginal.charAt(j);
				if (firstletter == secondletter) {
					System.out.println("Print last occurance " + j);
					break;
				}
			}
			break;
		}
	}

	public void approachTwo() {

		String given = "amazonaanazzz";
		String verify = "a";

		ArrayList<String> arr = new ArrayList<String>();
		// arr.add(verify);

		for (int j = 0; j <= given.length() - 1; j++) {
			System.out.println(given.charAt(j));
			if (verify.equals(given.charAt(j))) {
				arr.add(Character.toString(given.charAt(j)));

			}
		}
		System.out.println("Print the size --> " + arr.size());
	}

	public static void main(String[] args) {

		firstlastoccurance firstApproach = new firstlastoccurance();
		firstApproach.approachOne();
		firstApproach.approachTwo();

	}

}
