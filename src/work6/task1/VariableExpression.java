package work6.task1;

/**
 * клас, що представляє змінну в алгебраїчному виразі
 */
public class VariableExpression extends ExpressionElement {
    private String variable;

    /**
     * конструктор для створення змінної
     * @param variable
     */
    public VariableExpression(String variable) {
        this.variable = variable;
    }

    /**
     * оцінка значення змінної
     * @param map
     * @return
     */
    @Override
    public int evaluate(VariableMap map) {
        return map.get(variable);
    }
}
