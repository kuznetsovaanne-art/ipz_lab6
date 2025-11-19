package work6.task2;

/**
 * інтерфейс для фабрики, яка створює таблиці
 */
public interface TableFactory {
    /**
     * створення таблиці із заданим ім'ям
     * @param tableName
     * @return
     */
    RelationTable createTable(String tableName);
}
