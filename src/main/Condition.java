/**
 * Conditions are the main building block of the fluent sql conditional logic.
 * Supports matching logic in java against a type reference and matching as Regex against a valid SQL as text
 *
 * @param <T> Type reference supporting custom object type
 */
public interface Condition<T> {
    boolean matches(T value);
    String toSqlPattern();
    default boolean matchesSql(String sql) {
        return RegexUtils.matches(toSqlPattern(), sql);
    }
}
