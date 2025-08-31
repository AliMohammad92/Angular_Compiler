package src.AST;

public class LiteralExpression {
    private java.lang.Object expression;

    public java.lang.Object getExpression () {
        return expression;
    }

    public void setExpression (java.lang.Object expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(expression != null) {
            sb.append (expression.toString ());
        }

        return sb.toString();
    }


    public String codeGenerate() {
        if (expression == null) return "";
        if (expression instanceof String) {
            return "\"" + expression + "\"";
        } else {
            return expression.toString();
        }
    }

}
