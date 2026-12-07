package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.type.IType;

import java.sql.Statement;
import java.util.Optional;

public record VarDeclStmt(String name, IType type) implements IStmt {

    @Override
    public Optional<PrgState> execute(PrgState state) throws StatementException{
        var symTable = state.getSymTable();
        if(symTable.isDefined(name)){
            throw new StatementException("Variable " + name + " is already declared");
        }
        symTable.put(name,type.defaultValue());
        return Optional.empty();
    }

    @Override
    public String toString(){
        return type + " " +name;
    }
}
