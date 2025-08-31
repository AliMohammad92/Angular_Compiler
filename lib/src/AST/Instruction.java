package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Instruction {
    private List<Statement> statements = new ArrayList<> ();

    public List<Statement> getStatements () {
        return statements;
    }

    public void setStatements (List<Statement> statements) {
        this.statements = statements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(statements.size () > 0) {
            for (Statement statement : statements) {
                String[] lines = statement.toString().split("\n");
                for (String line : lines) {
                    sb.append(line).append("\n");
                }
            }
        }

        return sb.toString();
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        for (Statement stmt : statements) {
            java.lang.Object obj = stmt.getStatementObject();
            if (stmt.getStatementObject() != null) {

                if (obj instanceof ModuleDecleration module) {
                    java.lang.Object decl = module.getDecleration();
                    if (decl instanceof ClassDecleration cls) {
                        code.merge(cls.generateCode());
                    } else if (decl instanceof InterfaceDecleration inter) {
                        code.merge(inter.generateCode());
                    } else if (decl instanceof FunctionDeclaration func) {
                        code.merge(func.generateCode());
                    }
                }
                else if (obj instanceof Component im) {
                    code.merge(im.generateCode());}
                else if (obj instanceof ImportModule im) {
                    code.merge(im.generateCode());
                } else if (obj instanceof ConstDecleration cd) {
                    code.merge(cd.generateCode());
                } else if (obj instanceof FunctionDeclaration fd) {
                    code.merge(fd.generateCode());
                }
            }

        }

        return code;
    }



}
