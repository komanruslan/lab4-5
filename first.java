import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class first {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        List<String> processedLines = new ArrayList<>();
        BufferedReader fileReader = null;

        // 1. Відкриття вхідного файлу з повторним запитом при відсутності
        while (fileReader == null) {
            try {
                System.out.print("Введіть шлях до вхідного файлу: ");
                String inPath = console.readLine();
                File inFile = new File(inPath);

                if (!inFile.exists() || inFile.isDirectory()) {
                    System.out.println("Файл не знайдено. Спробуйте ще раз.");
                } else {
                    fileReader = new BufferedReader(new FileReader(inFile));
                }
            } catch (IOException e) {
                System.out.println("Помилка при роботі з консоллю: " + e.getMessage());
            }
        }

        // 2. Читання у контейнер, видалення порожніх рядків та заміна послідовностей пробілів
        try {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String cleaned = line.trim().replaceAll("[ \\t]+", " ");
                if (!cleaned.isEmpty()) {
                    processedLines.add(cleaned);
                }
            }
            fileReader.close();
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
            return;
        }

        // 3. Підрахунок статистики перетвореного тексту
        int lineCount = processedLines.size();
        int totalChars = 0;
        int spaceCount = 0;

        for (String str : processedLines) {
            totalChars += str.length();
            for (int i = 0; i < str.length(); i++) {
                if (Character.isWhitespace(str.charAt(i))) {
                    spaceCount++;
                }
            }
        }

        System.out.println("\n--- Статистика перетвореного тексту ---");
        System.out.println("Кількість рядків: " + lineCount);
        System.out.println("Кількість символів: " + totalChars);
        System.out.println("Кількість пробільних символів: " + spaceCount);
        System.out.println("----------------------------------------\n");

        // 4. Запис результату у вихідний файл
        saveToFile(console, processedLines);
    }

    private static void saveToFile(BufferedReader console, List<String> lines) {
        BufferedWriter fileWriter = null;

        while (fileWriter == null) {
            try {
                System.out.print("Введіть шлях до вихідного файлу: ");
                String outPath = console.readLine();
                File outFile = new File(outPath);
                boolean append = false;

                if (outFile.exists()) {
                    System.out.print("Файл вже існує. Перезаписати (1) чи дописати в кінець (2): ");
                    String choice = console.readLine();
                    if (choice != null && "2".equals(choice.trim())) {
                        append = true;
                    }
                } else {
                    System.out.print("Файл не існує. Створити його? y - так, n - скасувати: ");
                    String choice = console.readLine();
                    if (choice == null || !choice.trim().equalsIgnoreCase("y")) {
                        System.out.println("Збереження скасовано.");
                        continue;
                    }
                }

                fileWriter = new BufferedWriter(new FileWriter(outFile, append));
                for (String line : lines) {
                    fileWriter.write(line);
                    fileWriter.newLine();
                }
                fileWriter.close();

                System.out.println("Перетворений текст успішно збережено у файл " + outFile.getName());

            } catch (IOException e) {
                System.out.println("Помилка доступу до файлу або запису: " + e.getMessage());
                fileWriter = null;
            }
        }
    }
}