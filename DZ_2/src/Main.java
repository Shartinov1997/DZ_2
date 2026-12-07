import java.math.BigInteger;
import java.util.Scanner;

public class Main {

    public static BigInteger factorial(int N) {
        BigInteger num = BigInteger.ONE;    //инициализация переменной
        for (int i = 2; i <= N; i++) {
            num = num.multiply(BigInteger.valueOf(i));  // умножения двух чисел типа BigInteger
        }
        return num; // возврат значения num
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);   //инициализация класса Scanner для пользовательского ввода
        System.out.print("Введите число: ");
        int N = scanner.nextInt();
        System.out.println("Факториал " + N + " = " + factorial(N));    //вывод итогового результата в консоль
    }
}
