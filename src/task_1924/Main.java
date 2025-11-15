package task_1924;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // Проверяем, делится ли n(n+1) на 4
        if (n % 4 == 0 || (n + 1) % 4 == 0) {
            System.out.println("black");
        } else {
            System.out.println("grimy");
        }
    }
}
