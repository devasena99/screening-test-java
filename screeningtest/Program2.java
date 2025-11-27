package screeningtest;

public class Program2 {

	public static void generateSeries(int a) {

		if (a <= 0) {

			System.out.println("Input must be a positive integer");

			return;
		}

		for (int i = 1; i <= a; i++) {
			System.out.print((2 * i - 1));
			if (i < a) {
				System.out.print(", ");
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {

		System.out.print("a = 1: ");
		generateSeries(1);

		System.out.print("a = 2: ");
		generateSeries(2);

		System.out.print("a = 3: ");
		generateSeries(3);

		System.out.print("a = 4: ");
		generateSeries(4);

		System.out.print("a = 5: ");
		generateSeries(5);
	}
}