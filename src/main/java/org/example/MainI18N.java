package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class MainI18N {
    private static final Logger logger = LogManager.getLogger(MainI18N.class);
    private static ResourceBundle messages;
    private static Locale currentLocale;

    public static void main(String[] args) {
        logger.info("    Програма запущена    ");
        
        setLocale(new Locale("uk", "UA"));

        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager();

        boolean running = true;

        while (running) {
            displayMainMenu();
            System.out.print(getMessage("menu.prompt"));

            try {
                String choice = scanner.nextLine().trim();
                logger.debug("Користувач вибрав опцію: {}", choice);

                switch (choice) {
                    
                    case "1":
                        logger.info("Запуск модуля шифрування/дешифрування");
                        handleEncryptionTask(scanner, fileManager);
                        break;


                    case "2":
                        logger.info("Відкриття меню вибору мови");
                        handleLanguageSelection(scanner);
                        break;

                    case "0":
                        System.out.println(getMessage("common.goodbye"));
                        logger.info("   Програма завершена    ");
                        running = false;
                        break;

                    default:
                        System.out.println(getMessage("menu.invalid"));
                        logger.warn("Неправильний вибір меню: {}", choice);
                }

            } catch (Exception e) {
                String errorMsg = MessageFormat.format(getMessage("common.error"), e.getMessage());
                System.out.println(errorMsg);
                logger.error("Помилка в головному меню", e);
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println();
        System.out.println("                    " + getMessage("menu.title"));
        System.out.println();
        System.out.println("  1. " + getMessage("menu.encryption"));
        System.out.println("  2. " + getMessage("menu.language"));
        System.out.println("\n  0. " + getMessage("menu.exit"));
        System.out.println();
    }

    private static void handleEncryptionTask(Scanner scanner, FileManager fileManager) {
        System.out.println("\n--- " + getMessage("encrypt.title") + " ---");
        System.out.println("1. " + getMessage("encrypt.menu.encrypt"));
        System.out.println("2. " + getMessage("encrypt.menu.decrypt"));
        System.out.print(getMessage("encrypt.prompt"));

        String choice = scanner.nextLine().trim();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println(getMessage("menu.invalid"));
            logger.warn("Неправильний вибір в меню шифрування: {}", choice);
            return;
        }

        try {
            System.out.print(getMessage("encrypt.input.prompt"));
            String inputPath = scanner.nextLine().trim();

            System.out.print(getMessage("encrypt.output.prompt"));
            String outputPath = scanner.nextLine().trim();

            System.out.print(getMessage("encrypt.key.prompt"));
            String keyStr = scanner.nextLine().trim();

            if (inputPath.isEmpty() || outputPath.isEmpty() || keyStr.isEmpty()) {
                System.out.println(getMessage("encrypt.fields.empty"));
                logger.warn("Не всі поля заповнені для шифрування");
                return;
            }

            char key = keyStr.charAt(0);

            if (choice.equals("1")) {
                logger.info("Шифрування файлу: {} -> {}", inputPath, outputPath);
                fileManager.encryptFile(inputPath, outputPath, key);
                System.out.println(getMessage("encrypt.success"));
            } else {
                logger.info("Дешифрування файлу: {} -> {}", inputPath, outputPath);
                fileManager.decryptFile(inputPath, outputPath, key);
                System.out.println(getMessage("encrypt.decrypt.success"));
            }

        } catch (Exception e) {
            String errorMsg = MessageFormat.format(getMessage("encrypt.error"), e.getMessage());
            System.out.println(errorMsg);
            logger.error("Помилка при шифруванні/дешифруванні", e);
        }
    }

    private static void handleLanguageSelection(Scanner scanner) {
        System.out.println("\n--- " + getMessage("language.title") + " ---");
        String currentLang = MessageFormat.format(getMessage("language.current"),
                currentLocale.getDisplayLanguage());
        System.out.println(currentLang);
        System.out.println();
        System.out.println("1. " + getMessage("language.ukrainian"));
        System.out.println("2. " + getMessage("language.english"));
        System.out.println("3. " + getMessage("language.german"));
        System.out.print(getMessage("language.prompt"));

        String choice = scanner.nextLine().trim();
        logger.debug("Вибір мови: {}", choice);

        Locale newLocale = null;
        String langName = "";

        switch (choice) {
            case "1":
                newLocale = new Locale("uk", "UA");
                langName = "Українська";
                break;
            case "2":
                newLocale = Locale.ENGLISH;
                langName = "English";
                break;
            case "3":
                newLocale = Locale.GERMAN;
                langName = "Deutsch";
                break;
            default:
                System.out.println(getMessage("menu.invalid"));
                logger.warn("Неправильний вибір мови: {}", choice);
                return;
        }

        setLocale(newLocale);
        String successMsg = MessageFormat.format(getMessage("language.changed"), langName);
        System.out.println(successMsg);
        logger.info("Мову змінено на: {}", langName);
    }

    private static void setLocale(Locale locale) {
        currentLocale = locale;
        messages = ResourceBundle.getBundle("location.messages", locale);
        logger.debug("Локаль встановлено: {}", locale);
    }

    private static String getMessage(String key) {
        try {
            return messages.getString(key);
        } catch (Exception e) {
            logger.error("Ключ не знайдено: {}", key);
            return "???" + key + "???";
        }
    }
}