package conditions;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Tasks tasks = new Tasks();

        System.out.println(tasks.isNumberPositive(scanner.nextInt()));
        System.out.println(tasks.maxNumber(-1, 0));
        System.out.println(tasks.ratings(scanner.nextInt()));
        System.out.println(tasks.isNumberEven(scanner.nextInt()));
        System.out.println(tasks.amountOfDiscount(scanner.nextInt()));
        System.out.println(tasks.testResult(scanner.nextInt()));
        tasks.printWeekDay(scanner.nextInt());
        tasks.printCostOfTicket(scanner.nextInt());
        tasks.convertNumberToLatter(scanner.nextInt());
        tasks.printProgramCommands(scanner.nextLine());
        tasks.simpleCalculate(scanner.nextLine(), scanner.nextInt(), scanner.nextInt());
        tasks.printNumbers();
        tasks.sumNumbers(scanner.nextInt());
        tasks.multiplication(scanner.nextInt());
        tasks.isPrime(scanner.nextInt());
        tasks.printNum();
        tasks.findFactorial(scanner.nextInt());
        tasks.printEvenNumbers(scanner.nextInt());
        tasks.printOppositeOrder(scanner.nextInt());
        tasks.askPositiveNumber();
        tasks.checkPassword();
        tasks.printNumOneToTen();
        tasks.checkCommand();
        tasks.countNumbers(scanner.nextInt());
        tasks.printSumPositiveNum();
        tasks.printContinueNum();
        tasks.positiveNumbers();
        tasks.printStrings();
    }
}
