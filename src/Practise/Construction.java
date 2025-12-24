package Practise;

public class Construction {

	void paramconstruction(int b, String printchar) {

		System.out.print(b);
		
		System.out.println(printchar);
	}

	void defaultConstruction() {

		int a = 10;

		System.out.println(a);
	}

	public static void main(String[] args) {

		Construction intilizeTheObj = new Construction();

		intilizeTheObj.paramconstruction(20 ,"   " + "Vinod");

		intilizeTheObj.defaultConstruction();

	}

}
