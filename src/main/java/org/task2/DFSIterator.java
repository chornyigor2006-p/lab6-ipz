package org.task2;

import java.util.Collections;
import java.util.List;
import java.util.Stack;

/**
 * Ітератор для обходу структури методом пошуку в глибину (Depth-First Search).
 * Використовує стек для збереження шляху обходу.
 */
public class DFSIterator implements Iterator {
    private Stack<Component> stack = new Stack<>();

    /**
     * Конструктор ітератора DFS.
     *
     * @param root кореневий елемент, з якого починається обхід
     */
    public DFSIterator(Component root) {
        stack.push(root);
    }

    /**
     * Перевіряє наявність елементів у стеці.
     *
     * @return true, якщо стек не порожній
     */
    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /**
     * Повертає наступний елемент за алгоритмом DFS.
     * Якщо поточний елемент є Composite, його діти додаються у стек.
     *
     * @return наступний компонент
     */
    @Override
    public Component next() {
        if (!hasNext()) {
            return null;
        }
        Component current = stack.pop();

        if (current instanceof Composite) {
            List<Component> children = ((Composite) current).getChildren();
            for (int i = children.size() - 1; i >= 0; i--) {
                stack.push(children.get(i));
            }
        }

        return current;
    }
}