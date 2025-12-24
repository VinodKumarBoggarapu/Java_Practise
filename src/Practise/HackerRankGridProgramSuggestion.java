package Practise;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class grichallangesuggestion {

	/*
	 * Complete the 'gridChallenge' function below.
	 *
	 * The function is expected to return a STRING. The function accepts
	 * STRING_ARRAY grid as parameter.
	 */

	public static String grichallanges(List<String> grid) {
		// Write your code here

		int rows = grid.size();
		int colums = grid.get(0).length();

		char[][] implementchar = new char[rows][];

		for (int i = 0; i < rows; i++) {
			implementchar[i] = grid.get(i).toCharArray();
			Arrays.sort(implementchar[i]);
		}

		for (int colm = 0; colm < colums; colm++) {

			for (int row = 0; row < rows - 1; row++) {

				if (implementchar[row][colm] > implementchar[row + 1][colm]) {

					return "NO";

				}

			}

		}

		return "YES";

	}

}

public class HackerRankGridProgramSuggestion {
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

			String result = grichallangesuggestion.grichallanges(grid);

			bufferedWriter.write(result);
			bufferedWriter.newLine();
		}

		bufferedReader.close();
		bufferedWriter.close();
	}
}
