package work6.task1;

import java.util.ArrayList;
import java.util.List;

/**
 * клас для поетапної побудови алгебраїчних виразів
 */
public class ExpressionBuilder {
    private String operator;
    private List<ExpressionElement> operands = new ArrayList<>();

    /**
     * додавання операнду до виразу
     * @param operand
     * @return
     */
    public ExpressionBuilder addOperand(ExpressionElement operand) {
        operands.add(operand);
        return this;
    }

    /**
     * встановлення оператора для виразу
     * @param operator
     * @return
     */
    public ExpressionBuilder setOperator(String operator) {
        this.operator = operator;
        return this;
    }

    /**
     * побудова виразу на основі заданих операндів та операторів
     * @return
     */
    public ExpressionElement build() {
        return new work6.task1.CompositeExpression(operator, operands);
    }
}
