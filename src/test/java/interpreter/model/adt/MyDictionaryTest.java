package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyDictionaryTest {
    private IDictionary<String, Integer> dict;

    @BeforeEach
    void setUp() {
        dict = new MyDictionary<>();
    }

    @Test
    void keyIsNotDefinedBeforePut() {
        assertFalse(dict.isDefined("a"));
    }

    @Test
    void putThenLookupReturnsValue() throws ADTException {
        dict.put("a", 2);
        assertTrue(dict.isDefined("a"));
        assertEquals(2, dict.lookup("a"));
    }

    @Test
    void updateChangesExistingValue() throws ADTException {
        dict.put("a", 2);
        dict.update("a", 5);
        assertEquals(5, dict.lookup("a"));
    }

    @Test
    void lookupOfMissingKeyThrows() {

        var ex = assertThrows(ADTException.class, () -> dict.lookup("x"));
        assertEquals("Key x doesn't exist", ex.getMessage());
    }

    @Test
    void updateOfMissingKeyThrows() {
        assertThrows(ADTException.class, () -> dict.update("x", 1));
    }

    @Test
    void removeDeletesTheKey() throws ADTException {
        dict.put("a", 2);
        dict.remove("a");
        assertFalse(dict.isDefined("a"));
    }

    @Test
    void removeOfMissingKeyThrows() {
        assertThrows(ADTException.class, () -> dict.remove("x"));
    }
}
