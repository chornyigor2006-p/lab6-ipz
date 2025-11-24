package org.task2;

/**
 * Клас Leaf представляє кінцевий елемент дерева, який не має піделементів.
 */
public class Leaf extends Component {

    /**
     * Конструктор листового елемента.
     *
     * @param name ім'я листа
     */
    public Leaf(String name) {
        super(name);
    }

    /**
     * Метод додавання не підтримується для листа.
     *
     * @param component елемент
     * @throws UnsupportedOperationException завжди
     */
    @Override
    public void add(Component component) {
        throw new UnsupportedOperationException("Неможливо додати елемент до Leaf");
    }

    /**
     * Метод видалення не підтримується для листа.
     *
     * @param component елемент
     * @throws UnsupportedOperationException завжди
     */
    @Override
    public void remove(Component component) {
        throw new UnsupportedOperationException("Неможливо видалити елемент з Leaf");
    }

    /**
     * Створює ітератор для цього єдиного елемента.
     *
     * @param traversalType тип обходу
     * @return ітератор, що містить лише цей елемент
     */
    @Override
    public Iterator createIterator(String traversalType) {
        // Для одного елемента тип обходу не має значення,
        // повертаємо ітератор, який пройде лише по поточному елементу.
        return new DFSIterator(this);
    }
}