
package Selection;

public class Calculator {

	public int add(int x, int y) {
		return x + y;
	}

	public double divide(int x, int y) {

		try {
            double result = x/y;
			return result;

		} catch (ArithmeticException e) {
			System.out.println("Kan ni delen door 0");
			return 0;
		}

	}
}
