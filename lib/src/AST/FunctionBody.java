package src.AST;

import java.util.ArrayList;
import java.util.List;

public class FunctionBody {
    private List<java.lang.Object> statements;

    public FunctionBody() {
        this.statements = new ArrayList<>();
    }

    public List<java.lang.Object> getStatements() {
        return statements;
    }

    public void addStatement(java.lang.Object statement) {
        this.statements.add(statement);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (java.lang.Object statement : statements) {
            sb.append(statement);
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        for(java.lang.Object stmt : statements) {
            if(stmt instanceof FunctionAssignDecleration) {
                code.js += ((FunctionAssignDecleration)stmt).generateCode().js + "\n";
            } else if(stmt instanceof AssignValue) {
                code.js += ((AssignValue)stmt).generateCode().js + "\n";
            } else if(stmt instanceof Expression) {
                code.js += ((Expression)stmt).generateCode().js + ";\n";
            } else if(stmt != null) {
                code.js += stmt.toString() + "\n";
            }
        }

        return code;
    }
}
