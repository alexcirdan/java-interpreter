package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.type.IntType;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class OpenRFileStmtTest {
    @TempDir
    Path dir;

    private PrgState state;
    private Path path;
    private ValueExp file;

    @BeforeEach
    void setUp() throws Exception {
        path = dir.resolve("numbers.in");
        Files.writeString(path, "7\n");
        file = new ValueExp(new StringValue(path.toString()));
        state = PrgState.of(new NopStmt());
        state.getExeStack().pop();
    }

    @AfterEach
    void closeOpenFiles() throws Exception {
        for (BufferedReader reader : state.getFileTable().toMap().values()) {
            reader.close();
        }
    }

    @Test
    void addsTheFileToTheFileTable() throws MyException {
        new OpenRFileStmt(file).execute(state);
        assertTrue(state.getFileTable().isDefined(new StringValue(path.toString())));
    }

    @Test
    void nonStringExpressionThrows() {
        IStmt s = new OpenRFileStmt(new ValueExp(new IntValue(1)));
        assertThrows(StatementException.class, () -> s.execute(state));
    }

    @Test
    void openingTheSameFileTwiceThrows() throws MyException {
        new OpenRFileStmt(file).execute(state);
        assertThrows(StatementException.class, () -> new OpenRFileStmt(file).execute(state));
    }

    @Test
    void missingFileThrows() {
        IStmt s = new OpenRFileStmt(new ValueExp(new StringValue(dir.resolve("missing.in").toString())));
        assertThrows(StatementException.class, () -> s.execute(state));
    }
}
