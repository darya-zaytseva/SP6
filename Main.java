import java.util.Scanner;
/**
 * Простая программа с вводом с клавиатуры и собственным исключением
 */
public class Main {
    // Собственное исключение
    static class InvalidNumberException extends Exception {
        public InvalidNumberException(String message) {
            super(message);
        }
    }
    // Метод для проверки числа
    static void validateNumber(int number) throws InvalidNumberException {
        if (number < 0) {
            throw new InvalidNumberException("Число отрицательное: " + number);
        }
        if (number > 100) {
            throw new InvalidNumberException("Число слишком большое: " + number);
        }
        System.out.println("Число подходит: " + number);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите числа для проверки (для выхода введите 'exit'):");
        while (true) {
            System.out.print("Введите число: ");
            String input = scanner.nextLine();
            // Выход из программы
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Программа завершена.");
                break;
            }
            try {
                // Пробую преобразовать ввод в число
                int number = Integer.parseInt(input);
                validateNumber(number);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число!");
            } catch (InvalidNumberException e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }
}