package org.task2;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас Composite представляє складений компонент, який може містити інші компоненти.
 * Реалізує методи управління списком дітей та делегує створення ітераторів.
 */
public class Composite extends Component {
    private List<Component> children = new ArrayList<>();

    /**
     * Конструктор композитного елемента.
     *
     * @param name ім'я вузла
     */
    public Composite(String name) {
        super(name);
    }

    /**
     * Додає компонент до списку дітей.
     *
     * @param component дочірній елемент
     */
    @Override
    public void add(Component component) {
        children.add(component);
    }

    /**
     * Видаляє компонент зі списку дітей.
     *
     * @param component дочірній елемент
     */
    @Override
    public void remove(Component component) {
        children.remove(component);
    }

    /**
     * Повертає список дочірніх елементів.
     * Використовується ітераторами для навігації.
     *
     * @return список дітей
     */
    public List<Component> getChildren() {
        return children;
    }

    /**
     * Створює ітератор для обходу дерева починаючи з цього вузла.
     *
     * @param traversalType тип обходу: "DFS" (глибина) або "BFS" (ширина)
     * @return відповідний ітератор
     * @throws IllegalArgumentException якщо тип обходу невідомий
     */
    @Override
    public Iterator createIterator(String traversalType) {
        if ("DFS".equalsIgnoreCase(traversalType)) {
            return new DFSIterator(this);
        } else if ("BFS".equalsIgnoreCase(traversalType)) {
            return new BFSIterator(this);
        }
        throw new IllegalArgumentException("Невідомий тип обходу: " + traversalType);
    }
}