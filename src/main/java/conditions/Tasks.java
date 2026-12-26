package conditions;

import java.util.Scanner;

public class Tasks {

    // Определение знака числа
    public String isNumberPositive(int number) {
        if (number == 0) {
            return "Число равно нулю";
        }

        if (number > 0) {
            return "Число положительное";
        }

        return "Число отрицательное";
    }

    // Поиск наибольшего из двух чисел
    public int maxNumber(int a, int b) {
        if (a > b) {
            return a;
        } else  {
            return b;
        }
    }

    // Вывод оценки по шкале 1–5
    public String ratings(int number) {
        if (number < 1 || number > 5) {
            return null;
        }

        switch (number) {
            case 5:
                return "Отлично";
            case 4:
                return "Хорошо";
            case 3:
                return "Удовлетворительно";
            default:
                return "Неудовлетворительно";
        }
    }

    // Проверка на чётность
    public String isNumberEven(int number) {
        if (number % 2 == 0) {
            return "Чётное";
        }

        return "Нечётное";
    }

    // Определение размера скидки по возрасту
    public String amountOfDiscount(int age) {
        if (age < 18) {
            return "Discount 25%";
        } else if (age >= 65) {
            return "Discount 30%";
        } else {
            return "Discount 0%";
        }
    }

    // Оценка результата теста по баллам
    public String testResult(int number) {
        if (number < 0 || number > 100) {
            return null;
        }

        if (number >= 90) {
            return "Отлично";
        }  else if (number >= 75) {
            return "Хорошо";
        } else if (number >= 60) {
            return "Удовлетворительно";
        } else {
            return "Неудовлетворительно";
        }
    }

    // Вывод дня недели по номеру
    public void printWeekDay(int num) {
        switch (num) {
            case 1:
                System.out.println("Понедельник");
                break;
            case 2:
                System.out.println("Вторник");
                break;
            case 3:
                System.out.println("Среда");
                break;
            case 4:
                System.out.println("Четверг");
                break;
            case 5:
                System.out.println("Пятница");
                break;
            case 6:
                System.out.println("Суббота");
                break;
            case 7:
                System.out.println("Воскресенье");
                break;
            default:
                System.out.println("Ввели неверное значение. Введите число от 1 до 7 включительно");
        }
    }

    // Стоимость билета по дню недели
    public void printCostOfTicket(int num) {
        switch (num) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("300 рублей");
                break;
            case 6:
            case 7:
                System.out.println("450 рублей");
                break;
            default:
                System.out.println("Ввели неверное значение. Введите число от 1 до 7 включительно");
        }
    }

    // Перевод числовых оценок в буквенные (A–F)
    public void convertNumberToLatter(int number) {
        if (number < 0 || number > 100) {
            System.out.println("Введите число от 0 до 100 включительно");
            return;
        }

        if (number >= 90) {
            System.out.println("A");
        } else if (number >= 80) {
            System.out.println("B");
        } else if (number >= 70) {
            System.out.println("C");
        }  else if (number >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }
    }

    // Обработка текстовых команд
    public void printProgramCommands(String command) {
        switch (command) {
            case "start":
                System.out.println("Система запущена");
                break;
            case "stop":
                System.out.println("Система остановлена");
                break;
            case "restart":
                System.out.println("Перезапуск системы...");
                break;
            case "status":
                System.out.println("Система работает");
                break;
            default:
                System.out.println("Вы ввели неверную команду. Доступны (start, stop, restart, status)");
        }
    }

    // Простой калькулятор с использованием switch
    public void simpleCalculate(String operator, int num1, int num2) {
        switch (operator) {
            case "+":
                System.out.println(num1 + num2);
                break;
            case  "-":
                System.out.println(num1 - num2);
                break;
            case "*":
                System.out.println(num1 * num2);
                break;
            case  "/":
                if (num2 == 0) {
                    System.out.println("Деление на ноль запрещено");
                    break;
                }
                System.out.println(num1 / num2);
                break;
            default:
                System.out.println("Ввели неверную операцию. Доступны (+, -, *, /)");
        }
    }

    // Вывод чисел от 1 до 100, делящихся на 3
    public void printNumbers() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }

    // Сумма чисел от 1 до n
    public void sumNumbers(int n) {
        int sumResult = 0;

        if (n <= 0) {
            System.out.println("Sum = " + sumResult);
            return;
        }

        for (int i = 1; i <= n; i++) {
            sumResult += i;
        }

        System.out.println("Sum = " + sumResult);
    }

    // Таблица умножения для числа
    public void multiplication(int number) {
        if (number < 1) {
            System.out.println("Число должно быть больше 0");
            return;
        }

        for (int i = 1; i <= 10; i++) {
            System.out.println(i * number);
        }
    }

    // Проверка на простое число
    public void isPrime(int number) {
        boolean isPrime = true;

        if (number < 1) {
            isPrime = false;
        }

        for (int i = 2; i <= number - 1; i++) {
            System.out.println(number % i);
            if (number % i == 0) {
                isPrime = false;
            }
        }

        System.out.println(isPrime);
    }

    // Вывод чисел от 1 до 10
    public void printNum() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }

    // Вычисление факториала с помощью while
    public void findFactorial(int num) {
        if (num <= 0) {
            System.out.println("Невозможно определить факториал");
            return;
        }

        int result = 1;
        int i = 2;

        while (num >= i) {
            result *= i;
            i++;
        }

        System.out.print(result);
    }

    // Вывод всех чётных чисел до заданного
    public void printEvenNumbers(int num) {
        if (num <= 0) {
            System.out.println("Введите число больше 0");
            return;
        }

        int i = 1;
        while (i <= num) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }
    }

    // Обратный отсчёт от введённого числа до 1
    public void printOppositeOrder(int num) {
        if (num <= 0) {
            System.out.println("Введите число больше 0");
            return;
        }

        while (num >= 1) {
            System.out.println(num);
            num--;
        }
    }

    // Запрос положительного числа
    public void askPositiveNumber() {
        Scanner scanner = new Scanner(System.in);
        int num;

        do {
            System.out.print("Введите положительное число: ");
            num = scanner.nextInt();

            if (num > 0) {
                System.out.println("Вы ввели положительное число");
            } else if (num < 0) {
                System.out.println("Вы ввели отрицательное число");
            } else {
                System.out.println("Вы ввели ноль");
            }
        } while (num <= 0);
    }

    // Проверка пароля
    public void checkPassword() {
        Scanner scanner = new Scanner(System.in);
        String rightPassword = "test12345";
        String password;

        do {
            System.out.print("Введите пароль: ");
            password = scanner.nextLine();

            if (password.equals(rightPassword)) {
                System.out.println("Верный пароль");
                break;
            }
        } while (true);
    }

    // Вывод чисел от 1 до 10 с использованием do-while
    public void printNumOneToTen() {
        int i = 1;

        do {
            System.out.println(i);
            i++;
        }  while (i <= 10);
    }

    // Завершение программы по команде "exit"
    public void checkCommand() {
        Scanner scanner = new Scanner(System.in);
        String rightCommand = "exit";
        String command;

        do {
            System.out.print("Введите команду: ");
            command = scanner.nextLine();

            if (command.equals(rightCommand)) {
                System.out.print("Верно");
                break;
            }
        } while (true);
    }

    // Подсчёт количества цифр в числе
    public void countNumbers(int number) {
        int count = 0;

        if (number == 0) {
            System.out.print(count);
            return;
        }

        do {
            number = number / 10;
            count++;
        } while (number != 0);

        System.out.println(count);
    }

    // Сумма чисел до первого отрицательного (использовать break)
    public void printSumPositiveNum() {
        Scanner scanner = new Scanner(System.in);
        int number;
        int sum = 0;

        while (true) {
            System.out.print("Введите положительное число: ");
            number = scanner.nextInt();
            if (number >= 0) {
                sum += number;
            }  else {
                break;
            }
        }

        System.out.println(sum);
    }

    // Пропуск чисел, делящихся на 3 (использовать continue)
    public void printContinueNum() {
        for (int i = 1; i <= 20; i++) {
            if (i % 3 != 0) {
                System.out.println(i);
            }

            continue;
        }
    }

    // Вывод только положительных чисел (использовать continue)
    public void positiveNumbers() {
        Scanner scanner = new Scanner(System.in);
        int number;

        while (true) {
            System.out.print("Введите положительное число: ");
            number = scanner.nextInt();

            if (number > 0) {
                System.out.println(number);
            } else if (number < 0) {
                continue;
            } else {
                break;
            }
        }
    }

    // Ввод строк до команды "stop" (использовать break)
    public void printStrings() {
        Scanner scanner = new Scanner(System.in);
        String string;

        while (true) {
            System.out.print("Введите строку(Команда stop останавливет цикл): ");
            string = scanner.nextLine();
            if (string.toLowerCase().equals("stop")) {
                break;
            } else {
                System.out.println(string);
            }
        }
    }
}
