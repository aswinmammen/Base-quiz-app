public class QuestionsAnswers {
    void askQuestion(int qn) {
        switch (qn) {
            case 1:
                System.out.println("Q1: What is the orange part of an egg called?");
                System.out.println("A) Yolk\nB) Shell\nC) Albumen\nD) Chalaza");
                break;
            case 2:
                System.out.println("Q2: How many legs do insects have?");
                System.out.println("A) Four\nB) Six\nC) Eight\nD) Ten");
                break;
            case 3:
                System.out.println("Q3: What is a baby kangaroo called?");
                System.out.println("A) Cub\nB) Pup\nC) Joey\nD) Calf");
                break;
            case 4:
                System.out.println("Q4: What is the closest planet to the Sun?");
                System.out.println("A) Venus\nB) Mars\nC) Mercury\nD) Earth");
                break;
            case 5:
                System.out.println("Q5: In which country can you find the Eiffel Tower?");
                System.out.println("A) Italy\nB) Spain\nC) France\nD) Germany");
                break;
            case 6:
                System.out.println("Q6: How many days are there in a year?");
                System.out.println("A) 365\nB) 366\nC) 360\nD) 364");
                break;
            case 7:
                System.out.println("Q7: How many players are in a soccer team?");
                System.out.println("A) Nine\nB) Eleven\nC) Ten\nD) Twelve");
                break;
            case 8:
                System.out.println("Q8: Where do polar bears live?");
                System.out.println("A) Antarctica\nB) The Arctic\nC) Greenland\nD) Iceland");
                break;
            case 9:
                System.out.println("Q9: Which is faster, light or sound?");
                System.out.println("A) Light\nB) Sound");
                break;
            case 10:
                System.out.println("Q10: How many letters are in the English alphabet?");
                System.out.println("A) Twenty-four\nB) Twenty-five\nC) Twenty-six\nD) Twenty-seven");
                break;
            default:
                System.out.println("Invalid question number.");
        }
    }
}
