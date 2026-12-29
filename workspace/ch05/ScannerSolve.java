package ch05;

import java.util.Scanner;

public class ScannerSolve {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String name = scanner.nextLine();
            int koreanScore = scanner.nextInt();
            int englishScore = scanner.nextInt();

            int total = koreanScore + englishScore;
            double average = total / 2.0;

            System.out.printf("%s님의 총점: %d, 평균: %.1f%n",
                    name, total, average);
        }
    }
}