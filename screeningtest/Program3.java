package screeningtest;

public class Program3 {

	public static void generateModifiedSeries(int a) {
		if (a <= 0) {
			System.out.println("Input must be a positive integer");
			return;
		}

		int n = (a % 2 == 0) ? a - 1 : a;

		for (int i = 1; i <= n; i++) {
			System.out.print((2 * i - 1));
			if (i < n) {
				System.out.print(", ");
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {

		for (int i = 1; i <= 6; i++) {
			System.out.print("a = " + i + ": ");
			generateModifiedSeries(i);
		}
	}
}
