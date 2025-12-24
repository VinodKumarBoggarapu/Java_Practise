package Practise;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class grichallange {

	/*
	 * Complete the 'gridChallenge' function below.
	 *
	 * The function is expected to return a STRING. The function accepts
	 * STRING_ARRAY grid as parameter.
	 */

	public static String grichallanges(List<String> grid) {
		// Write your code here

		int defineSize = grid.size();

		List<List<String>> addRowlist = new ArrayList<>();
		addRowlist.add(grid);

		String result = "";
		for (int i = 0; i < defineSize; i++) {
			int number = 0;
			int secondnumber = 0;
			String implementRows = addRowlist.get(0).get(i);
			for (int j = 0; j < addRowlist.get(0).get(i).length(); j++) {
				for (char ch = 'a'; ch <= 'z'; ch++) {
					if (implementRows.charAt(j) == ch) {
						number = ch;
						if (number > secondnumber) {
							secondnumber = ch;
							return "YES";
						} else {
							secondnumber = implementRows.charAt(j);
							result = "NO";
						}

					}

				}

			}

		}

		for (int i = 0; i < addRowlist.size(); i++) {
			int number = 0;
			int secondnumber = 0;
			for (int j = 0; j < defineSize; j++) {
				String implementColums = addRowlist.get(0).get(j);
				for (char ch = 'a'; ch <= 'z'; ch++) {
					if (implementColums.charAt(i) == ch) {
						number = ch;
						if (number > secondnumber) {
							secondnumber = ch;
							result = "YES";
						} else
							secondnumber = implementColums.charAt(j);
						result = "NO";
					}

					break;
				}

			}

			result = "YES";
			System.out.println(result);
		}

		return result;

	}

}

public class HackerRankGridChallange {
	public static void main(String[] args) throws IOException {
		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bufferedWriter = new BufferedWriter(
				new FileWriter("/Users/vinodkumarboggarapu/Desktop/time.txt"));

		int t = Integer.parseInt(bufferedReader.readLine().trim());

		for (int tItr = 0; tItr < t; tItr++) {
			int n = Integer.parseInt(bufferedReader.readLine().trim());

			List<String> grid = new ArrayList<>();

			for (int i = 0; i < n; i++) {
				String gridItem = bufferedReader.readLine();
				grid.add(gridItem);
			}

			String result = grichallange.grichallanges(grid);

			bufferedWriter.write(result);
			bufferedWriter.newLine();
		}

		bufferedReader.close();
		bufferedWriter.close();
	}
}
