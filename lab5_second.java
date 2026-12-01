import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class lab5_second {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.println("Введіть цілі числа через пробіл (або натисніть Enter для тестового списку):");
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) {
            list.addAll(Arrays.asList(4, -3, 7, -1, 0, -8, 12, -5, 2));
        } else {
            String[] parts = input.split("\\s+");
            for (String part : parts) {
                try {
                    list.add(Integer.parseInt(part));
                } catch (NumberFormatException e) {
                    System.out.println("Пропущено некоректне значення: " + part);
                }
            }
        }

        System.out.println("Початковий список: " + list);

        int positiveInsertIndex = 0;
        int checkedCount = 0;
        int totalSize = list.size();

        while (checkedCount < totalSize) {
            int current = list.get(positiveInsertIndex);
            if (current > 0) {
                positiveInsertIndex++;
            } else if (current < 0) {
                list.remove(positiveInsertIndex);
                list.add(current);
            } else {
                positiveInsertIndex++;
            }
            checkedCount++;
        }

        int zeroIndex = positiveInsertIndex;
        for (int i = 0; i < positiveInsertIndex; i++) {
            if (list.get(i) == 0) {
                int zero = list.remove(i);
                list.add(zeroIndex - 1, zero);
                i--;
                zeroIndex--;
            }
        }

        System.out.println("Перетворений список (додатні на початку, від'ємні в кінці): " + list);
    }
}