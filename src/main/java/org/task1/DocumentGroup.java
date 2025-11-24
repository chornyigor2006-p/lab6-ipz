package org.task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє складовий елемент документа (наприклад, розділ, сторінка).
 * Може містити список інших елементів (DocumentElement).
 */
public class DocumentGroup extends DocumentElement {
    private List<DocumentElement> children = new ArrayList<>();
    private String name;

    /**
     * Конструктор групи.
     *
     * @param name назва групи (наприклад, "Сторінка 1")
     */
    public DocumentGroup(String name) {
        this.name = name;
    }

    /**
     * Додає дочірній елемент до групи.
     *
     * @param element елемент для додавання
     */
    public void addElement(DocumentElement element) {
        children.add(element);
    }

    /**
     * Отримує список дочірніх елементів.
     *
     * @return список елементів
     */
    public List<DocumentElement> getChildren() {
        return children;
    }

    /**
     * Реалізація поверхневого клонування.
     * Створює новий об'єкт групи, але список дочірніх елементів
     * заповнюється посиланнями на ті самі об'єкти, що й у оригіналі.
     *
     * @return поверхнева копія групи
     */
    @Override
    public DocumentGroup clone() {
        DocumentGroup copy = (DocumentGroup) super.clone();
        copy.children = new ArrayList<>(this.children);
        return copy;
    }

    /**
     * Реалізація глибокого клонування.
     * Створює новий об'єкт групи та рекурсивно викликає deepClone()
     * для кожного дочірнього елемента.
     *
     * @return глибока копія групи з новими незалежними піделементами
     */
    @Override
    public DocumentGroup deepClone() {
        DocumentGroup copy = (DocumentGroup) super.clone();
        copy.children = new ArrayList<>();
        for (DocumentElement child : this.children) {
            copy.children.add(child.deepClone());
        }
        return copy;
    }

    /**
     * Рекурсивно відображає назву групи та всі її дочірні елементи.
     *
     * @param indent відступ
     */
    @Override
    public void display(String indent) {
        System.out.println(indent + "Group [" + name + "]");
        for (DocumentElement child : children) {
            child.display(indent + "  ");
        }
    }
}