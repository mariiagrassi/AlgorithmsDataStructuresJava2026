import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        ArrayList<String> palette = new ArrayList<>();
        palette.add("Purple");
        palette.add("Cyan");
        palette.add("Magenta");
        palette.add("Black");
        palette.add("Lime");
        System.out.println("1. Палітра: " + palette);

        System.out.println("2. Усі кольори:");
        for (int i = 0; i < palette.size(); i++) {
            System.out.println("   " + i + ": " + palette.get(i));
        }

        palette.add(0, "Silver");
        System.out.println("3. Додали Silver на початок: " + palette);

        System.out.print("4. Введіть індекс (0-" + (palette.size() - 1) + "): ");
        int index = console.nextInt();
        if (index >= 0 && index < palette.size()) {
            System.out.println("   Колір з індексом " + index + ": " + palette.get(index));
        } else {
            System.out.println("   Такого індексу немає, у списку " + palette.size() + " елементів");
        }

        String oldColor = palette.set(2, "Navy");
        System.out.println("5. Замінили " + oldColor + " на Navy: " + palette);

        String removedColor = palette.remove(2);
        System.out.println("6. Видалили третій елемент (" + removedColor + "): " + palette);

        System.out.print("7. Введіть колір для пошуку: ");
        String wanted = console.next();
        if (palette.contains(wanted)) {
            System.out.println("   " + wanted + " знайдено, індекс: " + palette.indexOf(wanted));
        } else {
            System.out.println("   " + wanted + " не знайдено");
        }

        Collections.sort(palette);
        System.out.println("8. Після сортування: " + palette);

        @SuppressWarnings("unchecked")
        ArrayList<String> backup = (ArrayList<String>) palette.clone();
        System.out.println("9. Оригінал: " + palette);
        System.out.println("   Копія:    " + backup);

        Collections.reverse(backup);
        System.out.println("10. Копія після реверсу: " + backup);
        System.out.println("    Оригінал не змінився: " + palette);

        System.out.println("11. Однакові після реверсу? " + palette.equals(backup));
        Collections.reverse(backup);
        System.out.println("    Однакові після повторного реверсу? " + palette.equals(backup));

        palette.clear();
        System.out.println("12. Після clear(): " + palette);

        System.out.println("13. Палітра порожня? " + palette.isEmpty());
        System.out.println("    Копія порожня? " + backup.isEmpty());

        palette.ensureCapacity(30);
        palette.add("Coral");
        palette.add("Teal");
        palette.add("Indigo");
        System.out.println("14. Місткість збільшено до 30, нові кольори: " + palette + ", size = " + palette.size());

        palette.trimToSize();
        System.out.println("15. Після trimToSize() місткість = розміру: " + palette.size());

        console.close();
    }
}