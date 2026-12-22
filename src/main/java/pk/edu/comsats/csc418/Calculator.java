package pk.edu.comsats.csc418;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    /** Personal formula for N = 153: K = (153 mod 9) + 2 = 2, C = 153 mod 13 = 10. */
    public int score(int x) {
        return x * 2 + 10;
    }
}
