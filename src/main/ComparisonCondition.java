import java.math.BigDecimal;
import java.util.Objects;
import java.util.function.Function;

public class ComparisonCondition<T> implements Condition<T> {
    private final boolean wrapCondition;
    private final Function<T, ?> extractor;
    private final String columnName;
    private final Operator operator;
    private final Object value;

    @Override
    public boolean matches(T other) {
        Object fieldValue = extractor.apply(Objects.requireNonNull(other));
        if (value instanceof BigDecimal && fieldValue instanceof BigDecimal) {
            BigDecimal v = (BigDecimal) value;
            BigDecimal f = (BigDecimal) fieldValue;
            switch (operator) {
                case EQUALS: {
                    return f.compareTo(v) == 0;
                }
                case GREATER_THAN: {
                    return f.compareTo(v) > 0;
                }
                case GREATER_THAN_OR_EQUAL: {
                    return f.compareTo(v) >= 0;
                }
                case LESS_THAN: {
                    return f.compareTo(v) < 0;
                }
                case LESS_THAN_OR_EQUAL: {
                    return f.compareTo(v) <= 0;
                }
            }
        } else if (value instanceof String && fieldValue instanceof String) {
            String v = (String) value;
            String f = (String) fieldValue;
            if (Objects.requireNonNull(operator) == Operator.EQUALS) {
                return f.equals(v);
            }
            throw new UnsupportedOperationException("main.Operator not supported for String");
        }
        return false;
    }

    @Override
    public String toSqlPattern() {
        final String comparisonRegex = RegexUtils.getComparisonConditionRegex(this);
        return wrapCondition ? RegexUtils.wrapInParentheses(comparisonRegex) : comparisonRegex;
    }

    ComparisonCondition(Function<T, ?> extractor, String columnName, Operator operator, Object value, boolean wrapCondition) {
        this.extractor = extractor;
        this.columnName = columnName;
        this.operator = operator;
        this.value = value;
        this.wrapCondition = wrapCondition;
    }

    public String getColumnName() {
        return columnName;
    }

    public String getOperatorSymbol() {
        return operator.getSymbol();
    }

    public Object getValue() {
        return value;
    }
}
