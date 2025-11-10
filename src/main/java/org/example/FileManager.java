package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.*;

public class FileManager {
    private static final Logger logger = LogManager.getLogger(FileManager.class);

    public void encryptFile(String inputPath, String outputPath, char key) throws IOException {
        logger.info("Початок шифрування файлу");
        logger.debug("Вхідний файл: {}", inputPath);
        logger.debug("Вихідний файл: {}", outputPath);
        logger.debug("Ключ шифрування (код символу): {}", (int) key);

        File inputFile = new File(inputPath);
        if (!inputFile.exists()) {
            logger.error("Вхідний файл не існує: {}", inputPath);
            throw new FileNotFoundException("Файл не знайдено: " + inputPath);
        }

        long fileSize = inputFile.length();
        logger.debug("Розмір вхідного файлу: {} байт", fileSize);

        try (FileInputStream fis = new FileInputStream(inputPath);
             FileOutputStream fos = new FileOutputStream(outputPath)) {

            int keyShift = (int) key;
            int data;
            long bytesProcessed = 0;

            while ((data = fis.read()) != -1) {
                int encrypted = data + keyShift;
                fos.write(encrypted);
                bytesProcessed++;
            }

            logger.info("Файл зашифровано успішно: {}", outputPath);
            logger.debug("Оброблено байт: {}", bytesProcessed);
            System.out.println("Файл зашифровано успішно: " + outputPath);

        } catch (IOException e) {
            logger.error("Помилка при шифруванні файлу", e);
            throw e;
        }
    }

    public void decryptFile(String inputPath, String outputPath, char key) throws IOException {
        logger.info("Початок дешифрування файлу");
        logger.debug("Вхідний файл: {}", inputPath);
        logger.debug("Вихідний файл: {}", outputPath);
        logger.debug("Ключ дешифрування (код символу): {}", (int) key);

        File inputFile = new File(inputPath);
        if (!inputFile.exists()) {
            logger.error("Вхідний файл не існує: {}", inputPath);
            throw new FileNotFoundException("Файл не знайдено: " + inputPath);
        }

        try (FileInputStream fis = new FileInputStream(inputPath);
             FileOutputStream fos = new FileOutputStream(outputPath)) {

            int keyShift = (int) key;
            int data;
            long bytesProcessed = 0;

            while ((data = fis.read()) != -1) {
                int decrypted = data - keyShift;
                fos.write(decrypted);
                bytesProcessed++;
            }

            logger.info("Файл дешифровано успішно: {}", outputPath);
            logger.debug("Оброблено байт: {}", bytesProcessed);
            System.out.println("Файл дешифровано успішно: " + outputPath);

        } catch (IOException e) {
            logger.error("Помилка при дешифруванні файлу", e);
            throw e;
        }
    }
}