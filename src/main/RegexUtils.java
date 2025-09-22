import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Static utility functionality
 */
class RegexUtils {
    // Regex for white space
    private final static String WS = "\\s*";

    public static boolean matches(String regexPattern, String sqlString) {
        Pattern pattern = Pattern.compile(regexPattern, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher matcher = pattern.matcher(sqlString);
        return matcher.find();
    }

    public static String wrapInParentheses(String content) {
        return "\\(\\s*" + content + "\\s*\\)";
    }

    public static String getComparisonConditionRegex(ComparisonCondition<?> condition) {
        return escapeRegex(condition.getColumnName()) + WS +
                escapeRegex(condition.getOperatorSymbol()) + WS +
                escapeRegex(asSqlString(condition.getValue()));
    }

    public static String getCompoundConditionRegex(CompoundCondition<?> condition) {
        return condition.getElements().stream()
                .map(Condition::toSqlPattern)
                .collect(Collectors.joining(
                        RegexUtils.getOperatorRegex(condition.getOperatorSymbol())
                ));
    }

    private static String getOperatorRegex(String operatorSymbol) {
        return WS + escapeRegex(operatorSymbol) + WS;
    }

    private static String escapeRegex(String input) {
        return input.replaceAll("([\\\\.*+?\\[^\\]$(){}=!<>|:-])", "\\\\$1");
    }

    private static String asSqlString(Object input) {
        return input instanceof String ? "'" + input + "'" : input.toString();
    }
}
