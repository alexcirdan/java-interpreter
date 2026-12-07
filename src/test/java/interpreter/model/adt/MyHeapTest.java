package interpreter.model.adt;

import interpreter.exceptions.ADTException;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyHeapTest {
    private IHeap heap;

    @BeforeEach
    void setUp() {
        heap = new MyHeap();
    }

    @Test
    void allocateReturnsConsecutiveAddressesFromOne() {
        assertEquals(1, heap.allocate(new IntValue(10)));
        assertEquals(2, heap.allocate(new IntValue(20)));
        assertEquals(3, heap.allocate(new IntValue(30)));
    }

    @Test
    void getReturnsTheStoredValue() throws ADTException {
        int address = heap.allocate(new IntValue(10));
        assertEquals(new IntValue(10), heap.get(address));
    }

    @Test
    void updateChangesTheStoredValue() throws ADTException {
        int address = heap.allocate(new IntValue(10));
        heap.update(address, new IntValue(20));
        assertEquals(new IntValue(20), heap.get(address));
    }

    @Test
    void getOfMissingAddressThrows() {
        assertThrows(ADTException.class, () -> heap.get(1));
    }

    @Test
    void updateOfMissingAddressThrows() {
        assertThrows(ADTException.class, () -> heap.update(1, new IntValue(10)));
    }
}
