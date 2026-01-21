import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExpressionValidatorTest {
    private ExpressionValidator validator = new ExpressionValidator();

    @Test
    void testValidExpressions() {
        assertTrue(validator.isValid("2 + 3"));
        assertTrue(validator.isValid("(2 + 3) * 4"));
        assertTrue(validator.isValid("2 + 3 * 4"));
        assertTrue(validator.isValid("10 / 2"));
    }

    @Test
    void testInvalidExpressions() {
        assertFalse(validator.isValid("((2 + 3) * 4"));
        assertFalse(validator.isValid("2 + * 3"));
        assertFalse(validator.isValid(""));
        assertFalse(validator.isValid(null));
        assertFalse(validator.isValid(")2 + 3("));
    }

    @Test
    void testEvaluate() {
        assertEquals(5.0, validator.evaluate("2 + 3"), 0.001);
        assertEquals(14.0, validator.evaluate("2 + 3 * 4"), 0.001);
        assertEquals(20.0, validator.evaluate("(2 + 3) * 4"), 0.001);
        assertEquals(5.0, validator.evaluate("10 / 2"), 0.001);
        assertEquals(8.0, validator.evaluate("2 ^ 3"), 0.001);
    }

    @Test
    void testEvaluateInvalidExpression() {
        assertThrows(IllegalArgumentException.class, () -> {
            validator.evaluate("((2 + 3) * 4");
        });
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> {
            validator.evaluate("10 / 0");
        });
    }

    @Test
    void testValidate() {
        ExpressionValidator.ValidationResult result1 = validator.validate("2 + 3");
        assertTrue(result1.isValid());
        assertNull(result1.getError());

        ExpressionValidator.ValidationResult result2 = validator.validate("((2 + 3)");
        assertFalse(result2.isValid());
        assertNotNull(result2.getError());
    }

    @Test
    void testComplexExpressions() {
        assertEquals(11.0, validator.evaluate("2 + 3 * 3"), 0.001);
        assertEquals(15.0, validator.evaluate("(2 + 3) * 3"), 0.001);
        assertEquals(1.0, validator.evaluate("2 + 3 - 4"), 0.001);
    }
}

