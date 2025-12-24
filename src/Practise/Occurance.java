package Practise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Occurance {

	public void usingthehashMap() {
		String givenString = "occurrences";
		HashMap<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < givenString.length(); i++) {
			if (map.containsKey(givenString.charAt(i))) {
				int count = map.get(givenString.charAt(i));
				map.put(givenString.charAt(i), count + 1);
			} else {
				map.put(givenString.charAt(i), 1);
			}
		}
		System.out.println(map);
	}

	public void withOutmap() {
		String givenString = "occurrences";
		int[] callArray = new int[256];

		for (char c : givenString.toCharArray()) {
			callArray[c]++;
		}

		for (int i = 0; i < callArray.length; i++) {
			if (callArray[i] > 1) {
				System.out.print("Just print --->"+(char)i+""+callArray[i]);
			}
		}

	}

	public void mapprint() {

		HashMap<Integer, Character> printmap = new HashMap<>();
		printmap.put(1, 'V');
		printmap.put(2, 'I');
		printmap.put(3, 'N');
		printmap.put(5, 'O');
		printmap.put(4, 'D');

		System.out.println(printmap.keySet() + " print keys and values  " + printmap.values());

		System.out.println(printmap.get(4));

	}

	public void internetSuggestionWitOutMap() {

		String givenString = "cacaeb";

		int[] asciivalues = new int[256];

		for (char c : givenString.toCharArray()) {
			asciivalues[c]++;
		}

		for (int i = 0; i < asciivalues.length; i++) {

			if (asciivalues[i] > 0) {

				System.out.println((char) i + ":" + asciivalues[i]);

			}

		}

	}

	public static void main(String[] args) {

		Occurance usingHashMap = new Occurance();

		usingHashMap.usingthehashMap();

		usingHashMap.mapprint();

		usingHashMap.withOutmap();

		usingHashMap.internetSuggestionWitOutMap();
	}

}
