package h2;

public class H2_main {

    private static final int SIZE = 1000;
    private static long[] cache = new long[SIZE];

    public static void main(String[] args) {
        benchmark(40);
    }

    public static void benchmark(int n) {
        long start;
        long end;

        start = System.nanoTime();
        long r1 = fibonacci(n);
        end = System.nanoTime();
        System.out.println("fibonacci(" + n + ") = " + r1);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));

        for (int i = 0; i < SIZE; i++) {
            cache[i] = 0;
        }

        start = System.nanoTime();
        long r2 = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("fibonacciCached(" + n + ") = " + r2);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));

        start = System.nanoTime();
        long r3 = fibonacciIterative(n);
        end = System.nanoTime();
        System.out.println("fibonacciIterative(" + n + ") = " + r3);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
    }

    public static long fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static long fibonacciCached(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        if (cache[n] != 0) {
            return cache[n];
        }
        cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        return cache[n];
    }

    public static long fibonacciIterative(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        long a = 1;
        long b = 1;
        long c = 0;
        for (int i = 3; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}
