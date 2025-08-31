package src.AST;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Statement {
    private java.lang.Object  statementObject;
    private boolean semi = false;

    public java.lang.Object getStatementObject () {
        return statementObject;
    }

    public void setStatementObject (java.lang.Object statementObject) {
        this.statementObject = statementObject;
    }

    public boolean isSemi () {
        return semi;
    }

    public void setSemi (boolean semi) {
        this.semi = semi;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder ();

        if(statementObject != null) {
            sb.append (statementObject.toString ());
            if(isSemi()) {
                sb.append (';');
            }
        }

        return sb.toString ();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (statementObject != null) {
            try {
                java.lang.reflect.Method method = statementObject.getClass().getMethod("generateCode");
                java.lang.Object result = method.invoke(statementObject);
                if (result instanceof GeneratedCode) {
                    code.merge((GeneratedCode) result);
                } else {
                    code.js += statementObject.toString();
                    if (semi) {
                        code.js += ";";
                    }
                    code.js += "\n";
                }
            } catch (NoSuchMethodException e) {
                code.js += statementObject.toString();
                if (semi) {
                    code.js += ";";
                }
                code.js += "\n";
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return code;
    }

}
