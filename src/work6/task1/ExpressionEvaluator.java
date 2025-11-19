package work6.task1;

/**
 * клас для обчислення виразів, що використовує методи класу ExpressionElement для оцінки виразу
 */
public class ExpressionEvaluator {
    /**
     * оцінка виразу за допомогою переданого елемента виразу та карти змінних
     * @param expression
     * @param map
     * @return
     */
    public int evaluate(ExpressionElement expression, VariableMap map) {
        return expression.evaluate(map);
    }
}
