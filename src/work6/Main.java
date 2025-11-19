package work6;

import java.util.HashMap;
import java.util.Map;

import work6.task1.ExpressionBuilder;
import work6.task1.ExpressionElement;
import work6.task1.VariableExpression;
import work6.task1.VariableMap;
import work6.task1.ExpressionEvaluator;
import work6.task2.ConcreteTableFactory;
import work6.task2.RelationTable;
import work6.task2.TableFactory;

public class Main {
    public static void main(String[] args) {
        // Завдання 1: Використання Builder
        VariableMap variableMap = new VariableMap();
        variableMap.put("x", 5);
        variableMap.put("y", 10);

        // Створення виразу за допомогою Builder
        ExpressionBuilder builder = new ExpressionBuilder();
        ExpressionElement expression = builder.setOperator("+")
                .addOperand(new VariableExpression("x"))
                .addOperand(new VariableExpression("y"))
                .build();

        // Оцінка виразу
        ExpressionEvaluator evaluator = new ExpressionEvaluator();
        System.out.println("Result of expression: " + evaluator.evaluate(expression, variableMap));

        // Завдання 2: Використання Abstract Factory
        TableFactory factory = new ConcreteTableFactory();
        RelationTable table = factory.createTable("Person");

        // Використовуємо HashMap замість Map.of()
        Map<String, Object> row1 = new HashMap<>();
        row1.put("ID", 1);
        row1.put("Name", "Alice");
        row1.put("Age", 25);
        table.addRow(row1);

        Map<String, Object> row2 = new HashMap<>();
        row2.put("ID", 2);
        row2.put("Name", "Bob");
        row2.put("Age", 30);
        table.addRow(row2);

        table.display();
    }
}
