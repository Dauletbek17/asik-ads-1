import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        printDigits(5481);

        // Task 2
        int[] arr2 = {3, 2, 4, 1};
        System.out.println((double) sumArray(arr2, 4) / 4);

        // Task 3
        System.out.println(isPrime(7, 2) ? "Prime" : "Composite");

        // Task 4
        System.out.println(factorial(5));

        // Task 5
        System.out.println(fibonacci(17));

        // Task 6
        System.out.println(power(2, 10));

        // Task 7
        int n = sc.nextInt();
        reverseOutput(sc, n);

        // Task 8
        System.out.println(isAllDigits("123456"));

        // Task 9
        System.out.println(countChars("hello"));

        // Task 10
        System.out.println(gcd(32, 48));
    }

    public static void printDigits(int n) {
        if (n < 10) {
            System.out.println(n);
            return;
        }
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static int sumArray(int[] arr, int n) {
        if (n <= 0) return 0;
        return sumArray(arr, n - 1) + arr[n - 1];
    }

    public static boolean isPrime(int n, int divisor) {
        if (n <= 2) return (n == 2);
        if (n % divisor == 0) return false;
        if (divisor * divisor > n) return true;
        return isPrime(n, divisor + 1);
    }

    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    public static void reverseOutput(Scanner sc, int n) {
        if (n == 0) return;
        int num = sc.nextInt();
        reverseOutput(sc, n - 1);
        System.out.print(num + " ");
    }

    public static String isAllDigits(String s) {
        if (s.isEmpty()) return "Yes";
        if (!Character.isDigit(s.charAt(0))) return "No";
        return isAllDigits(s.substring(1));
    }

    public static int countChars(String s) {
        if (s.isEmpty()) return 0;
        return 1 + countChars(s.substring(1));
    }

    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}