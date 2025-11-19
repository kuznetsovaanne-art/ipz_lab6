package work6.task2;

import java.util.List;
import java.util.Map;

/**
 * клас для побудови прямого добутку таблиць
 */
public class CartesianProductBuilder {
    /**
     * об'єднання двох таблиць в прямий добуток
     * @param table1
     * @param table2
     * @return
     */
    public RelationTable combine(RelationTable table1, RelationTable table2) {
        RelationTable resultTable = new RelationTable("Cartesian Product");
        return resultTable;
    }
}
