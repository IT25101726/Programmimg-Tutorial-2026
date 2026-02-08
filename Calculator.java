public class Calculator{

    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square an integer
    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
		
        int term1 = calc.multiply(3, 4);
        int term2 = calc.multiply(5, 7);
        int sum = calc.add(term1, term2);
        int result1 = calc.square(sum);
        System.out.println("Result of (3 * 4 + 5 * 7)^2: " + result1);

        int sum1 = calc.add(4, 7);
        int sum2 = calc.add(8, 3);
        int sq1 = calc.square(sum1);
        int sq2 = calc.square(sum2);
        int result2 = calc.add(sq1, sq2);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2: " + result2);
    }
}
