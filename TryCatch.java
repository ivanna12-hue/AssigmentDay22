public class TryCatch {
    public static void main(String[] args) {
            try {
                int a = 10 / 0; // akan menimbulkan ArithmeticException
                System.out.println("This won't run.");
            } catch (ArithmeticException e) {
                System.out.println("Oops! You can't divide by zero.");
            }
        }
    }
