import java.util.List;

public class CompoundCondition<T> implements Condition<T> {
    private final LogicalOperator operator;

    // The order of the elements in the list matters, as we use a regex to validate it against the actual sql
    private final List<Condition<T>> elements;
    private final boolean wrapCondition;


    @Override
    public boolean matches(T record) {
        switch (operator) {
            case AND:
                return elements.stream().allMatch(e -> e.matches(record));
            case OR:
                return elements.stream().anyMatch(e -> e.matches(record));
            default:
                throw new IllegalArgumentException("Unsupported operation" + operator);
        }
    }

    /**
     * Create a regex matching a valid SQL statement
     * Applies one parentheses group to the whole condition
     */
    @Override
    public String toSqlPattern() {
        String content = RegexUtils.getCompoundConditionRegex(this);
        return wrapCondition ? RegexUtils.wrapInParentheses(content) : content;
    }

    CompoundCondition(boolean wrapCondition, LogicalOperator operator, List<Condition<T>> elements) {
        this.wrapCondition = wrapCondition;
        this.operator = operator;
        this.elements = elements;
    }


    public String getOperatorSymbol() {
        return operator.getSqlOperator();
    }

    public List<Condition<T>> getElements() {
        return elements;
    }
}