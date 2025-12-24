package Practise;

public class ConvertTolowerCase {

	public static void main(String[] args) {

		String deriveredfromExternal = "Iam ThE VinoDkUmArZ"; // o/p - iam the vinodkumar

		String output = deriveredfromExternal;

		for (int i = 0; i <= deriveredfromExternal.length()-1; i++) {

			for (char ch = 'A'; ch <= 'Z'; ch++) {

				if (ch == deriveredfromExternal.charAt(i)) {

					for (char le = 'a'; ch <= 'z'; le++) {

						String upperletter = Character.toString(ch);

						String smallletter = Character.toString(le);

						if (upperletter.equalsIgnoreCase(smallletter)) {

							output = output.replace(upperletter, smallletter).trim();
							
							break;

						}

					}

				}

			}

		}

		System.out.println(output);

	}

}
