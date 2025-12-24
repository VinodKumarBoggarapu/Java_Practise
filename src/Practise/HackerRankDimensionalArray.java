package Practise;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

class Result {

	/*
	 * Complete the 'dynamicArray' function below.
	 *
	 * The function is expected to return an INTEGER_ARRAY. The function accepts
	 * following parameters: 1. INTEGER n 2. 2D_INTEGER_ARRAY queries
	 */

	public static List<Integer> dynamicArray(int n, List<List<Integer>> queries) {
		// Write your code here
		List<Integer> ans = new ArrayList<>();
		List<List<Integer>> arr = new ArrayList<>();
		int lastanswer = 0;
		for (int i = 0; i < n; i++) {
			List<Integer> res = new ArrayList<>();
			arr.add(res);
		}

		for (int i = 0; i < queries.size(); i++) {
			int idx = (queries.get(i).get(1) + lastanswer) % n;
			if (queries.get(i).get(0) == 1) {
				arr.get(idx).add(queries.get(i).get(2));
			} else {
				lastanswer = arr.get(idx).get(queries.get(i).get(2) % arr.get(idx).size());
				ans.add(lastanswer);

			}

		}
		return ans;
	}
}

public class HackerRankDimensionalArray {
	public static void main(String[] args) throws IOException {
		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bufferedWriter = new BufferedWriter(
				new FileWriter("/Users/vinodkumarboggarapu/Desktop/time.txt"));

		String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

		int n = Integer.parseInt(firstMultipleInput[0]);

		int q = Integer.parseInt(firstMultipleInput[1]);

		List<List<Integer>> queries = new ArrayList<>();

		for (int i = 0; i < q; i++) {
			String[] queriesRowTempItems = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

			List<Integer> queriesRowItems = new ArrayList<>();

			for (int j = 0; j < 3; j++) {
				int queriesItem = Integer.parseInt(queriesRowTempItems[j]);
				queriesRowItems.add(queriesItem);
			}

			queries.add(queriesRowItems);
		}

		List<Integer> result = Result.dynamicArray(n, queries);

		for (int i = 0; i < result.size(); i++) {
			bufferedWriter.write(String.valueOf(result.get(i)));

			if (i != result.size() - 1) {
				bufferedWriter.write("\n");
			}
		}

		bufferedWriter.newLine();

		bufferedReader.close();
		bufferedWriter.close();
	}
}
