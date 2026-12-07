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

class WriteHeapStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp() throws MyException {
        state = PrgState.of(new NopStmt());
        state.getExeStack().pop();
        new VarDeclStmt("v", new RefType(new IntType())).execute(state);
        new NewStmt("v", new ValueExp(new IntValue(20))).execute(state);
    }

    @Test
    void changesTheHeapLocation() throws MyException {
        new WriteHeapStmt("v", new ValueExp(new IntValue(30))).execute(state);
        assertEquals(new IntValue(30), state.getHeap().get(1));
        assertEquals(new RefValue(1, new IntType()), state.getSymTable().lookup("v"));
    }

    @Test
    void variableNotAReferenceThrows() throws MyException {
        new VarDeclStmt("x", new IntType()).execute(state);
        IStmt s = new WriteHeapStmt("x", new ValueExp(new IntValue(30)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }

    @Test
    void addressNotInTheHeapThrows() throws MyException {
        new VarDeclStmt("w", new RefType(new IntType())).execute(state);
        IStmt s = new WriteHeapStmt("w", new ValueExp(new IntValue(30)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }

    @Test
    void valueOfTheWrongTypeThrows() {
        IStmt s = new WriteHeapStmt("v", new ValueExp(new BoolValue(true)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }
}
