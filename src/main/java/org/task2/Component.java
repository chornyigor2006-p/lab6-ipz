package org.task2;

/**
 * Абстрактний клас, що визначає спільний інтерфейс для простих (Leaf)
 * та складених (Composite) компонентів.
 * Містить методи управління піделементами та фабричний метод створення ітератора.
 */
public abstract class Component {
    protected String name;

    /**
     * Конструктор компонента.
     *
     * @param name ім'я компонента
     */
    public Component(String name) {
        this.name = name;
    }

    /**
     * Отримує ім'я компонента.
     *
     * @return ім'я компонента
     */
    public String getName() {
        return name;
    }

    /**
     * Додає піделемент до компонента.
     *
     * @param component елемент для додавання
     * @throws UnsupportedOperationException якщо компонент не підтримує цю операцію (Leaf)
     */
    public abstract void add(Component component);

    /**
     * Видаляє піделемент з компонента.
     *
     * @param component елемент для видалення
     * @throws UnsupportedOperationException якщо компонент не підтримує цю операцію (Leaf)
     */
    public abstract void remove(Component component);

    /**
     * Фабричний метод для створення ітератора певного типу обходу.
     *
     * @param traversalType тип обходу ("DFS" або "BFS")
     * @return екземпляр Iterator для обходу структури
     */
    public abstract Iterator createIterator(String traversalType);
}