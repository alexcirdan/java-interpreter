package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.type.RefType;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.RefValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NewStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp() throws MyException {
        state = PrgState.of(new NopStmt());
        state.getExeStack().pop();
        new VarDeclStmt("v", new RefType(new IntType())).execute(state);
    }

    @Test
    void allocatesAndUpdatesTheVariable() throws MyException {
        new NewStmt("v", new ValueExp(new IntValue(20))).execute(state);
        assertEquals(new RefValue(1, new IntType()), state.getSymTable().lookup("v"));
        assertEquals(new IntValue(20), state.getHeap().get(1));
    }

    @Test
    void undeclaredVariableThrows() {
        IStmt s = new NewStmt("x", new ValueExp(new IntValue(20)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }

    @Test
    void variableNotAReferenceThrows() throws MyException {
        new VarDeclStmt("x", new IntType()).execute(state);
        IStmt s = new NewStmt("x", new ValueExp(new IntValue(20)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }

    @Test
    void valueOfTheWrongTypeThrows() {
        IStmt s = new NewStmt("v", new ValueExp(new BoolValue(true)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }
}
