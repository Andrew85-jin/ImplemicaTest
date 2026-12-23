import java.math.BigInteger;
import java.util.Scanner;

public class Task3 {

    //Calculates the sum of digits in n! (factorial of n)
    public static int factorialDigitSum(int n){
        BigInteger fact = BigInteger.ONE;

        for(int i = 2; i <= n; i++){
            fact = fact.multiply(BigInteger.valueOf(i));

        }

        int sum = 0;
        String digits = fact.toString();
        for (char c : digits.toCharArray()){
            sum += c - '0';
        }
        return sum;
    }

    // Returns n! as a String (for printing)
    public static String factorialToString(int n){
        BigInteger fact = BigInteger.ONE;
        for(int i = 2; i <= n; i++){
            fact = fact.multiply(BigInteger.valueOf(i));
        }
        return fact.toString();
    }

    //Main method - reads n, calls calculation, prints result
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Сума цифр n!");
        System.out.print("Введіть n (наприклад, 100): ");

        if (!sc.hasNextInt()) {
            System.out.println(" Потрібно ціле число!");
            sc.close();
            return;
        }

        int n = sc.nextInt();
        sc.close();

        if (n < 0) {
            System.out.println("Факторіал визначений тільки для n >= 0");
            return;
        }

        long start = System.nanoTime();
        int result = factorialDigitSum(n);
        long end = System.nanoTime();

        if (n <= 100) {
            System.out.println(n + "! = " + factorialToString(n));
        } else {
            System.out.println(n + "! = (задовгий для виводу, " + factorialToString(n).length() + " цифр)");
        }

        System.out.println("Сума цифр: " + result);
        System.out.printf("Час виконання: %.3f ms%n", (end - start) / 1_000_000.0);

        if (n == 100) {
            System.out.println("\nОчікуваний результат для 100!: 648");
            System.out.println("Тест " + (result == 648 ? "ПРОЙДЕНО ✓" : "НЕ ПРОЙДЕНО ✗"));
        }
    }
}
