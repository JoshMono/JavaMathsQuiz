
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
import java.util.Scanner;

class User {
    String name;
    int score = 0;

}

class OperationResult {
        BigDecimal answer;
        String operator;
    }

public class Main {
    public static void main(String[] args) {

        System.out.println("\n\n\n");
        System.out.println("Create User");
        User user = userCreate();
        System.out.println("\n\n\n");
        Scanner scanner = new Scanner(System.in);
        int score_colour = 0;

        while (true) {
            System.out.println("Welcome " + user.name);
            if (score_colour == 1) {
                System.out.println("Recent Score: \u001B[32m" + user.score + "\u001B[0m");
            }
            else if (score_colour == 2) {
                System.out.println("Recent Score: \u001B[31m" + user.score + "\u001B[0m");
            }
            else {
                System.out.println("Recent Score: \u001B[33m" + user.score + "\u001B[0m");
            }


            System.out.println("Press Enter to Start Quiz or Type 'X' to Exit: ");
            String choice = scanner.nextLine();
            if (choice.toLowerCase().equals("x")) {
                System.exit(1);
            }

            int score = quiz();
            if (user.score < score){
                user.score = score;
                score_colour = 1; 
            }
            else if (user.score > score) {
                user.score = score;
                score_colour = 2; 
            }
            else {
                score_colour = 0;
            }
            
            System.out.println("\n\n\n");
        }
        
    }


    private static User userCreate() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Name: ");
        String name = scanner.nextLine();
        User user = new User();
        user.name = name;
        return user;
    }

    private static int quiz() {
        int score = 0;
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i <= 9; i++)
        {
            System.out.println("\n\n\n");
            System.out.println("Question: " + (i + 1));
            System.out.println("Score: " + score + "\n");
            int number1;
            int number2;

            do {
                number1 = random.nextInt(11);
                number2 = random.nextInt(11);
            }
            while (number1 == 0 || number2 == 0);
            
            if (number2 > number1) {
                int temp = number1;
                number1 = number2;
                number2 = temp;
            }
            
            int operator_choice = random.nextInt(4);

            OperationResult result = switch (operator_choice) {
                case 0 -> add(number1, number2);
                case 1 -> subtract(number1, number2);
                case 2 -> multiply(number1, number2);
                default -> divide(number1, number2);
            };
            if (result.operator.equals("/")){
                System.out.println("Round to 2 Decimal Places");
            }
            System.out.println(number1 + " " + result.operator + " " + number2);
            System.out.print("Answer: ");
            BigDecimal answer;
            try {
                answer = new BigDecimal(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number!");
                scanner.nextLine();
                continue;
            }

            if (answer.compareTo(result.answer) == 0){
                score++;
                System.out.print("\u001B[32mCorrect Answer\u001B[0m" );
                
            }
            else{
                System.out.print("\u001B[31mIncorrect Answer = " + result.answer.toString() + "\u001B[0m");
                
            }
            
            scanner.nextLine();
        }
        
        
        System.out.print("\n\n\n");
        System.out.print("Your total score is: " + score);
        scanner.nextLine();
        
        
        return score;
    }

    

    private static OperationResult add(int num1, int num2){
        BigDecimal answer = BigDecimal.valueOf(num1 + num2);
        OperationResult operationResult = new OperationResult();
        operationResult.answer = answer;
        operationResult.operator = "+";
        
        return operationResult;
    }

    private static OperationResult subtract(int num1, int num2){
        BigDecimal answer = BigDecimal.valueOf(num1 - num2);
        OperationResult operationResult = new OperationResult();
        operationResult.answer = answer;
        operationResult.operator = "-";
        
        return operationResult;
    }

    private static OperationResult multiply(int num1, int num2){
        BigDecimal answer = BigDecimal.valueOf(num1 * num2);
        OperationResult operationResult = new OperationResult();
        operationResult.answer = answer;
        operationResult.operator = "x";
        
        return operationResult;
    }

    private static OperationResult divide(int num1, int num2){
        BigDecimal answer = BigDecimal.valueOf((double)num1 / (double)num2);
        answer = answer.setScale(2, RoundingMode.HALF_UP);
        OperationResult operationResult = new OperationResult();
        operationResult.answer = answer;
        operationResult.operator = "/";
        
        return operationResult;
    }
}


