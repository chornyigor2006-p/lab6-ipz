package org.task2;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Ітератор для обходу структури методом пошуку в ширину (Breadth-First Search).
 * Використовує чергу для рівневого обходу.
 */
public class BFSIterator implements Iterator {
    private Queue<Component> queue = new LinkedList<>();

    /**
     * Конструктор ітератора BFS.
     *
     * @param root кореневий елемент, з якого починається обхід
     */
    public BFSIterator(Component root) {
        queue.add(root);
    }

    /**
     * Перевіряє наявність елементів у черзі.
     *
     * @return true, якщо черга не порожня
     */
    @Override
    public boolean hasNext() {
        return !queue.isEmpty();
    }

    /**
     * Повертає наступний елемент за алгоритмом BFS.
     * Якщо поточний елемент є Composite, його діти додаються в кінець черги.
     *
     * @return наступний компонент
     */
    @Override
    public Component next() {
        if (!hasNext()) {
            return null;
        }
        Component current = queue.poll();

        if (current instanceof Composite) {
            // Додаємо дітей в кінець черги (стандартний порядок)
            for (Component child : ((Composite) current).getChildren()) {
                queue.add(child);
            }
        }

        return current;
    }
}