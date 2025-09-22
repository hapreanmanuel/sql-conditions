import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ComparisonConditionTest {

    /**
     * Verifies that a String equality condition correctly matches values
     * and generates a regex that matches SQL with or without spaces.
     * <p>
     * SQL Samples:
     * "USER_NAME='A'"
     * "USER_NAME = 'A'"
     * Expected:
     * matches() returns true when value is "USER_NAME", false otherwise
     */
    @Test
    void shouldMatchStringEqualityCorrectly() {
        final Condition<DomainPojo> condition = SqlConditionBuilder.equals("USER_NAME", "A", DomainPojo::getStrCode);

        assertTrue(condition.matches(new DomainPojo("A", BigDecimal.ONE)));
        assertFalse(condition.matches(new DomainPojo("B", BigDecimal.ONE)));
        assertTrue(condition.matchesSql( "USER_NAME='A'"));
        assertTrue(condition.matchesSql( " USER_NAME = 'A' "));
        assertFalse(condition.matchesSql( " USER_NAME = 'A ' "));
        assertFalse(condition.matchesSql( " USER_NAME = 'B' "));
    }

    /**
     * Verifies that numeric equality conditions work correctly
     * <p>
     * SQL Sample:
     * "NUMERICAL_VALUE=35.23"
     * "  NUMERICAL_VALUE =  35.23 "
     * Expected:
     * Regex matches the SQL; matches() returns true when value matches
     */
    @Test
    void shouldHandleNumericalEquality() {
        final BigDecimal testValue = BigDecimal.valueOf(35.23);
        final Condition<DomainPojo> condition = SqlConditionBuilder.equals("NUMERICAL_VALUE", testValue, DomainPojo::getSrValue);

        assertTrue(condition.matches(new DomainPojo("A", testValue)));
        assertFalse(condition.matches(new DomainPojo("B", BigDecimal.ONE)));
        assertTrue(condition.matchesSql("NUMERICAL_VALUE=35.23"));
        assertTrue(condition.matchesSql("  NUMERICAL_VALUE =  35.23 "));
        assertFalse(condition.matchesSql( "NUMERICAL_VALUE=135.23"));
    }

    /**
     * Verifies that numeric greater than conditions work correctly
     * <p>
     * SQL Sample:
     * "NUMERICAL_VALUE>35.23"
     * "  NUMERICAL_VALUE >  35.23 "
     * Expected:
     * Regex matches the SQL; matches() returns true when value matches
     */
    @Test
    void shouldHandleNumericalGreaterThan() {
        final BigDecimal testValue = BigDecimal.valueOf(35.23);
        final Condition<DomainPojo> condition = SqlConditionBuilder.greaterThan("NUMERICAL_VALUE", testValue, DomainPojo::getSrValue);

        assertFalse(condition.matches(new DomainPojo("A", testValue)));
        assertTrue(condition.matches(new DomainPojo("B", BigDecimal.valueOf(100))));
        assertTrue(condition.matchesSql( "NUMERICAL_VALUE>35.23"));
        assertTrue(condition.matchesSql( "  NUMERICAL_VALUE >  35.23 "));
        assertFalse(condition.matchesSql( "NUMERICAL_VALUE>135.23"));
    }

    /**
     * Verifies that numeric greater than or equals conditions work correctly
     * <p>
     * SQL Sample:
     * "NUMERICAL_VALUE>=35.23"
     * "  NUMERICAL_VALUE >=  35.23 "
     * Expected:
     * Regex matches the SQL; matches() returns true when value matches
     */
    @Test
    void shouldHandleNumericalGreaterThanOrEqual() {
        final BigDecimal testValue = BigDecimal.valueOf(35.23);
        final Condition<DomainPojo> condition = SqlConditionBuilder.greaterThanOrEquals("NUMERICAL_VALUE", testValue, DomainPojo::getSrValue);

        assertTrue(condition.matches(new DomainPojo("A", testValue)));
        assertFalse(condition.matches(new DomainPojo("B", BigDecimal.ONE)));
        assertTrue(condition.matchesSql( "NUMERICAL_VALUE>=35.23"));
        assertTrue(condition.matchesSql( "  NUMERICAL_VALUE >=  35.23 "));
        assertFalse(condition.matchesSql( "NUMERICAL_VALUE>=135.23"));
    }

    /**
     * Verifies that numeric less than conditions work correctly
     * <p>
     * SQL Sample:
     * "NUMERICAL_VALUE<35.23"
     * "  NUMERICAL_VALUE <  35.23 "
     * Expected:
     * Regex matches the SQL; matches() returns true when value matches
     */
    @Test
    void shouldHandleNumericalLessThan() {
        final BigDecimal testValue = BigDecimal.valueOf(35.23);
        final Condition<DomainPojo> condition = SqlConditionBuilder.lessThan("NUMERICAL_VALUE", testValue, DomainPojo::getSrValue);

        assertFalse(condition.matches(new DomainPojo("A", testValue)));
        assertTrue(condition.matches(new DomainPojo("B", BigDecimal.ONE)));
        assertTrue(condition.matchesSql( "NUMERICAL_VALUE<35.23"));
        assertTrue(condition.matchesSql( "  NUMERICAL_VALUE <  35.23 "));
        assertFalse(condition.matchesSql( "NUMERICAL_VALUE<135.23"));
    }

    /**
     * Verifies that numeric less than or equal conditions work correctly
     * <p>
     * SQL Sample:
     * "NUMERICAL_VALUE<=35.23"
     * "  NUMERICAL_VALUE <=  35.23 "
     * Expected:
     * Regex matches the SQL; matches() returns true when value matches
     */
    @Test
    void shouldHandleNumericalLessThanOrEqual() {
        final BigDecimal testValue = BigDecimal.valueOf(35.23);
        final Condition<DomainPojo> condition = SqlConditionBuilder.lessThanOrEquals("NUMERICAL_VALUE", testValue, DomainPojo::getSrValue);

        assertTrue(condition.matches(new DomainPojo("A", testValue)));
        assertTrue(condition.matches(new DomainPojo("B", BigDecimal.ONE)));
        assertTrue(condition.matchesSql( "NUMERICAL_VALUE<=35.23"));
        assertTrue(condition.matchesSql( "  NUMERICAL_VALUE <=  35.23 "));
        assertFalse(condition.matchesSql( "NUMERICAL_VALUE<=135.23"));
    }
}