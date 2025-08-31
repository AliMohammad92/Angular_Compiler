package src.AST;

import java.util.ArrayList;
import java.util.List;

public class LogicOperations {
    private String operator;

    // Getter and Setter
    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    // toString Method
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (operator != null) {
            sb.append (operator);
        }
        return sb.toString();
    }


    public String codeGenerate() {
        if (operator == null) return "";
        return operator;
    }

}
