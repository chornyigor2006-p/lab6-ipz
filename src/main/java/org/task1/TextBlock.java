package org.task1;

/**
 * Клас, що представляє конкретний елемент документа - текстовий блок.
 * Це листовий вузол у структурі документа (не містить піделементів).
 */
public class TextBlock extends DocumentElement {
    private String text;

    /**
     * Конструктор для створення текстового блоку.
     *
     * @param text зміст текстового блоку
     */
    public TextBlock(String text) {
        this.text = text;
    }

    /**
     * Встановлює новий текст.
     *
     * @param text новий зміст
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Реалізація поверхневого клонування.
     * Викликає реалізацію з DocumentElement, яка делегує до Object.clone().
     *
     * @return копія текстового блоку
     */
    @Override
    public TextBlock clone() {
        return (TextBlock) super.clone();
    }

    /**
     * Реалізація глибокого клонування.
     * Оскільки TextBlock містить лише String (який є незмінним),
     * глибоке клонування тут ідентичне поверхневому.
     *
     * @return копія текстового блоку
     */
    @Override
    public TextBlock deepClone() {
        return this.clone();
    }

    /**
     * Виводить текст блоку з відступом.
     *
     * @param indent відступ
     */
    @Override
    public void display(String indent) {
        System.out.println(indent + "TextBlock: " + text);
    }
}