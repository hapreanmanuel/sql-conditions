import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CompoundConditionTest {

    /**
     * Verifies that combining three conditions with AND produces a regex
     * that matches SQL and only returns true if all conditions are satisfied.
     * <p>
     * SQL Samples:
     * "USER_NAME='A' AND NUMERICAL_VALUE>0 AND NUMERICAL_VALUE<=100"
     * " USER_NAME = 'A' AND NUMERICAL_VALUE > 0  AND NUMERICAL_VALUE <= 100 "
     * Expected:
     * matches() returns true only if all 3 conditions match
     */
    @Test
    void shouldCombineTwoConditionsWithAnd() {
        final Condition<DomainPojo> customCondition = SqlConditionBuilder.and(
                SqlConditionBuilder.equals("USER_NAME", "A", DomainPojo::getStrCode),
                SqlConditionBuilder.greaterThan("NUMERICAL_VALUE", BigDecimal.ZERO, DomainPojo::getSrValue),
                SqlConditionBuilder.lessThanOrEquals("NUMERICAL_VALUE", BigDecimal.valueOf(100), DomainPojo::getSrValue)
        );

        DomainPojo matchingUser = new DomainPojo("A", BigDecimal.ONE);
        DomainPojo nonMatchingNameUser = new DomainPojo("B", BigDecimal.ONE);
        DomainPojo nonMatchingValueUser = new DomainPojo("A", BigDecimal.valueOf(102));

        assertTrue(customCondition.matches(matchingUser));
        assertFalse(customCondition.matches(nonMatchingNameUser));
        assertFalse(customCondition.matches(nonMatchingValueUser));
        assertTrue(customCondition.matchesSql( "USER_NAME='A' AND NUMERICAL_VALUE>0 AND NUMERICAL_VALUE<=100"));
        assertTrue(customCondition.matchesSql( " USER_NAME = 'A' AND NUMERICAL_VALUE > 0  AND NUMERICAL_VALUE <= 100 "));
        assertFalse(customCondition.matchesSql( "(USER_NAME='A' AND NUMERICAL_VALUE>0) AND NUMERICAL_VALUE<=100"));

    }

    /**
     * Complex condition example
     * <p>
     * SQL Samples:
     * "
     * WHERE
     * (
     * (STR_CODE = 'TRVL' AND SR_VALUE < 0)
     * OR (STR_CODE = 'NXVL' AND SR_VALUE < 0 AND DR_VALUE < 0)
     * )
     * OR (SR_VALUE >=0 AND WR_VALUE < 0)
     * "
     * Expected:
     * matches() returns true only if all 3 conditions match
     */
    @Test
    void shouldCombineComplexCondition() {
        final String sql = "WHERE\n" +
                "(\n" +
                "     (STR_CODE = 'TRVL' AND SR_VALUE < 0)\n" +
                "     OR (STR_CODE = 'NXVL' AND SR_VALUE < 0 AND DR_VALUE < 0)\n" +
                ")\n" +
                "OR (SR_VALUE >=0 AND WR_VALUE < 0)";

        final Condition<DomainPojo> customCondition = SqlConditionBuilder.or(
                SqlConditionBuilder.orWrapped(
                        SqlConditionBuilder.andWrapped(
                                SqlConditionBuilder.equals("STR_CODE", "TRVL", DomainPojo::getStrCode),
                                SqlConditionBuilder.lessThan("SR_VALUE", BigDecimal.ZERO, DomainPojo::getSrValue)
                        ),
                        SqlConditionBuilder.andWrapped(
                                SqlConditionBuilder.equals("STR_CODE", "NXVL", DomainPojo::getStrCode),
                                SqlConditionBuilder.lessThan("SR_VALUE", BigDecimal.ZERO, DomainPojo::getSrValue),
                                SqlConditionBuilder.lessThan("DR_VALUE", BigDecimal.ZERO, DomainPojo::getDrValue)
                        )
                ),
                SqlConditionBuilder.andWrapped(
                        SqlConditionBuilder.greaterThanOrEquals("SR_VALUE", BigDecimal.ZERO, DomainPojo::getSrValue),
                        SqlConditionBuilder.lessThan("WR_VALUE", BigDecimal.ZERO, DomainPojo::getWrValue)
                )
        );

        final DomainPojo matchingUser1 = new DomainPojo("TRVL", BigDecimal.valueOf(-10), BigDecimal.valueOf(20), BigDecimal.valueOf(30));
        final DomainPojo nonMatchingUser1 = new DomainPojo("TRVL", BigDecimal.valueOf(10), BigDecimal.valueOf(20), BigDecimal.valueOf(30));
        final DomainPojo matchingUser2 = new DomainPojo("NXVL", BigDecimal.valueOf(-10), BigDecimal.valueOf(-20), BigDecimal.valueOf(30));
        final DomainPojo nonMatchingUser2 = new DomainPojo("NXVL", BigDecimal.valueOf(-10), BigDecimal.valueOf(20), BigDecimal.valueOf(30));
        final DomainPojo nonMatchingUser3 = new DomainPojo("NXVL", BigDecimal.valueOf(10), BigDecimal.valueOf(-20), BigDecimal.valueOf(30));
        final DomainPojo matchingUser3 = new DomainPojo("OTHR", BigDecimal.valueOf(10), BigDecimal.valueOf(20), BigDecimal.valueOf(-30));
        final DomainPojo nonMatchingUser4 = new DomainPojo("OTHR", BigDecimal.valueOf(-10), BigDecimal.valueOf(-20), BigDecimal.valueOf(30));

        assertTrue(customCondition.matches(matchingUser1));
        assertTrue(customCondition.matches(matchingUser2));
        assertTrue(customCondition.matches(matchingUser3));
        assertFalse(customCondition.matches(nonMatchingUser1));
        assertFalse(customCondition.matches(nonMatchingUser2));
        assertFalse(customCondition.matches(nonMatchingUser3));
        assertFalse(customCondition.matches(nonMatchingUser4));

        assertTrue(customCondition.matchesSql(sql));
    }

}