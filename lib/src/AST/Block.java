package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Block  {
    private final List<Statement> statements = new ArrayList<>();


    public void addStatement(Statement stmt) {
        statements.add(stmt);
    }

    public List<Statement> getStatements() {
        return statements;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Block {\n");
        for (Statement stmt : statements) {
            sb.append("  ").append(stmt).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        for(Statement stmt : statements) {
            if(stmt != null) {
                code.merge(stmt.generateCode());
            }
        }

        return code;
    }


}
