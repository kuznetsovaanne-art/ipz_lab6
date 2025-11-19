package work6.task1;

/**
 * абстрактний клас, що представляє елемент алгебраїчного виразу
 */
public abstract class ExpressionElement {
    /**
     * оцінює значення виразу, використовуючи значення змінних з VariableMap
     * @param map
     * @return
     */
    public abstract int evaluate(VariableMap map);
}
