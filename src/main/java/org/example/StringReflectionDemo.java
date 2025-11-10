package org.example;

import java.lang.reflect.Field;
import java.util.Scanner;

public class StringReflectionDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("РОБОТА З РЕФЛЕКСІЄЮ: ЗМІНА STRING");
        System.out.println();

        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Виберіть опцію: ");

            try {
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        demonstrateLiteralString(scanner);
                        break;

                    case "2":
                        demonstrateInputString(scanner);
                        break;

                    case "0":
                        System.out.println("\nДо побачення!");
                        running = false;
                        break;

                    default:
                        System.out.println("Неправильний вибір!");
                }

            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
                e.printStackTrace();
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println();
        System.out.println("МЕНЮ:");
        System.out.println("  1. Змінити строковий літерал");
        System.out.println("  2. Змінити рядок, введений з клавіатури");
        System.out.println("  0. Вихід");
        System.out.println();
    }

    private static void demonstrateLiteralString(Scanner scanner) {
        System.out.println("\n    ЗМІНА СТРОКОВОГО ЛІТЕРАЛУ    ");

        String originalString = "Hello World";

        System.out.println("Початковий рядок (літерал): \"" + originalString + "\"");

        System.out.print("\nВведіть новий текст для заміни: ");
        String newValue = scanner.nextLine();

        try {
            modifyString(originalString, newValue);

            System.out.println("\nРядок змінено через рефлексію!");
            System.out.println("Змінений рядок: \"" + originalString + "\"");

        } catch (Exception e) {
            System.out.println("Помилка при зміні рядка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void demonstrateInputString(Scanner scanner) {
        System.out.println("\n ЗМІНА РЯДКА З КЛАВІАТУРИ    ");

        System.out.print("Введіть початковий рядок: ");
        String originalString = scanner.nextLine();

        System.out.println("\nПочатковий рядок: \"" + originalString + "\"");


        System.out.print("\nВведіть новий текст для заміни: ");
        String newValue = scanner.nextLine();

        try {

            modifyString(originalString, newValue);

            System.out.println("\nРядок змінено через рефлексію!");
            System.out.println("Змінений рядок: \"" + originalString + "\"");


        } catch (Exception e) {
            System.out.println("Помилка при зміні рядка: " + e.getMessage());
            e.printStackTrace();
        }
    }


    private static void modifyString(String target, String newValue) throws Exception {
        Field valueField;

        try {
            valueField = String.class.getDeclaredField("value");
        } catch (NoSuchFieldException e) {
            throw new Exception("Не вдалося знайти поле 'value' у класі String");
        }

        valueField.setAccessible(true);

        Object currentValue = valueField.get(target);

        if (currentValue instanceof byte[]) {
            byte[] newBytes = newValue.getBytes();
            valueField.set(target, newBytes);
        } else if (currentValue instanceof char[]) {
            char[] newChars = newValue.toCharArray();
            valueField.set(target, newChars);
        }
    }

}