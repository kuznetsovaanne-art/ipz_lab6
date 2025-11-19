package work6.task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RelationTable {
    private String tableName;
    private List<String> columns;
    private List<Map<String, Object>> rows;

    /**
     * Конструктор для ініціалізації таблиці з ім'ям.
     * @param tableName
     */
    public RelationTable(String tableName) {
        this.tableName = tableName;
    }

    /**
     * Встановлює стовпці таблиці.
     * @param columns
     */
    public void setColumns(List<String> columns) {
        this.columns = columns;
    }

    /**
     * Додає рядок до таблиці.
     * @param row
     */
    public void addRow(Map<String, Object> row) {
        rows.add(row);
    }

    /**
     * Отримує всі рядки таблиці.
     * @return
     */
    public List<Map<String, Object>> getRows() {
        return rows;
    }

    /**
     * Виводить таблицю на екран
     */
    public void display() {
        System.out.println("Table: " + tableName);
        for (String column : columns) {
            System.out.print(column + "\t");
        }
        System.out.println();
        for (Map<String, Object> row : rows) {
            for (String column : columns) {
                System.out.print(row.get(column) + "\t");
            }
            System.out.println();
        }
    }
}
