package interpreter.model.exp;

import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.adt.IDictionary;
import interpreter.model.adt.IHeap;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelationalExpTest {
    private IDictionary<String, IValue> symTable;
    private IHeap heap;

    @BeforeEach
    void setUp() {
        symTable = new MyDictionary<>();
        heap = new MyHeap();
    }

    private static IExp num(int n) {
        return new ValueExp(new IntValue(n));
    }

    @Test
    void lessThanTrue() throws MyException {
        assertEquals(new BoolValue(true), new RelationalExp(RelOp.LT, num(2), num(3)).eval(symTable, heap));
    }

    @Test
    void lessThanFalse() throws MyException {
        assertEquals(new BoolValue(false), new RelationalExp(RelOp.LT, num(3), num(2)).eval(symTable, heap));
    }

    @Test
    void lessOrEqualTrue() throws MyException {
        assertEquals(new BoolValue(true), new RelationalExp(RelOp.LE, num(3), num(3)).eval(symTable, heap));
    }

    @Test
    void lessOrEqualFalse() throws MyException {
        assertEquals(new BoolValue(false), new RelationalExp(RelOp.LE, num(4), num(3)).eval(symTable, heap));
    }

    @Test
    void equalTrue() throws MyException {
        assertEquals(new BoolValue(true), new RelationalExp(RelOp.EQ, num(3), num(3)).eval(symTable, heap));
    }

    @Test
    void equalFalse() throws MyException {
        assertEquals(new BoolValue(false), new RelationalExp(RelOp.EQ, num(2), num(3)).eval(symTable, heap));
    }

    @Test
    void notEqualTrue() throws MyException {
        assertEquals(new BoolValue(true), new RelationalExp(RelOp.NE, num(2), num(3)).eval(symTable, heap));
    }

    @Test
    void notEqualFalse() throws MyException {
        assertEquals(new BoolValue(false), new RelationalExp(RelOp.NE, num(3), num(3)).eval(symTable, heap));
    }

    @Test
    void greaterThanTrue() throws MyException {
        assertEquals(new BoolValue(true), new RelationalExp(RelOp.GT, num(3), num(2)).eval(symTable, heap));
    }

    @Test
    void greaterThanFalse() throws MyException {
        assertEquals(new BoolValue(false), new RelationalExp(RelOp.GT, num(2), num(3)).eval(symTable, heap));
    }

    @Test
    void greaterOrEqualTrue() throws MyException {
        assertEquals(new BoolValue(true), new RelationalExp(RelOp.GE, num(3), num(3)).eval(symTable, heap));
    }

    @Test
    void greaterOrEqualFalse() throws MyException {
        assertEquals(new BoolValue(false), new RelationalExp(RelOp.GE, num(2), num(3)).eval(symTable, heap));
    }

    @Test
    void nonIntegerFirstOperandThrows() {
        IExp e = new RelationalExp(RelOp.LT, new ValueExp(new BoolValue(true)), num(1));
        var ex = assertThrows(ExpressionException.class, () -> e.eval(symTable, heap));
        assertEquals("First operand is not an integer", ex.getMessage());
    }

    @Test
    void nonIntegerSecondOperandThrows() {
        IExp e = new RelationalExp(RelOp.LT, num(1), new ValueExp(new BoolValue(true)));
        var ex = assertThrows(ExpressionException.class, () -> e.eval(symTable, heap));
        assertEquals("Second operand is not an integer", ex.getMessage());
    }
}
