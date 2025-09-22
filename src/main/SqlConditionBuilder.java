import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SqlConditionBuilder {
    private SqlConditionBuilder() {
    }

    /**
     * AND group with multiple conditions not wrapped in parentheses
     */
    @SafeVarargs
    public static <T> CompoundCondition<T> and(Condition<T>... conditions) {
        Condition<T> group = combineGroup(LogicalOperator.AND, conditions);
        return new CompoundCondition<>(false, LogicalOperator.AND, Collections.singletonList(group));

    }

    /**
     * AND group with multiple conditions wrapped in parentheses
     */
    @SafeVarargs
    public static <T> CompoundCondition<T> andWrapped(Condition<T>... conditions) {
        Condition<T> group = combineGroup(LogicalOperator.AND, conditions);
        return new CompoundCondition<>(true, LogicalOperator.AND, Collections.singletonList(group));
    }

    /**
     * OR group with multiple conditions not wrapped in parentheses
     */
    @SafeVarargs
    public static <T> CompoundCondition<T> or(Condition<T>... conditions) {
        Condition<T> group = combineGroup(LogicalOperator.OR, conditions);
        return new CompoundCondition<>(false, LogicalOperator.OR, Collections.singletonList(group));
    }

    /**
     * OR group with multiple conditions wrapped in parentheses
     */
    @SafeVarargs
    public static <T> CompoundCondition<T> orWrapped(Condition<T>... conditions) {
        Condition<T> group = combineGroup(LogicalOperator.OR, conditions);
        return new CompoundCondition<>(true, LogicalOperator.OR, Collections.singletonList(group));
    }

    /**
     * Combine array of conditions into nested logic tree
     */
    @SafeVarargs
    private static <T> Condition<T> combineGroup(LogicalOperator op, Condition<T>... conditions) {
        if (conditions == null || conditions.length == 0) {
            throw new IllegalArgumentException("No conditions provided");
        }
        List<Condition<T>> list = Arrays.stream(conditions).collect(Collectors.toList());
        Condition<T> group = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            group = new CompoundCondition<>(false, op, Arrays.asList(group, list.get(i)));
        }
        return group;
    }

    // -----------------------------
    // Column-level helpers
    // -----------------------------
    public static <T> Condition<T> equals(String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return equals(false,columnName, value, extractor);
    }

    public static <T> Condition<T> equals(String columnName, String value, Function<T, String> extractor) {
        return equals(false, columnName, value, extractor);
    }

    public static <T> Condition<T> greaterThan(String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return greaterThan(false, columnName, value, extractor);
    }

    public static <T> Condition<T> greaterThanOrEquals(String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return greaterThanOrEquals(false,columnName,value,extractor);
    }

    public static <T> Condition<T> lessThan(String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return lessThan(false,columnName,value,extractor);
    }

    public static <T> Condition<T> lessThanOrEquals(String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return lessThanOrEquals(false,columnName,value,extractor);
    }

    public static <T> Condition<T> equals(boolean wrap, String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return new ComparisonCondition<>(extractor, columnName, Operator.EQUALS, value, wrap);
    }

    public static <T> Condition<T> equals(boolean wrap, String columnName, String value, Function<T, String> extractor) {
        return new ComparisonCondition<>(extractor, columnName, Operator.EQUALS, value, wrap);
    }

    public static <T> Condition<T> greaterThan(boolean wrap, String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return new ComparisonCondition<>(extractor, columnName, Operator.GREATER_THAN, value, wrap);
    }

    public static <T> Condition<T> greaterThanOrEquals(boolean wrap, String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return new ComparisonCondition<>(extractor, columnName, Operator.GREATER_THAN_OR_EQUAL, value, wrap);
    }

    public static <T> Condition<T> lessThan(boolean wrap, String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return new ComparisonCondition<>(extractor, columnName, Operator.LESS_THAN, value, wrap);
    }

    public static <T> Condition<T> lessThanOrEquals(boolean wrap, String columnName, BigDecimal value, Function<T, BigDecimal> extractor) {
        return new ComparisonCondition<>(extractor, columnName, Operator.LESS_THAN_OR_EQUAL, value, wrap);
    }
}
