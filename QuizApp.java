import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {
        QuestionsAnswers qa = new QuestionsAnswers();
        Scanner input = new Scanner(System.in);

        char ans;
        int correct = 0, wrong = 0;

        // Array of correct answers
        char[] answers = {
            'a', 'b', 'c', 'c', 'c',
            'a', 'b', 'b', 'a', 'c'
        };

        // Loop over questions 1 to 10
        for (int i = 1; i <= 10; i++) {
            qa.askQuestion(i);
            System.out.print("Your answer: ");
            ans = input.next().toLowerCase().charAt(0);

            if (ans == answers[i - 1]) {
                correct++;
            } else {
                wrong++;
            }
            System.out.println();
        }

        input.close();

        // Calculate percentage
        double percentage = (correct / 10.0) * 100;

        // Display result
        System.out.println("------------ Quiz Result ------------");
        System.out.println("Total Questions: 10");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Wrong Answers: " + wrong);
        System.out.println("Score: " + (correct * 10) + " / 100");
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("-------------------------------------");
    }
}
