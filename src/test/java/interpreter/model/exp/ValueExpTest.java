package interpreter.model.exp;

import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValueExpTest {
    @Test
    void evaluatesToItsOwnValue() {
        assertEquals(new IntValue(4), new ValueExp(new IntValue(4)).eval(new MyDictionary<>(), new MyHeap()));
    }
}
