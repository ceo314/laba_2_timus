package task_1068;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        // Используем формулу для суммы арифметической прогрессии
        // Сумма = (первый_элемент + последний_элемент) * количество_элементов / 2
        // В нашем случае первый элемент = min(1, N), последний = max(1, N)
        // Количество элементов = |N - 1| + 1
        int sum = (1 + N) * (Math.abs(N - 1) + 1) / 2;

        System.out.println(sum);
    }
}
