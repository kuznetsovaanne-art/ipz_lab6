package work6.task1;

import java.util.HashMap;
import java.util.Map;

/**
 * клас для зберігання змінних і їх значень
 */
public class VariableMap {
    private Map<String, Integer> variables = new HashMap<>();

    /**
     * додавання значення змінної
     * @param variable
     * @param value
     */
    public void put(String variable, int value) {
        variables.put(variable, value);
    }

    /**
     * отримання значення змінної
     * @param variable
     * @return
     */
    public int get(String variable) {
        return variables.getOrDefault(variable, 0);
    }
}
