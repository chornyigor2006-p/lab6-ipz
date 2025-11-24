package org.task1;

/**
 * Абстрактний клас, що представляє загальний елемент документа.
 * Виправлено: реалізує базовий механізм clone() через Object.clone().
 */
public abstract class DocumentElement implements Cloneable {

    /**
     * Виконує поверхневе клонування елемента.
     * Реалізовано в базовому класі, щоб забезпечити доступ до механізму Object.clone().
     *
     * @return поверхнева копія об'єкта DocumentElement
     */
    @Override
    public DocumentElement clone() {
        try {
            // Виклик super.clone() тут звертається до Object.clone(),
            // який виконує побітове копіювання об'єкта в пам'яті.
            return (DocumentElement) super.clone();
        } catch (CloneNotSupportedException e) {
            // Цього не має статися, оскільки ми імплементуємо Cloneable
            throw new AssertionError();
        }
    }

    /**
     * Виконує глибоке клонування елемента.
     * Цей метод залишається абстрактним, бо кожна реалізація (Leaf/Composite)
     * має свою специфіку глибокого копіювання.
     *
     * @return глибока копія об'єкта DocumentElement
     */
    public abstract DocumentElement deepClone();

    /**
     * Відображає вміст або структуру елемента.
     *
     * @param indent відступ для форматування виводу деревоподібної структури
     */
    public abstract void display(String indent);
}