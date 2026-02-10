package com.javarush;

import java.io.*;
import java.util.Scanner;

public class CriptoAnalize {

    private static final String ALPHABET = "абвгдежзийклмнопрстуфхцчшщъыьэюя ";

    public void encrypt(String inputFilePath, String outputFilePath, int key) throws IOException {
        char[] textArray = readFile(inputFilePath).toCharArray();
        for(int i = 0; i < textArray.length; i++) {
            if(ALPHABET.contains(textArray[i]+"")) {
                int indexInAlph = ALPHABET.indexOf(textArray[i]);
                int shiftedIndex = (indexInAlph + key) % ALPHABET.length();
                textArray[i] = ALPHABET.charAt(shiftedIndex);
            }
        }
        writeFile(outputFilePath, new String(textArray));
    }

    public void decrypt(String inputFilePath, String outputFilePath, int key) throws IOException {
        char[] textArray = readFile(inputFilePath).toCharArray();
        for(int i = 0; i < textArray.length; i++) {
            if(ALPHABET.contains(textArray[i]+"")) {
                int indexInAlph = ALPHABET.indexOf(textArray[i]);
                int shiftedIndex = ((indexInAlph - key) + ALPHABET.length()) % ALPHABET.length();
                textArray[i] = ALPHABET.charAt(shiftedIndex);
            }
        }
        writeFile(outputFilePath, new String(textArray));
    }

    public void bruteForce(String inputFilePath, String outputFilePath) throws IOException {
        String encryptedText = readFile(inputFilePath);
        FileWriter writer = new FileWriter(outputFilePath);
        for(int k=1; k<=ALPHABET.length()-1; k++) {
            char[] textArray = encryptedText.toCharArray();
            for(int i = 0; i < textArray.length; i++) {
                if(ALPHABET.contains(textArray[i]+"")) {
                    int indexInAlph = ALPHABET.indexOf(textArray[i]);
                    int shiftedIndex = ((indexInAlph - k) + ALPHABET.length()) % ALPHABET.length();
                    textArray[i] = ALPHABET.charAt(shiftedIndex);
                }
            }
            writer.write("\nКлюч "+k+":\n"+new String(textArray)+"\n");
        }
        writer.close();
    }

    private String readFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        return reader.readLine();
    }

    private void writeFile(String fileName, String content) throws IOException {
        try(FileWriter fw = new FileWriter(fileName)) {
            fw.write(content);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CriptoAnalize cipher = new CriptoAnalize();
        boolean running = true;
        while(running) {
            System.out.println("\nВыберите режим:");
            System.out.println("1. Шифрование");
            System.out.println("2. Дешифрация");
            System.out.println("3. Brute Force");
            System.out.println("0. Выход");
            try {
                switch (scanner.nextInt()) {
                    case 1:
                        System.out.print("Файл ввода: ");
                        String inFileEncrypt = scanner.next();
                        System.out.print("Файл вывода: ");
                        String outFileEncrypt = scanner.next();
                        System.out.print("Ключ: ");
                        int keyEncrypt = scanner.nextInt();

                        try {
                            cipher.encrypt(inFileEncrypt, outFileEncrypt, keyEncrypt);
                            System.out.println("Зашифровано!");
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                        break;
                    case 2:
                        System.out.print("Файл ввода: ");
                        String inFileDecrypt = scanner.next();
                        System.out.print("Файл вывода: ");
                        String outFileDecrypt = scanner.next();
                        System.out.print("Ключ: ");
                        int keyDecrypt = scanner.nextInt();

                        try {
                            cipher.decrypt(inFileDecrypt, outFileDecrypt, keyDecrypt);
                            System.out.println("Дешифровано!");
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                        break;
                    case 3:
                        System.out.print("Файл ввода: ");
                        String inFileBrute = scanner.next();
                        System.out.print("Файл вывода: ");
                        String outFileBrute = scanner.next();

                        try {
                            cipher.bruteForce(inFileBrute, outFileBrute);
                            System.out.println("Перебор выполнен!");
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Неверный выбор.");
                }
            } catch (Exception e) {
                throw e;
            }
        }
    }
}

