 import java.util.Scanner;

    public class quzegame {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int score = 0;
            int answer;

            System.out.println("================================");
            System.out.println("       WELCOME TO QUIZ GAME");
            System.out.println("================================");

            // Question 1
            System.out.println("\n1. Which language is used for Android development?");
            System.out.println("1. HTML");
            System.out.println("2. Java");
            System.out.println("3. CSS");
            System.out.println("4. SQL");

            System.out.print("Enter your answer: ");
            answer = sc.nextInt();

            if (answer == 2) {
                System.out.println("Correct Answer!");
                score += 10;
            } else {
                System.out.println("Wrong Answer!");
            }

            // Question 2
            System.out.println("\n2. Who developed Java?");
            System.out.println("1. James Gosling");
            System.out.println("2. Dennis Ritchie");
            System.out.println("3. Bjarne Stroustrup");
            System.out.println("4. Guido van Rossum");

            System.out.print("Enter your answer: ");
            answer = sc.nextInt();

            if (answer == 1) {
                System.out.println("Correct Answer!");
                score += 10;
            } else {
                System.out.println("Wrong Answer!");
            }

            // Question 3
            System.out.println("\n3. Which symbol is used for multiplication?");
            System.out.println("1. +");
            System.out.println("2. -");
            System.out.println("3. *");
            System.out.println("4. /");

            System.out.print("Enter your answer: ");
            answer = sc.nextInt();

            if (answer == 3) {
                System.out.println("Correct Answer!");
                score += 10;
            } else {
                System.out.println("Wrong Answer!");
            }

            // Question 4
            System.out.println("\n4. Which loop runs at least once?");
            System.out.println("1. for");
            System.out.println("2. while");
            System.out.println("3. do-while");
            System.out.println("4. None");

            System.out.print("Enter your answer: ");
            answer = sc.nextInt();

            if (answer == 3) {
                System.out.println("Correct Answer!");
                score += 10;
            } else {
                System.out.println("Wrong Answer!");
            }

            // Question 5
            System.out.println("\n5. What is the output of 10 % 3?");
            System.out.println("1. 1");
            System.out.println("2. 2");
            System.out.println("3. 3");
            System.out.println("4. 0");

            System.out.print("Enter your answer: ");
            answer = sc.nextInt();

            if (answer == 1) {
                System.out.println("Correct Answer!");
                score += 10;
            } else {
                System.out.println("Wrong Answer!");
            }

            // Final Score
            System.out.println("\n================================");
            System.out.println("          QUIZ RESULT");
            System.out.println("================================");

            System.out.println("Your Score: " + score + "/50");

            if (score == 50) {
                System.out.println("Excellent! Perfect Score!");
            } else if (score >= 30) {
                System.out.println("Very Good!");
            } else {
                System.out.println("Keep Practicing!");
            }

            sc.close();
        }
    }

