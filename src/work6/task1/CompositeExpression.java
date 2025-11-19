package work6.task1;

import java.util.List;

/**
 * клас для складних виразів, які містять операції та підвирази
 */
public class CompositeExpression extends ExpressionElement {
    private String operator;
    private List<ExpressionElement> operands;

    /**
     * конструктор для створення складного виразу
     * @param operator
     * @param operands
     */
    public CompositeExpression(String operator, List<ExpressionElement> operands) {
        this.operator = operator;
        this.operands = operands;
    }

    /**
     * оцінює вираз, виконує операції над операндами
     * @param map
     * @return
     */
    @Override
    public int evaluate(VariableMap map) {
        int result = operands.get(0).evaluate(map);
        for (int i = 1; i < operands.size(); i++) {
            int operand = operands.get(i).evaluate(map);
            switch (operator) {
                case "+":
                    result += operand;
                    break;
                case "-":
                    result -= operand;
                    break;
                case "*":
                    result *= operand;
                    break;
                case "/":
                    result /= operand;
                    break;
            }
        }
        return result;
    }
}
