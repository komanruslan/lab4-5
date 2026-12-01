import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class second {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Підрахунок кількості символів у текстових файлах");

        while (true) {
            BufferedReader fileReader = null;
            File inFile = null;

            // Повторний запит шляху, якщо файл не знайдено
            while (fileReader == null) {
                try {
                    System.out.print("\nВведіть шлях до файлу: ");
                    String inPath = console.readLine();
                    inFile = new File(inPath);

                    if (!inFile.exists() || inFile.isDirectory()) {
                        System.out.println("Файл не знайдено. Перевірте шлях і спробуйте ще раз.");
                    } else {
                        fileReader = new BufferedReader(new FileReader(inFile));
                    }
                } catch (IOException e) {
                    System.out.println("Помилка введення з консолі: " + e.getMessage());
                }
            }

            // Посимвольне читання з буфера та підрахунок без пробільних символів
            long charCount = 0;
            try {
                int ch;
                while ((ch = fileReader.read()) != -1) {
                    if (ch != ' ' && ch != '\r' && ch != '\n' && ch != '\t') {
                        charCount++;
                    }
                }
                fileReader.close();

                System.out.println("Файл: " + inFile.getName() + " | Кількість символів: " + charCount);

            } catch (IOException e) {
                System.out.println("Помилка читання файлу: " + e.getMessage());
            }

            // Запит на перевірку наступного файлу ("у кожному текстовому файлі")
            try {
                System.out.print("Перевірити ще один файл? (y - так, інша клавіша - вихід): ");
                String again = console.readLine();
                if (again == null || !again.trim().equalsIgnoreCase("y")) {
                    break;
                }
            } catch (IOException e) {
                break;
            }
        }

        System.out.println("Роботу програми завершено.");
    }
}