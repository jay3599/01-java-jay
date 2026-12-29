package ch07;

public class IfQuiz {
    public static void main(String[] args) {
        int score = 89;

        if (score < 0 || score > 100) {
            System.out.println("올바르지 않은 점수입니다.");
        } else if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }
    }
}