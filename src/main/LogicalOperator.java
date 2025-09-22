/**
 * Enum defining logical operators AND / OR
 */
enum LogicalOperator {
    AND("AND"),
    OR("OR");
    private final String sqlOperator;

    LogicalOperator(String sqlOperator) {
        this.sqlOperator = sqlOperator;
    }

    public String getSqlOperator() {
        return sqlOperator;
    }
}

