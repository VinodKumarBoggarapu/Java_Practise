package Practise;

public class Browser implements Webdriver {
	 void checkextends(int a) {
		a = 5;
		System.out.println(a);
	}

	public static void main(String args[]) {
		Browser browse = new Browser();
		Webdriver.checkimplmentskey();
		browse.checkextends(10);

	}

}
