public class ExceptionTest {
    // Part (a)
    public static int testFinally() {
        try {
            return 10;
        } finally {
            System.out.println("Finally executed");
        }
    }

    // Part (b)
    public static int risky(int x) {
        int[] arr = {10, 20, 30};
        try {
            return arr[x] / x;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic");
            return -1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index");
            return -2;
        }
    }

    // Part (d) – try-with-resources
    public static void testTryWithResources() {
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("File not found or read error (this is fine for demo)");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Part (a) ---");
        int resultA = testFinally();
        System.out.println("Returned: " + resultA);

        System.out.println("\n--- Part (b) ---");
        System.out.print("risky(0) -> ");
        int resultB1 = risky(0);
        System.out.println("returned: " + resultB1);
        System.out.print("risky(2) -> ");
        int resultB2 = risky(2);
        System.out.println("returned: " + resultB2);

        System.out.println("\n--- Part (d) ---");
        testTryWithResources();
    }
}
