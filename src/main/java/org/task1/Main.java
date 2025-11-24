package org.task1;

/**
 * Головний клас для демонстрації роботи структури документа
 * та різниці між поверхневим і глибоким клонуванням.
 */
public class Main {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {

        DocumentGroup mainDoc = new DocumentGroup("Головний Документ");
        DocumentGroup page1 = new DocumentGroup("Сторінка 1");
        TextBlock text1 = new TextBlock("Привіт, Світ!");

        page1.addElement(text1);
        page1.addElement(new TextBlock("Зображення котика (placeholder)"));
        mainDoc.addElement(page1);

        System.out.println("--- Оригінал ---");
        mainDoc.display("");

        DocumentGroup shallowCopy = mainDoc.clone();
        DocumentGroup deepCopy = mainDoc.deepClone();

        System.out.println("\n--- Змінюємо текст у спільному елементі text1 ---");
        text1.setText("Текст ЗМІНЕНО!");

        System.out.println("\n--- Перевірка Оригіналу (має бути змінений) ---");
        mainDoc.display("");

        System.out.println("\n--- Перевірка Поверхневої копії (має відобразити зміни, бо посилання спільні) ---");
        shallowCopy.display("");

        System.out.println("\n--- Перевірка Глибокої копії (НЕ має відобразити зміни) ---");
        deepCopy.display("");
    }
}