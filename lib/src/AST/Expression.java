package src.AST;

import java.util.Map;

public class Expression {
    private java.lang.Object expression;
    private boolean brackets = false;

    public java.lang.Object getExpression () {
        return expression;
    }

    public void setExpression (java.lang.Object expression) {
        this.expression = expression;
    }

    public boolean isBrackets () {
        return brackets;
    }

    public void setBrackets (boolean brackets) {
        this.brackets = brackets;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();

        if(expression != null) {
            if (brackets) {
                sb.append("(");
                sb.append(expression.toString ());
                sb.append(")");
            } else {
                sb.append (expression.toString ());
            }
        }

        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(expression != null) {
            String exprStr;
            if(expression instanceof Expression) {
                exprStr = ((Expression)expression).generateCode().js;
            } else {
                exprStr = expression.toString();
            }

            if(brackets) {
                exprStr = "(" + exprStr + ")";
            }

            code.js += exprStr;
        }

        return code;
    }

}
