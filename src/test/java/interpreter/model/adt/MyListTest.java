package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyListTest {
    private IList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new MyList<>();
    }

    @Test
    void newListHasSizeZero() {
        assertEquals(0, list.size());
    }

    @Test
    void addAppendsInOrder() throws ADTException {
        list.add(10);
        list.add(20);
        assertEquals(2, list.size());
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
    }

    @Test
    void getWithIndexPastTheEndThrows() {
        list.add(10);
        var ex = assertThrows(ADTException.class, () -> list.get(1));
        assertEquals("Index is out of bounds/invalid", ex.getMessage());
    }

    @Test
    void getWithNegativeIndexThrows() {
        assertThrows(ADTException.class, () -> list.get(-1));
    }

    @Test
    void toListKeepsInsertionOrder() {
        list.add(10);
        list.add(20);
        assertEquals(java.util.List.of(10, 20), list.toList());
    }
}
