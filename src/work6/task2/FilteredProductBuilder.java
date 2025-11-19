package work6.task2;

/**
 * клас для розширення функціональності побудови продукту
 */
public class FilteredProductBuilder {
    /**
     * фільтрація та об'єднання таблиць
     * @param table1
     * @param table2
     * @return
     */
    public RelationTable combine(RelationTable table1, RelationTable table2) {
        RelationTable resultTable = new RelationTable("Cartesian Product");
        return resultTable;
    }
}
