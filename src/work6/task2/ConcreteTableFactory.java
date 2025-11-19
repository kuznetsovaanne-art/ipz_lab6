package work6.task2;

import java.util.Arrays;
import work6.task2.RelationTable;

/**
 * конкретна фабрика для створення таблиць
 */
public class ConcreteTableFactory implements TableFactory {
    /**
     * створення таблиці типу RelationTable
     * @param tableName
     * @return
     */
    @Override
    public RelationTable createTable(String tableName) {
        RelationTable table = new RelationTable(tableName);
        table.setColumns(Arrays.asList("ID", "Name", "Age"));  // Ініціалізація стовпців таблиці
        return table;
    }
}
