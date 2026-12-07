package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssignStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp() throws MyException {
        state = PrgState.of(new NopStmt());
        state.getExeStack().pop();
    }

    @Test
    void assignsValueToDeclaredVariable() throws MyException {
        state.getSymTable().put("v", new IntValue(0));
        new AssignStmt("v", new ValueExp(new IntValue(2))).execute(state);
        assertEquals(new IntValue(2), state.getSymTable().lookup("v"));
    }

    @Test
    void assignmentToUndeclaredVariableThrows() {
        IStmt s = new AssignStmt("x", new ValueExp(new IntValue(2)));
        var ex = assertThrows(StatementException.class, () -> s.execute(state));
        assertEquals("Variable x was not declared", ex.getMessage());
    }

    @Test
    void typeMismatchThrows() {
        state.getSymTable().put("v", new IntValue(0));
        IStmt s = new AssignStmt("v", new ValueExp(new BoolValue(true)));
        var ex = assertThrows(StatementException.class, () -> s.execute(state));
        assertEquals("Declared type of variable v and type of the assigned expression do not match",
                ex.getMessage());
    }
}
