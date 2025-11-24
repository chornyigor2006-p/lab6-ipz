package org.task2;

/**
 * Головний клас для демонстрації роботи композитної структури та стратегій обходу (DFS та BFS).
 */
public class Main {

    /**
     * Точка входу в програму.
     * Створює дерево компонентів та виконує обхід.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {

        Composite root = new Composite("Root");

        Composite branch1 = new Composite("Branch1");
        branch1.add(new Leaf("LeafA"));
        branch1.add(new Leaf("LeafB"));

        Composite branch2 = new Composite("Branch2");
        branch2.add(new Leaf("LeafC"));

        root.add(branch1);
        root.add(branch2);

        // Демонстрація DFS (в глибину)
        System.out.println("--- Обхід у глибину (DFS) ---");
        // Очікуваний порядок: Root -> Branch1 -> LeafA -> LeafB -> Branch2 -> LeafC
        Iterator dfsIterator = root.createIterator("DFS");
        while (dfsIterator.hasNext()) {
            Component comp = dfsIterator.next();
            System.out.print(comp.getName() + " ");
        }
        System.out.println();

        // Демонстрація BFS (в ширину)
        System.out.println("\n--- Обхід у ширину (BFS) ---");
        // Очікуваний порядок: Root -> Branch1 -> Branch2 -> LeafA -> LeafB -> LeafC
        Iterator bfsIterator = root.createIterator("BFS");
        while (bfsIterator.hasNext()) {
            Component comp = bfsIterator.next();
            System.out.print(comp.getName() + " ");
        }
        System.out.println();
    }
}