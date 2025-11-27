package screeningtest;

public class Program1 {

	public static class Calculator {
		
		public double calculate(double a, double b, String operation) {
			
			switch (operation.toLowerCase()) {
			case "addition":
			case "add":
			case "+":
				return a + b;

			case "subtraction":
			case "subtract":
			case "-":
				return a - b;

			case "multiplication":
			case "multiply":
			case "*":
				return a * b;

			case "division":
			case "divide":
			case "/":
				if (b == 0) {
					throw new ArithmeticException("Division by zero is not allowed");
				}
				return a / b;

			default:
				throw new IllegalArgumentException("Invalid operation: " + operation);
			}
		}
	}

	public static void main(String[] args) {
		
		Calculator calc = new Calculator();

		System.out.println("Addition: 5 + 3 = " + calc.calculate(5, 3, "addition"));
		System.out.println("Subtraction: 10 - 4 = " + calc.calculate(10, 4, "subtraction"));
		System.out.println("Multiplication: 6 * 7 = " + calc.calculate(6, 7, "multiplication"));
		System.out.println("Division: 15 / 3 = " + calc.calculate(15, 3, "division"));
	}
}
