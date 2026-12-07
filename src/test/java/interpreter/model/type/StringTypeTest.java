package interpreter.model.type;

import interpreter.model.value.StringValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringTypeTest {
    @Test
    void defaultValueIsEmptyString() {
        assertEquals(new StringValue(""), new StringType().defaultValue());
    }

    @Test
    void equalStringValuesAreEqual() {
        assertEquals(new StringValue("test.in"), new StringValue("test.in"));
    }

    @Test
    void equalStringValuesHaveTheSameHashCode() {
        assertEquals(new StringValue("test.in").hashCode(), new StringValue("test.in").hashCode());
    }

    @Test
    void stringValueHasStringType() {
        assertEquals(new StringType(), new StringValue("a").getType());
    }
}
